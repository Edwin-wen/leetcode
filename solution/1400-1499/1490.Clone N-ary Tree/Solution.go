// ============================================================================
// 1490. 克隆 N 叉树 - 方法一：递归
//
// 【算法思路】
// 1. N 叉树不含环和随机指针，可以直接通过深度优先递归完成深拷贝。
// 2. 递归基：若当前节点 root 为空，直接返回空指针。
// 3. 递归步骤：遍历 root.children，对每个子节点递归调用 cloneTree 并收集到新子节点列表 children 中，最后用 (root.val, children) 构造并返回新节点。
//
// 【图示推演】
// 示例：1 -> [3(->[5, 6]), 2, 4]
//   cloneTree(1)：依次递归 cloneTree(3), cloneTree(2), cloneTree(4)
//     cloneTree(3)：递归 cloneTree(5), cloneTree(6) -> 返回 3'([5', 6'])
//   汇总返回 1'([3', 2', 4'])
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点恰好被访问和复制一次。
// - 空间复杂度：O(h)，h 为 N 叉树的高度，即递归调用栈深度（不含返回的新树空间）。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

func cloneTree(root *Node) *Node {
	// 空节点直接返回 nil
	if root == nil {
		return nil
	}
	children := []*Node{}
	for _, child := range root.Children {
		// 递归克隆每个子节点
		children = append(children, cloneTree(child))
	}
	// 构造并返回当前节点的深拷贝
	return &Node{root.Val, children}
}