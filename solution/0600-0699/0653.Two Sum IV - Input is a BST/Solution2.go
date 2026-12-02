// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法二：哈希表 + BFS
//
// 【算法思路】
// 将方法一的递归深度优先遍历替换为基于队列的广度优先遍历（层序遍历），避免树退化成单链时产生过深的递归调用栈。
// 将根节点入队后不断从队首弹出节点，检查其补数（或预先存入的期望补数）是否已出现在哈希集合 vis 中：若命中则返回 true，否则登记当前节点并将其非空左右子节点依次入队。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始队列 q = [5], vis = {}
// 弹出 5 -> 9-5=4 未命中 -> vis={5}, q=[3, 6]
// 弹出 3 -> 9-3=6 未命中 -> vis={5,3}, q=[6, 2, 4]
// 弹出 6 -> 9-6=3 命中 vis 中的 3 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为树节点数，每个节点出入队及哈希表操作各一次。
// - 空间复杂度：O(n)，队列与哈希集合均最多存储 O(n) 个节点元素。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findTarget(root *TreeNode, k int) bool {
	q := []*TreeNode{root}
	vis := map[int]bool{}
	for len(q) > 0 {
		// 按层序弹出队列当前层的全部节点
		for n := len(q); n > 0; n-- {
			node := q[0]
			q = q[1:]
			// 若补数 k - node.Val 已在集合中，直接返回 true
			if vis[k-node.Val] {
				return true
			}
			// 记录当前值并将非空左右孩子加入队列
			vis[node.Val] = true
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
	}
	return false
}