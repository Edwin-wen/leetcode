// ============================================================================
// 839. 相似字符串组 - 方法一：并查集
// 【算法思路】
// 题目保证 strs 中所有字符串互为字母异位词，因此两个字符串相似（相等或交换两个位置后相等）当且仅当它们对应位置字符不同的个数 diff <= 2。
// 相似关系具有传递性，相似字符串组的数量即无向图的连通分量个数，适合用带路径压缩和按秩合并的并查集维护。
// 初始连通分量数为 n，枚举所有字符串对 (i, j)：若 diff <= 2 且并查集合并成功，则连通分量数减 1；最终剩余的连通分量数即为答案。
// 【图示推演】
// 以 strs = [「tars」, 「rats」, 「arts」, 「star」] 为例（初始 cnt = 4）：
//   (0,1) tars vs rats: diff=2 -> 合并，cnt=3 ({0,1}, {2}, {3})
//   (1,2) rats vs arts: diff=2 -> 合并，cnt=2 ({0,1,2}, {3})
//   star 与其余串 diff 均 > 2 -> 独立成组，最终返回 2。
// 【复杂度分析】
// 时间复杂度：O(n^2 * (m + α(n)))，枚举 O(n^2) 对字符串，每对比较耗时 O(m)。
// 空间复杂度：O(n)，用于并查集的父指针数组与集合大小数组。
// ============================================================================

type unionFind struct {
	p, size []int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	size := make([]int, n)
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size}
}

func (uf *unionFind) find(x int) int {
	if uf.p[x] != x {
		// 路径压缩查找所属连通块根节点
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	pa, pb := uf.find(a), uf.find(b)
	if pa == pb {
		return false
	}
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func numSimilarGroups(strs []string) int {
	n := len(strs)
	uf := newUnionFind(n)
	for i, s := range strs {
		for j, t := range strs[:i] {
			diff := 0
			for k := range s {
				// 统计两个字母异位词对应位置不同的字符数
				if s[k] != t[k] {
					diff++
				}
			}
			// 若相似（diff <= 2）且成功合并，则连通分量数减 1
			if diff <= 2 && uf.union(i, j) {
				n--
			}
		}
	}
	return n
}
