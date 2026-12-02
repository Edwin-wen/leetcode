// ============================================================================
// 156. 上下翻转二叉树 - 方法一：递归
//
// 【算法思路】
// 由题意知树的每个右节点均为叶子且必有左兄弟，因此整棵树呈「沿左链向下延伸、右挂叶子」的形态。
// 递归策略：
// 1. 递归基：若 root 为空或没有左子节点，root 本身即为最左叶子（翻转后的新根节点），直接返回；
// 2. 递归向下翻转 root->left，取得整棵树的新根 newRoot；
// 3. 回溯重接：令原左子节点 root->left 的右指针指向原根 root，左指针指向原右兄弟 root->right；
// 4. 清空原根 root 的左右指针以断开旧连接（防止形成环），返回 newRoot。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, 5] 为例：
// 原树:      1         翻转过程：
//           ╱ ╲        1) 递归至 4（无左子），newRoot = 4
//          2   3       2) 回到 2：2.left(4).right=2, 4.left=5, 清空 2 的左右 -> 4->(5,2)
//         ╱ ╲          3) 回到 1：1.left(2).right=1, 2.left=3, 清空 1 的左右 -> 2->(3,1)
//        4   5         最终结构：[4, 5, 2, null, null, 3, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，沿左链每个节点访问一次。
// 空间复杂度：O(n)，递归栈深度等于树高（最坏为 n）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func upsideDownBinaryTree(root *TreeNode) *TreeNode {
	// 递归终点：抵达空树或没有左孩子的节点
	if root == nil || root.Left == nil {
		return root
	}
	// 先完成左子树的上下翻转并拿到整棵树的新根 newRoot
	newRoot := upsideDownBinaryTree(root.Left)
	// 把原根与原右兄弟重挂到原左子节点的右、左位置
	root.Left.Right = root
	root.Left.Left = root.Right
	// 清空当前根的旧指针防止成环
	root.Left = nil
	root.Right = nil
	return newRoot
}