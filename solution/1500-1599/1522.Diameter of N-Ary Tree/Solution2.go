// ============================================================================
// 1522. N 叉树的直径 - 方法二：建图 + 两次 DFS
// 【算法思路】
// 先递归遍历 N 叉树，将父子关系建成无向图 g。
// 利用树的直径性质：从任意节点（如 root）出发 DFS 找到最远节点 next，再从 next 出发做第二次 DFS，所得最远距离即为树的直径。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2, 4] 为例：
//   建无向图后第一次从 1 出发: 最远点为 5（距离 2）
//   第二次从 5 出发: 5 -> 3 -> 1 -> 2（距离 3）
//   两次 DFS 得到直径 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(n)，建图与两次 DFS 均线性遍历所有节点与边。
// 空间复杂度：O(n)，用于存储无向邻接表、访问集合及递归栈。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

func diameter(root *Node) int {
	g := make(map[*Node][]*Node)
	vis := make(map[*Node]bool)
	next := root
	ans := 0
	var build func(root *Node)
	build = func(root *Node) {
		if root == nil {
			return
		}
		for _, child := range root.Children {
			// 将父子关系连成无向边
			g[root] = append(g[root], child)
			g[child] = append(g[child], root)
			build(child)
		}
	}
	build(root)
	var dfs func(u *Node, t int)
	dfs = func(u *Node, t int) {
		if vis[u] {
			return
		}
		vis[u] = true
		if t > ans {
			ans = t
			next = u
		}
		if vs, ok := g[u]; ok {
			for _, v := range vs {
				dfs(v, t+1)
			}
		}
	}
	// 第一次 DFS 从根出发寻找最远端点 next
	dfs(next, 0)
	vis = make(map[*Node]bool)
	// 第二次 DFS 从 next 出发求得树直径
	dfs(next, 0)
	return ans
}
