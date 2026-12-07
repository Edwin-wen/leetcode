// ============================================================================
// 323. 无向图中连通分量的数目 - 方法二：并查集
//
// 【题目描述】
// 你有一个包含 n 个节点，下标从 0 到 n - 1 的图。给定一个整数 n 和一个数组 edges ，其中 edges[i] = [a_i, b_i] 表示图中 a_i 和 b_i 之间有一条边。
//
// 返回 图中已连接分量的数目 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0, 1], [1, 2], [3, 4]]
// 输出: 2
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0,1], [1,2], [2,3], [3,4]]
// 输出: 1
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 1 <= edges.length <= 5000
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i <= b_i < n
//
// - a_i != b_i
//
// - edges 中不会出现重复的边
//
// 【算法思路】
// 初始时有 n 个互不连通的独立节点，即连通分量数目为 n。
// 使用带路径压缩和按规模合并的并查集遍历每条边 (a, b)：若 a 和 b 原先不属于同一连通块，则合并二者并将连通分量总数减 1。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   初始集合: {0}, {1}, {2}, {3}, {4}  (分量数 = 5)
//   边 [0,1]: 合并 0, 1 -> {0,1}, {2}, {3}, {4} (分量数 = 4)
//   边 [1,2]: 合并 1, 2 -> {0,1,2}, {3}, {4}    (分量数 = 3)
//   边 [3,4]: 合并 3, 4 -> {0,1,2}, {3,4}       (分量数 = 2)
//
// 【复杂度分析】
// 时间复杂度：O(n + m * α(n))，其中 α(n) 为反阿克曼函数，近似常数。
// 空间复杂度：O(n)，用于维护父节点数组 p 与集合大小数组 size。
// ============================================================================

type unionFind struct {
	p, size []int
}

func newUnionFind(n int) *unionFind {
	p := make([]int, n)
	size := make([]int, n)
	// 初始化各节点父节点为自身且集合大小为 1
	for i := range p {
		p[i] = i
		size[i] = 1
	}
	return &unionFind{p, size}
}

func (uf *unionFind) find(x int) int {
	// 路径压缩查找所在集合的根节点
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
	// 按集合大小合并两棵树以控制树高
	if uf.size[pa] > uf.size[pb] {
		uf.p[pb] = pa
		uf.size[pa] += uf.size[pb]
	} else {
		uf.p[pa] = pb
		uf.size[pb] += uf.size[pa]
	}
	return true
}

func countComponents(n int, edges [][]int) int {
	uf := newUnionFind(n)
	// 边两端点成功合并后，连通分量数减 1
	for _, e := range edges {
		if uf.union(e[0], e[1]) {
			n--
		}
	}
	return n
}