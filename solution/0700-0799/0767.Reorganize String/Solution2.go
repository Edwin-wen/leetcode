// ============================================================================
// 767. 重构字符串 - 方法二：贪心 + 哈希表 + 优先队列（大根堆）
//
// 【题目描述】
// 给定一个字符串 s ，检查是否能重新排布其中的字母，使得任意两个相邻字符不相同。
//
// 返回 s 的任意可能的重新排列。若不可行，返回空字符串 "" 。
//
// 示例 1:
//
// 输入: s = "aab"
// 输出: "aba"
//
// 示例 2:
//
// 输入: s = "aaab"
// 输出: ""
//
// 提示:
//
// - 1 <= s.length <= 500
//
// - s 只包含小写字母
//
// 【算法思路】
// 本题等价于「间隔 k = 2 重排字符串」的特例。先统计各字符出现次数，将所有 (频次, 字符) 放入大根堆，并维护一个冷却队列 q。
// 每次从堆顶取出当前剩余频次最高的字符拼接到结果末尾，随后将其剩余次数减 1 并压入冷却队列 q。
// 当冷却队列长度达到 k（本题 k = 2）时弹出队首，若其剩余频次仍大于 0 则重新放回大根堆；循环结束后若结果长度等于 n 则返回结果，否则返回空串。
//
// 【图示推演】
// 示例：s = 「aab」，k = 2，堆初始为 [(2, 'a'), (1, 'b')]
// 第1步：弹出 (2, 'a') -> ans=「a」，q=[(1, 'a')]
// 第2步：弹出 (1, 'b') -> ans=「ab」，q=[(1, 'a'), (0, 'b')]，队满2弹出 (1, 'a') 回堆
// 第3步：弹出 (1, 'a') -> ans=「aba」，q=[(0, 'b'), (0, 'a')]，堆空且 len(ans)==3 -> 返回 「aba」
//
// 【复杂度分析】
// - 时间复杂度：O(n log |Sigma|)，其中 n 为字符串长度，|Sigma| <= 26，每次堆操作耗时 O(log |Sigma|)。
// - 空间复杂度：O(|Sigma|)，用于频次表、大根堆与冷却队列（不计结果字符串）。
// ============================================================================

func reorganizeString(s string) string {
	return rearrangeString(s, 2)
}

func rearrangeString(s string, k int) string {
	// 统计每个字节字符的频次并全部压入自定义大根堆
	cnt := map[byte]int{}
	for i := range s {
		cnt[s[i]]++
	}
	pq := hp{}
	for c, v := range cnt {
		heap.Push(&pq, pair{v, c})
	}
	ans := []byte{}
	q := []pair{}
	// 循环从堆顶取出最高频字符拼接到结果，并将剩余频次减 1 后入队冷却
	for len(pq) > 0 {
		p := heap.Pop(&pq).(pair)
		v, c := p.v, p.c
		ans = append(ans, c)
		q = append(q, pair{v - 1, c})
		// 冷却队列满 k 个元素时出队，若剩余频次大于 0 则重新放回堆中
		if len(q) >= k {
			p = q[0]
			q = q[1:]
			if p.v > 0 {
				heap.Push(&pq, p)
			}
		}
	}
	// 检查构造出的字符串长度是否与原串一致
	if len(ans) == len(s) {
		return string(ans)
	}
	return ""
}

type pair struct {
	v int
	c byte
}

type hp []pair

func (h hp) Len() int { return len(h) }
func (h hp) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.v > b.v
}
func (h hp) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }