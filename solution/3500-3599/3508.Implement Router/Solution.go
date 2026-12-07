// ============================================================================
// 3508. 设计路由器 - 方法一：哈希表 + 队列 + 二分查找
// 【算法思路】
// 需要同时支持 O(1) 判重、O(1) FIFO 淘汰/转发以及 O(log n) 按目的地与时间区间统计，因此组合四种数据结构：哈希集合 vis 存三元组判重，双端队列 q 按到达顺序缓存数据包，哈希表 d[dest] 存该目的地所有到达包的时间戳（按题目保证单调递增），哈希表 idx[dest] 记录该目的地已被转发的包数量（逻辑左边界）。
// addPacket：先在 vis 中判重；若队列已达 memoryLimit 则先调用 forwardPacket 淘汰最旧包；再入队、记录 vis 并追加时间戳到 d[destination]。
// forwardPacket：弹出队首包，从 vis 移除并令 idx[d]++（无需从时间戳数组头部删除，避免 O(n) 移动）。getCount：在 d[destination] 从 idx[destination] 开始的未转发有序后缀上二分查找 [startTime, endTime] 的元素个数。
// 【图示推演】
// 假设 memoryLimit = 2：
//   addPacket(1, 10, 5)  -> q=[(1,10,5)], d[10]=[5], idx[10]=0
//   addPacket(2, 10, 8)  -> q=[(1,10,5),(2,10,8)], d[10]=[5,8], idx[10]=0
//   addPacket(3, 10, 12) -> 满容先淘汰 (1,10,5) -> idx[10]=1; 再入队 -> d[10]=[5,8,12]
//   getCount(10, 5, 12)  -> 仅在 d[10][1..] = [8,12] 上二分 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：addPacket 与 forwardPacket 均为均摊 O(1)，getCount 为 O(log n)（n 为该目的地历史数据包数）。
// 空间复杂度：O(Q)，其中 Q 为 addPacket 的总调用次数。
// ============================================================================

type routerKey struct{ a, b, c int }

type Router struct {
	lim int
	vis map[routerKey]struct{}
	q   [][3]int
	idx map[int]int
	d   map[int][]int
}

func Constructor(memoryLimit int) Router {
	return Router{
		lim: memoryLimit,
		vis: make(map[routerKey]struct{}),
		q:   make([][3]int, 0),
		idx: make(map[int]int),
		d:   make(map[int][]int),
	}
}

func (this *Router) f(a, b, c int) routerKey {
	return routerKey{a, b, c}
}

func (this *Router) AddPacket(source int, destination int, timestamp int) bool {
	x := this.f(source, destination, timestamp)
	// 利用结构体键在 vis 中 O(1) 判重
	if _, ok := this.vis[x]; ok {
		return false
	}
	this.vis[x] = struct{}{}
	// 缓存已满时先淘汰最旧的数据包
	if len(this.q) >= this.lim {
		this.ForwardPacket()
	}
	this.q = append(this.q, [3]int{source, destination, timestamp})
	this.d[destination] = append(this.d[destination], timestamp)
	return true
}

func (this *Router) ForwardPacket() []int {
	if len(this.q) == 0 {
		return []int{}
	}
	packet := this.q[0]
	this.q = this.q[1:]
	s, d, t := packet[0], packet[1], packet[2]
	delete(this.vis, this.f(s, d, t))
	this.idx[d]++
	return []int{s, d, t}
}

func (this *Router) GetCount(destination int, startTime int, endTime int) int {
	ls := this.d[destination]
	k := this.idx[destination]
	// 在未转发后缀 ls[k:] 上用二分查找统计目标时间区间内的数据包数量
	i := sort.Search(len(ls)-k, func(i int) bool { return ls[i+k] >= startTime }) + k
	j := sort.Search(len(ls)-k, func(i int) bool { return ls[i+k] >= endTime+1 }) + k
	return j - i
}

/**
 * Your Router object will be instantiated and called as such:
 * obj := Constructor(memoryLimit)
 * param_1 := obj.AddPacket(source,destination,timestamp)
 * param_2 := obj.ForwardPacket()
 * param_3 := obj.GetCount(destination,startTime,endTime)
 */
