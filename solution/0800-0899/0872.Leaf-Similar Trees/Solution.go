// ============================================================================
// 872. 叶子相似的树 - 方法一：深度优先搜索（DFS）
//
// 【题目描述】
// 请考虑一棵二叉树上所有的叶子，这些叶子的值按从左到右的顺序排列形成一个 叶值序列 。
//
// [图示见题面]
//
// 举个例子，如上图所示，给定一棵叶值序列为 (6, 7, 4, 9, 8) 的树。
//
// 如果有两棵二叉树的叶值序列是相同，那么我们就认为它们是 叶相似 的。
//
// 如果给定的两个根结点分别为 root1 和 root2 的树是叶相似的，则返回 true；否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [1,2,3], root2 = [1,3,2]
// 输出：false
//
// 提示：
//
// - 给定的两棵树结点数在 [1, 200] 范围内
//
// - 给定的两棵树上的值在 [0, 200] 范围内
//
// 【算法思路】
// 一棵树的叶值序列是按从左到右顺序排列的所有叶子节点值。对二叉树进行先左后右的深度优先搜索（DFS），即可天然按从左到右的顺序访问全部叶子。
// 分别对 root1 和 root2 执行 DFS，当某节点左右子节点均为空（即 root.left == root.right）时将其值加入列表，最后比较两个叶值序列是否完全相等。
//
// 【图示推演】
// 示例：root1 = [1, 2, 3], root2 = [1, 3, 2]
//     1              1
//    ╱ ╲            ╱ ╲
//   2   3          3   2
// DFS(root1) -> 叶值序列 l1 = [2, 3]
// DFS(root2) -> 叶值序列 l2 = [3, 2]
// l1 != l2 -> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n1 + n2)，其中 n1、n2 分别为两棵树的节点数，每个节点访问一次。
// - 空间复杂度：O(n1 + n2)，用于存储叶值序列及 DFS 递归栈。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func leafSimilar(root1 *TreeNode, root2 *TreeNode) bool {
	l1, l2 := []int{}, []int{}
	var dfs func(*TreeNode, *[]int)
	dfs = func(root *TreeNode, nums *[]int) {
		// 左右子节点均为 nil 时，当前节点为叶子，记录其值
		if root.Left == root.Right {
			*nums = append(*nums, root.Val)
			return
		}
		// 先遍历左子树再遍历右子树，按从左到右收集叶子
		if root.Left != nil {
			dfs(root.Left, nums)
		}
		if root.Right != nil {
			dfs(root.Right, nums)
		}
	}
	dfs(root1, &l1)
	dfs(root2, &l2)
	// 比较两棵树的叶值序列是否完全一致
	return reflect.DeepEqual(l1, l2)
}
