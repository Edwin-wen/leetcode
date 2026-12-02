// ============================================================================
// 1489. 找到最小生成树里的关键边和伪关键边 - 方法一：Kruskal 算法
//
// 【算法思路】
// 1. 给每条边附带原始下标后按边权升序排序，先用 Kruskal 算法配合并查集求出原图的最小生成树（MST）总权值 v。
// 2. 依次枚举每条边 e = (f, t, w, i) 进行两次 Kruskal 判定：
//    - 判定关键边：跳过边 i 求 MST。若最终连通分量数 > 1（图不连通）或最小生成树权值 k > v，说明缺少边 i 无法得到权值为 v 的 MST，边 i 为关键边。
//    - 判定伪关键边：若边 i 不是关键边，强制先将边 i 加入并查集（初始权值 k = w），再对其余边执行 Kruskal。若最终总权值 k == v，说明边 i 可以出现在某棵 MST 中，为伪关键边。
//
// 【图示推演】
// 原图 MST 权值 v，枚举每条边 i：
//   1) 删边 i 跑 Kruskal -> 不连通 或 权值 > v ?  是 -> 加入关键边 ans[0]
//   2) 否则强选边 i 跑 Kruskal -> 权值 == v ?    是 -> 加入伪关键边 ans[1]
//   3) 否则（强选后权值 > v）                     -> 非 MST 边，忽略
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * alpha(n))，m 为边数，n 为顶点数，每条边至多做两次 Kruskal。
// - 空间复杂度：O(n + m)，用于并查集及边数组。
// ============================================================================

type unionFind struct {
	p []int
	n int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	for i := range p {
		p[i] = i
	}
	return &unionFind{p, n}
}

func (uf *unionFind) find(x int) int {
	if uf.p[x] != x {
		uf.p[x] = uf.find(uf.p[x])
	}
	return uf.p[x]
}

func (uf *unionFind) union(a, b int) bool {
	if uf.find(a) == uf.find(b) {
		return false
	}
	uf.p[uf.find(a)] = uf.find(b)
	uf.n--
	return true
}

func findCriticalAndPseudoCriticalEdges(n int, edges [][]int) [][]int {
	for i := range edges {
		edges[i] = append(edges[i], i)
	}
	// 记录原始下标并按边权升序排序
	sort.Slice(edges, func(i, j int) bool {
		return edges[i][2] < edges[j][2]
	})
	v := 0
	uf := newUnionFind(n)
	for _, e := range edges {
		f, t, w := e[0], e[1], e[2]
		// Kruskal 计算原图最小生成树总权值 v
		if uf.union(f, t) {
			v += w
		}
	}
	ans := make([][]int, 2)
	for _, e := range edges {
		f, t, w, i := e[0], e[1], e[2], e[3]
		uf = newUnionFind(n)
		k := 0
		for _, ne := range edges {
			x, y, z, j := ne[0], ne[1], ne[2], ne[3]
			if j != i && uf.union(x, y) {
				k += z
			}
		}
		// 跳过边 i 后无法连通或权值大于 v，属于关键边
		if uf.n > 1 || (uf.n == 1 && k > v) {
			ans[0] = append(ans[0], i)
			continue
		}
		uf = newUnionFind(n)
		uf.union(f, t)
		k = w
		for _, ne := range edges {
			x, y, z, j := ne[0], ne[1], ne[2], ne[3]
			if j != i && uf.union(x, y) {
				k += z
			}
		}
		// 强制先选边 i 后总权值仍等于 v，属于伪关键边
		if k == v {
			ans[1] = append(ans[1], i)
		}
	}
	return ans
}