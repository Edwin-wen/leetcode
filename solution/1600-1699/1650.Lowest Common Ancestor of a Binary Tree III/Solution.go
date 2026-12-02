// ============================================================================
// 1650. 二叉树的最近公共祖先 III - 方法一：哈希表
//
// 【算法思路】
// 每个节点均包含指向父节点的指针 parent，因此无需从根节点向下遍历。
// 先从节点 p 沿 parent 指针一路向上走到根节点，将路径上的所有祖先节点存入哈希集合 vis。
// 再从节点 q 沿 parent 指针向上遍历，首次在 vis 中遇到的节点即为 p 和 q 的最近公共祖先。
//
// 【图示推演】
// 示例：树中路径 5 -> 3，1 -> 3（p=5, q=1）
//   阶段 1：从 p=5 向上遍历，vis = {5, 3}
//   阶段 2：从 q=1 向上遍历：
//     node=1 不在 vis -> 上移至 3
//     node=3 在 vis 中 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为树的高度，最坏情况为 O(n)。
// 空间复杂度：O(h)，哈希集合存储 p 到根的路径，最坏情况为 O(n)。
// ============================================================================

/**
 * Definition for Node.
 * type Node struct {
 *     Val int
 *     Left *Node
 *     Right *Node
 *     Parent *Node
 * }
 */

 func lowestCommonAncestor(p *Node, q *Node) *Node {
	// 用哈希表记录 p 到根节点路径上的所有节点
	vis := map[*Node]bool{}
	for node := p; node != nil; node = node.Parent {
		// 沿 Parent 指针向上标记 p 的祖先
		vis[node] = true
	}
	for node := q; ; node = node.Parent {
		// 从 q 向上遍历，首次命中 vis 的节点即为 LCA
		if vis[node] {
			return node
		}
	}
}