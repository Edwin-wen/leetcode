// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法一：中序遍历
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列天然严格递增，因此中序遍历访问到的第 k 个节点即为整棵树第 k 小的元素。
// 使用显式栈模拟中序遍历：不断向左下压栈直至为空，每次弹栈访问节点时将 k 减 1，一旦 k == 0 立刻返回当前节点值，从而无需遍历完后续节点。
//
// 【图示推演】
// 以 BST root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例：
//   压左链入栈: [5, 3, 2, 1]
//   弹出 1 -> k=2 (右空)
//   弹出 2 -> k=1 (右空)
//   弹出 3 -> k=0 => 命中！直接返回 3（节点 4、5、6 无需访问）。
//
// 【复杂度分析】
// 时间复杂度：O(H + k)，其中 H 为树高（平衡时 O(log n)，最坏退化为 O(n)），先沿左链下探 H 步再弹出 k 个节点。
// 空间复杂度：O(H)，显式栈最多保存从根到叶路径上的 H 个节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func kthSmallest(root *TreeNode, k int) int {
	stk := []*TreeNode{}
	for root != nil || len(stk) > 0 {
		if root != nil {
			// 不断向左下压栈，将较小节点依次留在栈顶
			stk = append(stk, root)
			root = root.Left
		} else {
			root = stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			// 弹栈访问当前最小节点并递减计数 k，归零即返回
			k--
			if k == 0 {
				return root.Val
			}
			// 左子树与自身访问完毕，切入右子树继续遍历
			root = root.Right
		}
	}
	return 0
}