// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法一：预处理 + 并查集 + 枚举
//
// 【算法思路】
// 合法路径恰好包含一个质数节点，先用埃氏筛预处理 [1, mx] 内的所有质数。
// 建图时仅将两端均为非质数的边用并查集合并，得到若干不含质数的连通块。
// 枚举每个质数节点 i，遍历其相邻的非质数连通块（大小依次为 c1, c2, ...），以 i 为端点的路径数为 sum(c)，以 i 为中间点的路径数为两两乘积之和。
//
// 【图示推演】
// 示例：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]，质数：2, 3, 5
// 非质数节点：1, 4（无边相连，各自构成大小为 1 的连通块）
// 质数 2 相邻非质数块：{1}(cnt=1), {4}(cnt=1)：
//   经过 {1}: ans += 1 + 1*0 = 1, t = 1
//   经过 {4}: ans += 1 + 1*1 = 2, t = 2  (共 3 条: 1-2, 4-2, 1-2-4)
// 质数 3 相邻非质数块：{1}(cnt=1) => ans += 1  (共 4 条)
//
// 【复杂度分析】
// - 时间复杂度 O(n * alpha(n))，埃氏筛预处理后并查集操作近似线性。
// - 空间复杂度 O(n)，用于存储邻接表、并查集与质数表。
// ============================================================================

const mx int = 1e5 + 10

var prime [mx]bool

func init() {
	for i := 2; i < mx; i++ {
		prime[i] = true
	}
	for i := 2; i < mx; i++ {
		if prime[i] {
			// 埃氏筛标记合数
			for j := i + i; j < mx; j += i {
				prime[j] = false
			}
		}
	}
}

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

func (uf *unionFind) getSize(x int) int {
	return uf.size[uf.find(x)]
}

func countPaths(n int, edges [][]int) (ans int64) {
	uf := newUnionFind(n + 1)
	g := make([][]int, n+1)
	for _, e := range edges {
		u, v := e[0], e[1]
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
		// 两端均非质数时合并到同一非质数连通块
		if !prime[u] && !prime[v] {
			uf.union(u, v)
		}
	}
	for i := 1; i <= n; i++ {
		if prime[i] {
			t := 0
			for _, j := range g[i] {
				if !prime[j] {
					cnt := uf.getSize(j)
					// 累加端点路径 cnt 与跨块路径 cnt*t
					ans += int64(cnt + cnt*t)
					// 更新已遍历的相邻非质数连通块总节点数
					t += cnt
				}
			}
		}
	}
	return
}