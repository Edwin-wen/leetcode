// ============================================================================
// 855. 考场就座 - 方法一：有序集合 + 哈希表
// 【题目描述】
// 在考场里，有 n 个座位排成一行，编号为 0 到 n - 1。
//
// 当学生进入考场后，他必须坐在离最近的人最远的座位上。如果有多个这样的座位，他会坐在编号最小的座位上。(另外，如果考场里没有人，那么学生就坐在 0 号座位上。)
//
// 设计一个模拟所述考场的类。
//
// 实现 ExamRoom 类：
//
// - ExamRoom(int n) 用座位的数量 n 初始化考场对象。
//
// - int seat() 返回下一个学生将会入座的座位编号。
//
// - void leave(int p) 指定坐在座位 p 的学生将离开教室。保证座位 p 上会有一位学生。
//
// 示例 1：
//
// 输入：
// ["ExamRoom", "seat", "seat", "seat", "seat", "leave", "seat"]
// [[10], [], [], [], [], [4], []]
// 输出：
// [null, 0, 9, 4, 2, null, 5]
// 解释：
// ExamRoom examRoom = new ExamRoom(10);
// examRoom.seat(); // 返回 0，房间里没有人，学生坐在 0 号座位。
// examRoom.seat(); // 返回 9，学生最后坐在 9 号座位。
// examRoom.seat(); // 返回 4，学生最后坐在 4 号座位。
// examRoom.seat(); // 返回 2，学生最后坐在 2 号座位。
// examRoom.leave(4);
// examRoom.seat(); // 返回 5，学生最后坐在 5 号座位。
//
// 提示：
//
// - 1 <= n <= 10^9
//
// - 保证有学生正坐在座位 p 上。
//
// - seat 和 leave 最多被调用 10^4 次。
//
// 【算法思路】
// 用区间 (l, r) 表示座位 l 与 r 之间（不含端点）的连续空座位，利用虚拟边界 -1 和 n 统一处理首尾端点的空段，初始插入 (-1, n)。
// 将所有空区间存入有序集合，排序关键字为「入座该区间能得到的最大最近距离」降序、其次「区间左端点 l」升序（距离相同时取编号更小座位）。
// seat() 取出最优区间 (l, r) 计算落座位置 p，删除旧区间并分裂为 (l, p) 与 (p, r)；leave(p) 借助哈希表 left[p]、right[p] 查出左右相邻已坐座位 l、r，删除 (l, p) 和 (p, r) 并合并回 (l, r)。
//
// 【图示推演】
// n = 10, 初始区间集合: {(-1, 10)}
// seat(): 取 (-1, 10) ─> 坐 p=0 ─> 分裂为 (-1, 0), (0, 10) ─> 返回 0
// seat(): 最优 (0, 10) ─> 坐 p=9 ─> 分裂为 (0, 9), (9, 10) ─> 返回 9
// seat(): 最优 (0, 9)  ─> 坐 p=4 ─> 分裂为 (0, 4), (4, 9) ─> 返回 4
// seat(): (0,4) 与 (4,9) 距离均为 2，取左端点更小的 (0,4) ─> 坐 p=2 ─> 返回 2
// leave(4): left[4]=2, right[4]=9 ─> 删 (2,4),(4,9) 合并为 (2,9)
//
// 【复杂度分析】
// 时间复杂度：单次 seat() 与 leave(p) 均为 O(log S)，其中 S 为当前已就座人数。
// 空间复杂度：O(S)，有序集合与哈希表最多存储与学生数同阶的区间。
// ============================================================================

type ExamRoom struct {
	rbt   *redblacktree.Tree
	left  map[int]int
	right map[int]int
	n     int
}

func Constructor(n int) ExamRoom {
	dist := func(s []int) int {
		// 虚拟边界区间可坐在 0 或 n-1，距离为区间内空位数减一
		if s[0] == -1 || s[1] == n {
			return s[1] - s[0] - 1
		}
		return (s[1] - s[0]) >> 1
	}
	cmp := func(a, b any) int {
		x, y := a.([]int), b.([]int)
		d1, d2 := dist(x), dist(y)
		if d1 == d2 {
			return x[0] - y[0]
		}
		return d2 - d1
	}
	this := ExamRoom{redblacktree.NewWith(cmp), map[int]int{}, map[int]int{}, n}
	this.add([]int{-1, n})
	return this
}

func (this *ExamRoom) Seat() int {
	// 取红黑树最左端最优区间，确定入座下标 p 并分裂区间
	s := this.rbt.Left().Key.([]int)
	p := (s[0] + s[1]) >> 1
	if s[0] == -1 {
		p = 0
	} else if s[1] == this.n {
		p = this.n - 1
	}
	this.del(s)
	this.add([]int{s[0], p})
	this.add([]int{p, s[1]})
	return p
}

func (this *ExamRoom) Leave(p int) {
	// 利用 left/right 映射找到 p 的左右邻居，删除两段后合并为 [l, r]
	l, _ := this.left[p]
	r, _ := this.right[p]
	this.del([]int{l, p})
	this.del([]int{p, r})
	this.add([]int{l, r})
}

func (this *ExamRoom) add(s []int) {
	this.rbt.Put(s, struct{}{})
	this.left[s[1]] = s[0]
	this.right[s[0]] = s[1]
}

func (this *ExamRoom) del(s []int) {
	this.rbt.Remove(s)
	delete(this.left, s[1])
	delete(this.right, s[0])
}

/**
 * Your ExamRoom object will be instantiated and called as such:
 * obj := Constructor(n);
 * param_1 := obj.Seat();
 * obj.Leave(p);
 */