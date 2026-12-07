// ============================================================================
// 549. 二叉树最长连续序列 II - 方法一：后序遍历返回单侧连续链长
//
// 【题目描述】
// 给定二叉树的根 root ，返回树中最长连续路径的长度。
//
// 连续路径是路径中相邻节点的值相差 1 的路径。此路径可以是增加或减少。
//
// - 例如， [1,2,3,4] 和 [4,3,2,1] 都被认为有效，但路径 [1,2,4,3] 无效。
//
// 另一方面，路径可以是子-父-子顺序，不一定是父子顺序。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [1,2,3]
// 输出: 2
// 解释: 最长的连续路径是 [1, 2] 或者 [2, 1]。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [2,1,3]
// 输出: 3
// 解释: 最长的连续路径是 [1, 2, 3] 或者 [3, 2, 1]。
//
// 提示：
//
// - 树上所有节点的值都在 [1, 3 * 10^4] 范围内。
//
// - -3 * 10^4 <= Node.val <= 3 * 10^4
//
// 【算法思路】
// 本题路径既可递增也可递减，且允许以任意节点为拐点呈「子 -> 父 -> 子」形态连接。
// 设计递归函数 dfs(root) 返回二元组 [incr, decr]：其中 incr 表示以 root 为起点向下延伸（满足节点值向子节点方向逐个减 1，即从子节点向 root 递增）的最长连续链节点数；decr 表示从子节点向 root 递减的最长连续链节点数（仅含 root 自身时初值均为 1）。
// 若左/右子节点值比 root->val 小 1 则更新 incr = max(incr, child[0] + 1)；若比 root->val 大 1 则更新 decr = max(decr, child[1] + 1)。经过当前节点拐弯的最长路径由一侧递增链与另一侧递减链拼接而成，长度为 incr + decr - 1（root 计重一次故减 1）。
//
// 【图示推演】
// 示例：root = [2, 1, 3]（2 的左子为 1，右子为 3）
// 叶子 1、3：均返回 [1, 1]，ans 更新为 1
// 根 2：左子 1 满足 1+1==2 -> incr = 1+1 = 2；右子 3 满足 3-1==2 -> decr = 1+1 = 2
// 经过根 2 的路径长度 = incr + decr - 1 = 2 + 2 - 1 = 3（即 1->2->3 或 3->2->1），最终返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在后序遍历中被处理一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度在最坏链状树下为 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func longestConsecutive(root *TreeNode) int {
	ans := 0
	var dfs func(root *TreeNode) []int
	dfs = func(root *TreeNode) []int {
		if root == nil {
			return []int{0, 0}
		}
		// 初始化经过自身的最长向上递增/递减连续长度为 1
		incr, decr := 1, 1
		left := dfs(root.Left)
		right := dfs(root.Right)
		if root.Left != nil {
			// 根据左子节点与当前节点值差为 +1 或 -1 分别延长对应方向链长
			if root.Left.Val+1 == root.Val {
				incr = left[0] + 1
			}
			if root.Left.Val-1 == root.Val {
				decr = left[1] + 1
			}
		}
		if root.Right != nil {
			if root.Right.Val+1 == root.Val {
				incr = max(incr, right[0]+1)
			}
			if root.Right.Val-1 == root.Val {
				decr = max(decr, right[1]+1)
			}
		}
		// 两侧单向链在当前节点汇合形成最长连续路径，减 1 去重后更新答案
		ans = max(ans, incr+decr-1)
		return []int{incr, decr}
	}
	dfs(root)
	return ans
}