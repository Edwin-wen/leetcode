// ============================================================================
// 572. 另一棵树的子树 - 方法一：DFS 递归匹配
//
// 【题目描述】
// 给你两棵二叉树 root 和 subRoot 。检验 root 中是否包含和 subRoot 具有相同结构和节点值的子树。如果存在，返回 true ；否则，返回 false 。
//
// 二叉树 tree 的一棵子树包括 tree 的某个节点和这个节点的所有后代节点。tree 也可以看做它自身的一棵子树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,4,5,1,2], subRoot = [4,1,2]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,4,5,1,2,null,null,null,null,0], subRoot = [4,1,2]
// 输出：false
//
// 提示：
//
// - root 树上的节点数量范围是 [1, 2000]
//
// - subRoot 树上的节点数量范围是 [1, 1000]
//
// - -10^4 <= root.val <= 10^4
//
// - -10^4 <= subRoot.val <= 10^4
//
// 【算法思路】
// 设计辅助函数 same(p, q) 判断两棵二叉树结构和节点值是否完全相同。
// 在主函数 isSubtree 中遍历 root 的每个节点，只要以当前节点为根的子树与 subRoot 相同，或其左、右子树包含 subRoot 即返回 true。
//
// 【图示推演】
//       3               4
//      ╱ ╲             ╱ ╲
//     4   5    与     1   2   -> 在 root=3 处 same(3,4)=false
//    ╱ ╲                       递归左子树 root=4 -> same(4,4)=true 返回 true
//   1   2
//
// 【复杂度分析】
// 时间复杂度 O(n * m)，空间复杂度 O(max(n, m))（递归栈空间），其中 n、m 分别为两棵树的节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isSubtree(root *TreeNode, subRoot *TreeNode) bool {
	var same func(p, q *TreeNode) bool
	same = func(p, q *TreeNode) bool {
		// 两节点至少一方为空时，仅当两者皆为空才结构相同
		if p == nil || q == nil {
			return p == q
		}
		// 根节点值相等且左右子树均相同才判定两树相等
		return p.Val == q.Val && same(p.Left, q.Left) && same(p.Right, q.Right)
	}
	if root == nil {
		return false
	}
	// 依次尝试以当前节点、左孩子、右孩子为根匹配 subRoot
	return same(root, subRoot) || isSubtree(root.Left, subRoot) || isSubtree(root.Right, subRoot)
}
