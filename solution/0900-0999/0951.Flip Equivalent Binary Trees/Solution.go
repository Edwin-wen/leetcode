// ============================================================================
// 951. 翻转等价二叉树 - 方法一：递归（深度优先搜索）
// 【题目描述】
// 我们可以为二叉树 T 定义一个 翻转操作 ，如下所示：选择任意节点，然后交换它的左子树和右子树。
//
// 只要经过一定次数的翻转操作后，能使 X 等于 Y，我们就称二叉树 X 翻转 等价 于二叉树 Y。
//
// 这些树由根节点 root1 和 root2 给出。如果两个二叉树是翻转 等价 的树，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [1,2,3,4,5,6,null,null,null,7,8], root2 = [1,3,2,null,6,4,5,null,null,null,null,8,7]
// 输出：true
// 解释：我们翻转值为 1，3 以及 5 的三个节点。
//
// 示例 2:
//
// 输入: root1 = [], root2 = []
// 输出: true
//
// 示例 3:
//
// 输入: root1 = [], root2 = [1]
// 输出: false
//
// 提示：
//
// - 每棵树节点数在 [0, 100] 范围内
//
// - 每棵树中的每个值都是唯一的、在 [0, 99] 范围内的整数
//
// 【算法思路】
// 两棵二叉树翻转等价，当且仅当根节点值相同，且它们的左右子树满足以下两种情况之一：
// 1）不翻转当前节点：root1.left 与 root2.left 翻转等价，且 root1.right 与 root2.right 翻转等价；
// 2）翻转当前节点：root1.left 与 root2.right 翻转等价，且 root1.right 与 root2.left 翻转等价。递归判断即可。
// 【图示推演】
// 例：root1 = [1, 2, 3]，root2 = [1, 3, 2]
// 根 1 == 1：检查「不翻转」(2 vs 3 失败) 或「翻转」(2 vs 2 且 3 vs 3 成功)
// 由于翻转分支返回 true，整体返回 true。
// 【复杂度分析】
// 时间复杂度：O(min(n1, n2))，因树中节点值唯一，每层最多只有一条分支的根节点值匹配。空间复杂度：O(min(h1, h2))，为递归栈深度。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func flipEquiv(root1 *TreeNode, root2 *TreeNode) bool {
	var dfs func(root1, root2 *TreeNode) bool
	dfs = func(root1, root2 *TreeNode) bool {
		// 两节点相同或同时为空，返回 true
		if root1 == root2 || (root1 == nil && root2 == nil) {
			return true
		}
		// 单边为空或值不相等，返回 false
		if root1 == nil || root2 == nil || root1.Val != root2.Val {
			return false
		}
		// 分别尝试不翻转与翻转左右子树两种匹配方式
		return (dfs(root1.Left, root2.Left) && dfs(root1.Right, root2.Right)) || (dfs(root1.Left, root2.Right) && dfs(root1.Right, root2.Left))
	}
	return dfs(root1, root2)
}