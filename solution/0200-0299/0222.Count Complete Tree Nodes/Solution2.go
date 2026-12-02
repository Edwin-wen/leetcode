// ============================================================================
// 222. 完全二叉树的节点个数 - 方法二：二分查找（利用完全二叉树高度性质）
//
// 【算法思路】
// 完全二叉树除最底层外每层全满，且最底层节点集中在左侧。分别沿最左路径统计当前根的左子树高度 left 与右子树高度 right：
// 若 left == right，说明左子树必为满二叉树（最后一层已填满且落入右子树），左子树加根节点共 2^left 个节点，只需递归右子树；
// 若 left > right，说明右子树已退到底层且为少一层的满二叉树，右子树加根节点共 2^right 个节点，只需递归左子树。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, 6] 为例：
//         1          left = depth(2) = 2 (路径 2->4)
//        ╱ ╲         right = depth(3) = 2 (路径 3->6)
//       2   3        left == right => 左子树满，贡献 1<<2 = 4，递归右子树(3)
//      ╱ ╲ ╱
//     4  5 6         对子树(3): left = depth(6) = 1, right = depth(null) = 0
//                    left > right => 右子树满(空)，贡献 1<<0 = 1，递归左子树(6)得 1
//   总节点数 = 4 + 1 + 1 = 6。
//
// 【复杂度分析】
// 时间复杂度：O((log n)^2)，每次递归沿最左链求高耗时 O(log n)，最多递归 O(log n) 层。
// 空间复杂度：O(log n)，递归调用栈的深度等于完全二叉树的高度。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func countNodes(root *TreeNode) int {
	if root == nil {
		return 0
	}
	// 统计左右子树的高度（沿最左路径）
	left, right := depth(root.Left), depth(root.Right)
	if left == right {
		// 高度相等意味着左子树为满二叉树，左子树加根共 1<<left，仅需递归右子树
		return (1 << left) + countNodes(root.Right)
	}
	// 否则右子树为满二叉树，右子树加根共 1<<right，仅需递归左子树
	return (1 << right) + countNodes(root.Left)
}

func depth(root *TreeNode) (d int) {
	// 不断向左下移统计高度，时间复杂度 O(log n)
	for ; root != nil; root = root.Left {
		d++
	}
	return
}