// ============================================================================
// 114. 二叉树展开为链表 - 方法二：先置左空再拼接右链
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