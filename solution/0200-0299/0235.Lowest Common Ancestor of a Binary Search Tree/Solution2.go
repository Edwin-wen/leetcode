// ============================================================================
// 235. 二叉搜索树的最近公共祖先 - 方法二：递归
//
// 【算法思路】
// 与迭代思路相同，借助 BST 的数值大小分布规律做单支递归裁剪：从根节点出发，只要 p 和 q 同时落在当前节点的同一侧子树，就向该侧子树递归。
// 若 root.val < min(p.val, q.val)，递归右子树；若 root.val > max(p.val, q.val)，递归左子树；一旦两者不再处于同一侧（即值落在 [min, max] 闭区间内），当前节点即为最近公共祖先。
//
// 【图示推演】
// 以 BST root=[6,2,8,0,4,7,9]，查找 p=2, q=8 为例：
//         6       min(2,8)=2 <= 6 <= max(2,8)=8
//        ╱ ╲      p=2 在左子树，q=8 在右子树
//       2   8     不满足同侧条件 => 直接返回根节点 6。
//
// 【复杂度分析】
// 时间复杂度：O(H)，最坏情况树退化为单链时为 O(n)。
// 空间复杂度：O(H)，递归调用栈的深度取决于树高，最坏 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val   int
 *     Left  *TreeNode
 *     Right *TreeNode
 * }
 */

func lowestCommonAncestor(root, p, q *TreeNode) *TreeNode {
	// p、q 均严格大于当前根值，递归搜索右子树
	if root.Val < p.Val && root.Val < q.Val {
		return lowestCommonAncestor(root.Right, p, q)
	}
	// p、q 均严格小于当前根值，递归搜索左子树
	if root.Val > p.Val && root.Val > q.Val {
		return lowestCommonAncestor(root.Left, p, q)
	}
	// 到达分岔节点（或根本身即为 p/q 之一），返回 root
	return root
}