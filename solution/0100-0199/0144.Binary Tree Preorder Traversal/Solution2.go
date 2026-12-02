// ============================================================================
// 144. 二叉树的前序遍历 - 方法二：栈实现非递归遍历
//
// 【算法思路】
// 用显式栈模拟系统递归调用，保持「根 -> 左 -> 右」的出栈处理顺序。
// 每次从栈顶弹出节点并记录其值后，由于栈具有后进先出（LIFO）性质，
// 必须先将右孩子入栈、再将左孩子入栈，才能保证下一轮优先弹出左孩子。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, 5] 为例（1 的左为 2、右为 3，2 的左为 4、右为 5）：
// 初始: stk = [1],       ans = []
// 弹出 1: ans=[1],       先压右 3 再压左 2 -> stk = [3, 2]
// 弹出 2: ans=[1,2],     先压右 5 再压左 4 -> stk = [3, 5, 4]
// 依次弹出 4, 5, 3 -> ans = [1, 2, 4, 5, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈和出栈各一次。
// 空间复杂度：O(n)，栈中最多同时存放 O(n) 个节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func preorderTraversal(root *TreeNode) (ans []int) {
	if root == nil {
		return
	}
	stk := []*TreeNode{root}
	for len(stk) > 0 {
		// 从切片末尾弹出栈顶节点并记录节点值
		node := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		ans = append(ans, node.Val)
		// 先将右子节点入栈，延后其访问时机
		if node.Right != nil {
			stk = append(stk, node.Right)
		}
		// 再将左子节点入栈，保证左子树优先出栈
		if node.Left != nil {
			stk = append(stk, node.Left)
		}
	}
	return
}