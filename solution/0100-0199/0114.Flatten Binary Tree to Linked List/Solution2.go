// ============================================================================
// 114. 二叉树展开为链表 - 方法二：先置左空再拼接右链
//
// 【题目描述】
// 给你二叉树的根结点 root ，请你将它展开为一个单链表：
//
// - 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
//
// - 展开后的单链表应该与二叉树 先序遍历 顺序相同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,5,3,4,null,6]
// 输出：[1,null,2,null,3,null,4,null,5,null,6]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中结点数在范围 [0, 2000] 内
//
// - -100
//
// 进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？
//
// 【算法思路】
// 与方法一等价的原地前驱拼接写法，在操作顺序上先暂存左右孩子：
// 1. 用局部变量 left、right 保存 root.Left 与 root.Right，并将 root.Left 置为 nil；
// 2. 若 left 非空，直接把 root.Right 指向 left，随后沿 left 一路走到最右节点；
// 3. 将暂存的 right 接到该最右节点的 Right 指针上；
// 4. 推进 root = root.Right 处理后续节点。
//
// 【图示推演】
// 对节点 1（left=2, right=5）：
//   1. 先断开 1.Left = nil；
//   2. 因 left(2) 非空，令 1.Right = 2；
//   3. 沿 2 向右找到尾节点 4，令 4.Right = 5；
//   4. 推进 root = 1.Right (即 2)，继续同样展开流程。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问常数次；空间复杂度：O(1)，原地调整指针。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func flatten(root *TreeNode) {
	for root != nil {
		// 先保存左右子树指针并将当前左指针置空
		left, right := root.Left, root.Right
		root.Left = nil
		if left != nil {
			// 若原左子树非空，直接将其挂到当前右指针并向右走到尾端
			root.Right = left
			for left.Right != nil {
				left = left.Right
			}
			// 把暂存的原右子树接到左子树最右节点之后
			left.Right = right
		}
		root = root.Right
	}
}