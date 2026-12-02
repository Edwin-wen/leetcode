// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法一：DFS + 位运算状态压缩
// 【算法思路】
// 一条路径能重排为回文，当且仅当路径上出现次数为奇数的数字至多有 1 个。
// 由于节点值仅在 1..9 之间，用 10 位二进制整数 mask 的第 v 位记录数字 v 出现次数的奇偶性（异或 1 << v）。
// DFS 到达叶子节点时，判断 mask & (mask - 1) == 0（即二进制中至多 1 个 1）即可 O(1) 判定是否为伪回文路径。
// 【图示推演】
// 路径 [2, 3, 3]：mask 变化 0 -> (1<<2) -> (1<<2)^(1<<3) -> (1<<2)
// 到达叶子：mask = 0b100, mask & (mask - 1) = 0 -> 伪回文(+1)
// 路径 [2, 3, 1]：mask = (1<<2)^(1<<3)^(1<<1) = 0b1110, mask & (mask - 1) != 0 -> 非伪回文
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)（最坏 O(n)），其中 n 为节点数，h 为树高。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func pseudoPalindromicPaths(root *TreeNode) int {
	var dfs func(*TreeNode, int) int
	dfs = func(root *TreeNode, mask int) int {
		if root == nil {
			return 0
		}
		// 异或翻转当前节点值对应的奇偶状态位
		mask ^= 1 << root.Val
		if root.Left == nil && root.Right == nil {
			// 叶子节点处用 mask&(mask-1)==0 判断奇数次数字是否至多 1 个
			if mask&(mask-1) == 0 {
				return 1
			}
			return 0
		}
		// 递归累加左右子树的伪回文路径总数
		return dfs(root.Left, mask) + dfs(root.Right, mask)
	}
	return dfs(root, 0)
}
