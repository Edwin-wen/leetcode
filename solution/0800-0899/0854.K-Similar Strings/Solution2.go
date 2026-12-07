// ============================================================================
// 854. 相似度为 K 的字符串 - 方法二：A* 算法
// 【题目描述】
// 对于某些非负整数 k ，如果交换 s1 中两个字母的位置恰好 k 次，能够使结果字符串等于 s2 ，则认为字符串 s1 和 s2 的 相似度为 k 。
//
// 给你两个字母异位词 s1 和 s2 ，返回 s1 和 s2 的相似度 k 的最小值。
//
// 示例 1：
//
// 输入：s1 = "ab", s2 = "ba"
// 输出：1
//
// 示例 2：
//
// 输入：s1 = "abc", s2 = "bca"
// 输出：2
//
// 提示：
//
// - 1 <= s1.length <= 20
//
// - s2.length == s1.length
//
// - s1 和 s2 只包含集合 {'a', 'b', 'c', 'd', 'e', 'f'} 中的小写字母
//
// - s2 是 s1 的一个字母异位词
//
// 【算法思路】
// 在方法一的状态转移基础上，将普通队列替换为小根堆，按「当前步数 dist[s] + 估价函数 f(s)」从小到大扩展。
// 设当前串与目标串共有 cnt 个位置字符不同，由于一次交换最多能同时修正 2 个错位字符，至少还需 ceil(cnt / 2) = (cnt + 1) >> 1 次交换，因此 f(s) 满足可采纳性（不高估真实距离）。
// 当目标串 s2 首次从优先队列弹出时，dist[s2] 即为最小相似度 k。
//
// 【图示推演】
// s1 = 「abc」, s2 = 「bca」
// 「abc」 错位数 cnt=3 ─> f=(3+1)>>1=2, 优先级 0+2=2
// 扩展 ─> 「bac」: dist=1, 错位数 cnt=2 ─> f=(2+1)>>1=1, 优先级 1+1=2
// 扩展 ─> 「bca」: dist=2, 错位数 cnt=0 ─> f=0, 优先级 2+0=2 命中返回 2
//
// 【复杂度分析】
// 时间复杂度：启发式搜索在错位较少方向优先推进，实际访问状态数显著少于普通 BFS。
// 空间复杂度：O(状态数 * n)，用于维护距离映射 dist 与优先队列。
// ============================================================================

func kSimilarity(s1 string, s2 string) int {
	next := func(s string) []string {
		i := 0
		res := []string{}
		for ; s[i] == s2[i]; i++ {
		}
		for j := i + 1; j < len(s1); j++ {
			// 剪枝枚举后继状态：只与能修正位置 i 的未归位位置 j 交换
			if s[j] == s2[i] && s[j] != s2[j] {
				res = append(res, s[:i]+string(s[j])+s[i+1:j]+string(s[i])+s[j+1:])
			}
		}
		return res
	}

	f := func(s string) int {
		cnt := 0
		for i := range s {
			if s[i] != s2[i] {
				cnt++
			}
		}
		// 每步交换最多消除两处差异，故 (cnt+1)>>1 为合法下界估价
		return (cnt + 1) >> 1
	}

	q := hp{pair{f(s1), s1}}
	dist := map[string]int{s1: 0}
	for {
		s := heap.Pop(&q).(pair).s
		// 目标串首次出堆即保证已找到最少交换次数
		if s == s2 {
			return dist[s]
		}
		for _, nxt := range next(s) {
			// 满足松弛条件时更新最短距离并按 f_total 重新入堆
			if v, ok := dist[nxt]; !ok || v > dist[s]+1 {
				dist[nxt] = dist[s] + 1
				heap.Push(&q, pair{dist[nxt] + f(nxt), nxt})
			}
		}
	}
}

type pair struct {
	v int
	s string
}
type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.v < b.v
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }