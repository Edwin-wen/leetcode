// ============================================================================
// 654. 最大二叉树 - 方法三：单调递减栈
//
// 【算法思路】
// 观察笛卡尔树（最大二叉树）的结构性质：每个节点 v 的父节点，是它左侧最近的大于 v 的元素和右侧最近的大于 v 的元素中较小的那一个。
// 从左到右扫描 nums，维护一个节点值单调递减的栈 stk：
// 1) 当栈顶元素的值小于当前值 v 时，不断弹出栈顶并用 last 记录最后一个弹出的节点（它是 v 左侧所有比 v 小的元素中的最大值），循环结束后令 node->left = last；
// 2) 弹出结束后若栈非空，此时栈顶是 v 左侧最近的大于 v 的节点，暂时将 v 挂为栈顶的右孩子（stk.top()->right = node），若右侧还有更大者出现，未来会被新的节点覆盖修正；
// 3) 将当前节点压入栈中。遍历完毕后，栈底元素即为全局最大值（树根）。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// v=3: stk=[3]; v=2: 3.right=2, stk=[3,2]; v=1: 2.right=1, stk=[3,2,1]
// v=6: 依次弹出 1,2,3 (last=3), 6.left=3, stk=[6]
// v=0: 6.right=0, stk=[6,0]; v=5: 弹出 0 (last=0), 5.left=0, 6.right=5, stk=[6,5]
// 最终栈底 6 为整棵最大二叉树的根节点
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个元素最多入栈一次、出栈一次。
// - 空间复杂度：O(n)，单调栈最多同时保存 n 个树节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func constructMaximumBinaryTree(nums []int) *TreeNode {
	stk := []*TreeNode{}
	for _, v := range nums {
		node := &TreeNode{Val: v}
		var last *TreeNode
		// 弹出比 v 小的栈顶元素，last 记录其中最靠左的极大节点作为左子树
		for len(stk) > 0 && stk[len(stk)-1].Val < v {
			last = stk[len(stk)-1]
			stk = stk[:len(stk)-1]
		}
		node.Left = last
		// 栈顶元素大于 v，将当前节点挂到栈顶的右指针上
		if len(stk) > 0 {
			stk[len(stk)-1].Right = node
		}
		stk = append(stk, node)
	}
	// 栈底 stk[0] 即全局最大值对应的根节点
	return stk[0]
}