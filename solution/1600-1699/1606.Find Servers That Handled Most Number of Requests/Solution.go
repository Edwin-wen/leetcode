// ============================================================================
// 1606. 找到处理最多请求的服务器 - 方法一：有序集合 + 优先队列
//
// 【算法思路】
// 使用有序集合 free 维护当前所有空闲服务器的编号，使用小根堆（优先队列）busy 维护正在处理任务的 (结束时间, 服务器编号)，使用数组 cnt 统计每台服务器处理的请求数。
// 当第 i 个请求在时刻 start = arrival[i] 到达时，先将 busy 中所有结束时间 <= start 的任务弹出，把对应服务器重新放回 free 中。
// 若 free 为空则丢弃该请求；否则在 free 中二分查找 >= (i % k) 的最小编号，若不存在则环绕取 free 中最小编号。分配后更新 cnt、busy 与 free，最终返回 cnt 达到最大值的所有服务器编号。
//
// 【图示推演】
// 以 k = 3, arrival = [1, 2, 3, 4, 5], load = [5, 2, 3, 3, 3] 为例：
//   i=0 (t=1): free={0,1,2} -> 选 0 (end=6), busy=[(6,0)], cnt=[1,0,0]
//   i=1 (t=2): free={1,2}   -> 选 1 (end=4), busy=[(4,1),(6,0)], cnt=[1,1,0]
//   i=2 (t=3): free={2}     -> 选 2 (end=6), busy=[(4,1),(6,0),(6,2)], cnt=[1,1,1]
//   i=3 (t=4): 释放 1 -> free={1} -> 选 1 (end=7), cnt=[1,2,1]
//   i=4 (t=5): free={} 丢弃。最终最大次数为 2，返回 [1]。
//
// 【复杂度分析】
// 时间复杂度：O((n + k) log k)，每个请求至多入堆出堆及在有序集合中增删查各一次。
// 空间复杂度：O(k)，有序集合、优先队列和计数数组大小均不超过 k。
// ============================================================================

func busiestServers(k int, arrival, load []int) (ans []int) {
	free := redblacktree.NewWithIntComparator()
	for i := 0; i < k; i++ {
		free.Put(i, nil)
	}
	busy := hp{}
	cnt := make([]int, k)
	for i, t := range arrival {
		// 将已结束任务的服务器从忙碌堆中弹出并放回红黑树
		for len(busy) > 0 && busy[0].end <= t {
			free.Put(busy[0].server, nil)
			heap.Pop(&busy)
		}
		if free.Size() == 0 {
			continue
		}
		// 查找 >= i%k 的最小空闲编号，若无则取最小编号实现环绕
		p, _ := free.Ceiling(i % k)
		if p == nil {
			p = free.Left()
		}
		server := p.Key.(int)
		// 更新服务器计数并将新任务压入忙碌小根堆
		cnt[server]++
		heap.Push(&busy, pair{t + load[i], server})
		free.Remove(server)
	}
	mx := slices.Max(cnt)
	for i, v := range cnt {
		if v == mx {
			ans = append(ans, i)
		}
	}
	return
}

type pair struct{ end, server int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].end < h[j].end }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }