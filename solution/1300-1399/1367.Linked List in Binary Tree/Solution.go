// ============================================================================
// 1367. 二叉树中的链表 - 方法一：递归
// 【算法思路】
// 设计辅助函数 dfs(head, root) 判断从树节点 root 出发是否存在一条向下路径与链表 head 逐节点匹配。
// 主函数 isSubPath 遍历二叉树的每个节点作为起点：若 dfs(head, root) 成立则返回 true，否则继续在左子树或右子树中寻找起点。
// 【图示推演】
// head = 4 -> 2 -> 8
// 树路径: 1 -> 4 -> 2 -> 8
// isSubPath(4, 1): dfs(4,1) 失败 -> 递归左子树 isSubPath(4, 4) -> dfs(4,4)->dfs(2,2)->dfs(8,8)->dfs(null) 返回 true
// 【复杂度分析】
// 时间复杂度：O(n * min(2^L, n))，空间复杂度：O(h)，其中 n 为树节点数，L 为链表长度，h 为树高。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isSubPath(head *ListNode, root *TreeNode) bool {
	if root == nil {
		return false
	}
	// 以当前节点为起点匹配，或递归在左右子树中寻找起点
	return dfs(head, root) || isSubPath(head, root.Left) || isSubPath(head, root.Right)
}

func dfs(head *ListNode, root *TreeNode) bool {
	// 链表匹配完成，返回 true
	if head == nil {
		return true
	}
	if root == nil || head.Val != root.Val {
		return false
	}
	// 值匹配后继续向下递归匹配左右子树
	return dfs(head.Next, root.Left) || dfs(head.Next, root.Right)
}