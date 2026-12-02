// ============================================================================
// 1801. 积压订单中的订单总数 - 方法一：优先队列（大小根堆） + 模拟
//
// 【算法思路】
// 采购订单需要匹配价格最低且不超过报价的积压销售订单，销售订单需要匹配价格最高且不低于报价的积压采购订单。
// 因此使用小根堆 sell 维护积压销售订单，大根堆 buy 维护积压采购订单，堆中存储 (价格, 数量) 二元组。
// 按顺序处理每笔订单：不断弹出堆顶最优对手盘抵消数量，若对手盘有剩余则重新放回堆中；
// 若当前订单仍有剩余则入对应堆。最后将两堆中所有剩余数量求和并对 10^9 + 7 取模。
//
// 【图示推演】
// 示例: orders = [[10,5,0], [15,2,1], [25,1,1], [30,4,0]]
//   [10,5,0](买): sell 空 -> buy={(10,5)}
//   [15,2,1](卖): buy 顶 10 < 15 -> sell={(15,2)}
//   [25,1,1](卖): buy 顶 10 < 25 -> sell={(15,2),(25,1)}
//   [30,4,0](买): 抵消 (15,2) 剩 2，抵消 (25,1) 剩 1 -> buy={(30,1),(10,5)}
// 最终积压总数 = 1 + 5 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每笔订单最多入堆出堆常数次。
// 空间复杂度：O(n)，两堆最多存储 O(n) 条积压记录。
// ============================================================================

func getNumberOfBacklogOrders(orders [][]int) (ans int) {
	sell := hp{}
	buy := hp{}
	for _, e := range orders {
		p, a, t := e[0], e[1], e[2]
		if t == 0 {
			// 采购订单循环匹配最低价卖单
			for a > 0 && len(sell) > 0 && sell[0].p <= p {
				q := heap.Pop(&sell).(pair)
				x, y := q.p, q.a
				if a >= y {
					a -= y
				} else {
					heap.Push(&sell, pair{x, y - a})
					a = 0
				}
			}
			if a > 0 {
				// 未成交采购订单以负价格入小根堆模拟大根堆
				heap.Push(&buy, pair{-p, a})
			}
		} else {
			// 销售订单循环匹配最高价买单
			for a > 0 && len(buy) > 0 && -buy[0].p >= p {
				q := heap.Pop(&buy).(pair)
				x, y := q.p, q.a
				if a >= y {
					a -= y
				} else {
					heap.Push(&buy, pair{x, y - a})
					a = 0
				}
			}
			if a > 0 {
				heap.Push(&sell, pair{p, a})
			}
		}
	}
	const mod int = 1e9 + 7
	// 汇总买卖两堆剩余积压订单并取模
	for len(buy) > 0 {
		ans += heap.Pop(&buy).(pair).a
	}
	for len(sell) > 0 {
		ans += heap.Pop(&sell).(pair).a
	}
	return ans % mod
}

type pair struct{ p, a int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].p < h[j].p }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }