// ============================================================================
// 2385. 感染二叉树需要的总时间 - 方法一：两次 DFS
// 【题目描述】
// 给你一棵二叉树的根节点 root ，二叉树中节点的值 互不相同 。另给你一个整数 start 。在第 0 分钟，感染 将会从值为 start 的节点开始爆发。
//
// 每分钟，如果节点满足以下全部条件，就会被感染：
//
// - 节点此前还没有感染。
//
// - 节点与一个已感染节点相邻。
//
// 返回感染整棵树需要的分钟数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,5,3,null,4,10,6,9,2], start = 3
// 输出：4
// 解释：节点按以下过程被感染：
// - 第 0 分钟：节点 3
// - 第 1 分钟：节点 1、10、6
// - 第 2 分钟：节点5
// - 第 3 分钟：节点 4
// - 第 4 分钟：节点 9 和 2
// 感染整棵树需要 4 分钟，所以返回 4 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1], start = 1
// 输出：0
// 解释：第 0 分钟，树中唯一一个节点处于感染状态，返回 0 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// - 每个节点的值 互不相同
//
// - 树中必定存在值为 start 的节点
//
// 【算法思路】
// 感染沿树的无向边每分钟向外扩散一层，因此感染整棵树的总时间等价于以 start 为根时树的最大深度（最远节点距离）。
// 第一次 DFS 遍历二叉树，将每条父子边双向写入无向邻接表 g；第二次从 start 出发做 DFS，传递父节点 fa 防止走回头路，递归求最大深度。
// 【图示推演】
// 以 root = [1,5,3,null,4,10,6,9,2], start = 3 为例：
//   建无向图后以 3 为起点扩散：
//   t=0: 3
//   t=1: 3 -> {1, 10, 6}
//   t=2: 1 -> {5}
//   t=3: 5 -> {4}
//   t=4: 4 -> {9, 2}  => 最远距离为 4
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，建图与求最远距离各遍历一次。
// 空间复杂度：O(n)，用于存储无向邻接表与递归调用栈。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func amountOfTime(root *TreeNode, start int) int {
	g := map[int][]int{}
	var dfs func(*TreeNode, *TreeNode)
	dfs = func(node, fa *TreeNode) {
		if node == nil {
			return
		}
		if fa != nil {
			// 建立父子节点之间的无向边
			g[node.Val] = append(g[node.Val], fa.Val)
			g[fa.Val] = append(g[fa.Val], node.Val)
		}
		dfs(node.Left, node)
		dfs(node.Right, node)
	}
	var dfs2 func(int, int) int
	dfs2 = func(node, fa int) (ans int) {
		for _, nxt := range g[node] {
			// 跳过父节点，向其余邻接点递归求深度
			if nxt != fa {
				ans = max(ans, 1+dfs2(nxt, node))
			}
		}
		return
	}
	dfs(root, nil)
	// 从 start 出发计算最远感染时间
	return dfs2(start, -1)
}
