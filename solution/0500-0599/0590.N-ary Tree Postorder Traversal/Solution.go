// ============================================================================
// 590. N 叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// N 叉树的后序遍历顺序为：先按从左到右的顺序递归遍历所有子树，最后访问当前根节点。
// 递归遇到空指针直接返回；遍历完 children 后再把 root.val 加入结果列表。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: (5 -> 6 -> 3) -> 2 -> 4 -> 1
//     ╱ ╲          结果: [5, 6, 3, 2, 4, 1]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈空间），其中 n 为节点数。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

func postorder(root *Node) (ans []int) {
	var dfs func(*Node)
	dfs = func(root *Node) {
		// 空节点递归终止
		if root == nil {
			return
		}
		// 先依次递归每个子节点
		for _, child := range root.Children {
			dfs(child)
		}
		// 最后追加当前节点的值
		ans = append(ans, root.Val)
	}
	dfs(root)
	return
}
