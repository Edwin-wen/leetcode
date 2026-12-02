// ============================================================================
// 742. 二叉树最近的叶节点 - 方法一：DFS 建无向图 + BFS 最短路
//
// 【算法思路】
// 距离节点 k 最近的叶节点可能在其子树中，也可能经过父节点走向其他分支。
// 因此先通过 DFS 遍历二叉树，把父子之间的边同时加入无向邻接表 g[node]（包含空指针占位，BFS 时判空跳过）。
// 接着找到值为 k 的节点作为起点入队进行 BFS，最先出队且左右孩子均为空（node.left == node.right）的节点即为最近叶节点。
//
// 【图示推演】
// root = [1, 2, 3, 4, null, null, null, 5, null, 6], k = 2
// 无向图边: 1<->2, 1<->3, 2<->4, 4<->5, 5<->6
// BFS 从 2 出发: 第 0 层 {2}; 第 1 层 {1, 4};
// 第 2 层从 1 到达叶子 3 (边数 2), 从 4 到达 5 -> 先弹出叶子 3 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findClosestLeaf(root *TreeNode, k int) int {
	g := map[*TreeNode][]*TreeNode{}
	var dfs func(*TreeNode, *TreeNode)
	dfs = func(root, fa *TreeNode) {
		if root != nil {
			// 记录节点与父节点间的双向邻接关系，把树转为无向图
			g[root] = append(g[root], fa)
			g[fa] = append(g[fa], root)
			dfs(root.Left, root)
			dfs(root.Right, root)
		}
	}
	dfs(root, nil)
	q := []*TreeNode{}
	vis := map[*TreeNode]bool{}
	for node := range g {
		// 找出值为 k 的起始节点并加入 BFS 队列
		if node != nil && node.Val == k {
			q = append(q, node)
			vis[node] = true
			break
		}
	}
	for {
		node := q[0]
		q = q[1:]
		if node != nil {
			// 在无向图中按边数最短路最先出队的叶子（Left==Right==nil）即答案
			if node.Left == node.Right {
				return node.Val
			}
			for _, nxt := range g[node] {
				if !vis[nxt] {
					vis[nxt] = true
					q = append(q, nxt)
				}
			}
		}
	}
}