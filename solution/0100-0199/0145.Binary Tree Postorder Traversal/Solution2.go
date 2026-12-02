// ============================================================================
// 145. 二叉树的后序遍历 - 方法二：栈实现后序遍历
//
// 【算法思路】
// 后序遍历顺序是「左 -> 右 -> 根」，将其完全反转恰好得到「根 -> 右 -> 左」。
// 「根 -> 右 -> 左」与前序遍历对称，只需用栈先弹出并记录根，再「先压左孩子、后压右孩子」；
// 最后将收集到的序列整体反转（或直接头插到链表首部），即可得到正确的后序遍历结果。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
// 1. stk=[1] -> 弹出 1, ans=[1], 压右 2 -> stk=[2]
// 2. 弹出 2  -> ans=[1,2], 压左 3      -> stk=[3]
// 3. 弹出 3  -> ans=[1,2,3], stk 空
// 4. 反转 ans => [3, 2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点出入栈各一次，反转耗时 O(n)。
// 空间复杂度：O(n)，显式栈最多保存 O(n) 个节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func postorderTraversal(root *TreeNode) (ans []int) {
	if root == nil {
		return
	}
	stk := []*TreeNode{root}
	for len(stk) > 0 {
		node := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		// 记录当前节点值，先构造「根-右-左」序列
		ans = append(ans, node.Val)
		// 先压入左节点再压入右节点，使右子树优先出栈
		if node.Left != nil {
			stk = append(stk, node.Left)
		}
		if node.Right != nil {
			stk = append(stk, node.Right)
		}
	}
	// 双指针原地反转序列，得到「左-右-根」
	for i, j := 0, len(ans)-1; i < j; i, j = i+1, j-1 {
		ans[i], ans[j] = ans[j], ans[i]
	}
	return
}