// ============================================================================
// 617. 合并二叉树 - 方法一：递归
//
// 【算法思路】
// 同时从两棵树的根节点出发同步前序遍历合并：
// 若某一方当前节点为空，则直接返回另一方子树；若双方均非空，则将两节点值相加构造新节点（或累加到其中一方），并递归合并左子树与右子树。
//
// 【图示推演】
//    树1: 1       树2: 2         合并后: 3
//        ╱ ╲          ╱ ╲               ╱ ╲
//       3   2        1   3             4   5
//      ╱                ╲   ╲           ╱ ╲   ╲
//     5                  4   7         5   4   7
//   root1=null 返回 root2; root2=null 返回 root1; 均非空则相加并递归左右
//
// 【复杂度分析】
// 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))（递归栈深度），其中 m, n 分别为两棵树的节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func mergeTrees(root1 *TreeNode, root2 *TreeNode) *TreeNode {
	// 若左树当前节点为空，直接返回右树节点
	if root1 == nil {
		return root2
	}
	// 若右树当前节点为空，直接返回左树节点
	if root2 == nil {
		return root1
	}
	// 两节点重合时创建新节点，其值为两者之和
	node := &TreeNode{Val: root1.Val + root2.Val}
	// 分别递归合并左、右子节点
	node.Left = mergeTrees(root1.Left, root2.Left)
	node.Right = mergeTrees(root1.Right, root2.Right)
	return node
}