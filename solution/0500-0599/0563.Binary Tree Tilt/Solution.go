// ============================================================================
// 563. 二叉树的坡度 - 方法一：递归（后序遍历）
//
// 【算法思路】
// 每个节点的坡度等于左右子树节点值之和的绝对值差，整棵树的坡度是所有节点坡度之和。
// 通过后序 DFS 自底向上返回子树节点总和，回溯时顺便把 |l - r| 累加到全局答案 ans 中。
//
// 【图示推演】
//       4 (|10-16|=6)     后序回溯过程:
//      ╱ ╲                node=3,5,7 -> 坡度 0, 返回和 3,5,7
//     2   9 (|0-7|=7)     node=2     -> |3-5|=2, 返回和 3+5+2=10
//    ╱ ╲   ╲              node=9     -> |0-7|=7, 返回和 0+7+9=16
//   3   5   7             node=4     -> |10-16|=6, 总坡度=2+7+6=15
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈空间）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findTilt(root *TreeNode) (ans int) {
	var dfs func(*TreeNode) int
	dfs = func(root *TreeNode) int {
		// 空节点返回 0
		if root == nil {
			return 0
		}
		// 递归计算左右子树的节点和 l 与 r
		l, r := dfs(root.Left), dfs(root.Right)
		// 累加当前节点坡度，返回当前子树所有节点之和
		ans += abs(l - r)
		return l + r + root.Val
	}
	dfs(root)
	return
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}
