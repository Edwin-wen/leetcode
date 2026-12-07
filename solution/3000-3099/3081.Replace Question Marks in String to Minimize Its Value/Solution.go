// ============================================================================
// 3081. 替换字符串中的问号使分数最小 - 方法一：贪心 + 优先队列
//
// 【算法思路】
// 1. 某字母在最终字符串中出现 v 次时，无论其分布位置如何，对总分数的贡献恒为 0 + 1 + ... + (v-1) = v*(v-1)/2。
// 2. 为使总分数最小，每替换一个问号都应贪心地选择当前总出现次数最少的字母（次数相同时选字典序更小的字母），可用小根堆维护 26 个字母的 (频次, 字母)。
// 3. 将选出的 k 个替换字母收集到数组 t 中并按字典序升序排序，再从左到右依次填入原串的问号位置，从而在保证总分数最小的前提下使结果字典序最小。
//
// 【图示推演】
// 以 s = 「a?a?」 为例（已有 'a':2，问号数 k=2）：
// 第 1 个问号：堆顶为 (0, 'b') -> 选 'b'，堆中更新为 (1, 'b')
// 第 2 个问号：堆顶为 (0, 'c') -> 选 'c'，堆中更新为 (1, 'c')
// 将选出字母 t = ['b', 'c'] 排序后依次填入问号，得到 「abac」。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为字符串 s 的长度（小根堆大小固定为 26，瓶颈在最多 n 个替换字母的排序）。
// 空间复杂度：O(n)，用于存储替换字母列表及结果字符串。
// ============================================================================

func minimizeStringValue(s string) string {
	cnt := [26]int{}
	k := 0
	for _, c := range s {
		if c == '?' {
			k++
		} else {
			cnt[c-'a']++
		}
	}
	// 使用自定义小根堆按 (频次, 字母) 升序维护 26 个字母
	pq := hp{}
	for i, c := range cnt {
		heap.Push(&pq, pair{c, i})
	}
	t := make([]int, k)
	for i := 0; i < k; i++ {
		// 贪心弹出频次最少的字母记入 t，频次加一后重新入堆
		p := heap.Pop(&pq).(pair)
		t[i] = p.c
		p.v++
		heap.Push(&pq, p)
	}
	// 对选出的替换字母排序后按顺序填入问号位置
	sort.Ints(t)
	cs := []byte(s)
	j := 0
	for i, c := range cs {
		if c == '?' {
			cs[i] = byte(t[j] + 'a')
			j++
		}
	}
	return string(cs)
}

type pair struct{ v, c int }
type hp []pair

func (h hp) Len() int           { return len(h) }
func (h hp) Less(i, j int) bool { return h[i].v < h[j].v || h[i].v == h[j].v && h[i].c < h[j].c }
func (h hp) Swap(i, j int)      { h[i], h[j] = h[j], h[i] }
func (h *hp) Push(v any)        { *h = append(*h, v.(pair)) }
func (h *hp) Pop() any          { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }