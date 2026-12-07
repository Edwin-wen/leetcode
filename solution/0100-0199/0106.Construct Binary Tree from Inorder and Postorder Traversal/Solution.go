// ============================================================================
// 106. 从中序与后序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【题目描述】
// 给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder 是同一棵树的后序遍历，请你构造并返回这颗 二叉树 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
// 输出：[3,9,20,null,null,15,7]
//
// 示例 2:
//
// 输入：inorder = [-1], postorder = [-1]
// 输出：[-1]
//
// 提示:
//
// - 1 <= inorder.length <= 3000
//
// - postorder.length == inorder.length
//
// - -3000 <= inorder[i], postorder[i] <= 3000
//
// - inorder 和 postorder 都由 不同 的值组成
//
// - postorder 中每一个值都在 inorder 中
//
// - inorder 保证是树的中序遍历
//
// - postorder 保证是树的后序遍历
//
// 【算法思路】
// 中序遍历的顺序为「左子树 -> 根 -> 右子树」，后序遍历为「左子树 -> 右子树 -> 根」。
// 1. 因节点值互不相同，先用哈希表 d 记录中序遍历每个值对应的下标；
// 2. 递归函数 dfs(i, j, n) 表示以 inorder[i..i+n-1] 和 postorder[j..j+n-1] 构造长度为 n 的子树：
//    - 后序区间末元素 v = postorder[j + n - 1] 为当前子树根节点，查表得其在中序中的位置 k = d[v]；
//    - 左子树节点数为 left_len = k - i，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i, j, k - i) 与右子树 dfs(k + 1, j + k - i, n - k + i - 1)。
//
// 【图示推演】
// 以 inorder = [9, 3, 15, 20, 7], postorder = [9, 15, 7, 20, 3] 为例：
// 根 v = postorder[4] = 3，在中序下标 k = 1：
//   inorder:   [9] | [3] | [15, 20, 7]   (左长 k-i = 1，右长 5-1-1 = 3)
//   postorder: [9] | [15, 7, 20] | [3]
//               ╱            ╲
//          左子树 [9]     右子树 [15,7,20] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希映射与递归构建每个节点均为 O(1)；空间复杂度：O(n)，哈希表与递归栈开销。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func buildTree(inorder []int, postorder []int) *TreeNode {
	d := map[int]int{}
	// 缓存中序元素与下标的映射关系
	for i, v := range inorder {
		d[v] = i
	}
	var dfs func(i, j, n int) *TreeNode
	dfs = func(i, j, n int) *TreeNode {
		if n <= 0 {
			return nil
		}
		// 取后序区间的最末元素作为当前根节点
		v := postorder[j+n-1]
		k := d[v]
		// 依据左子树节点数 k - i 切分中序与后序区间
		l := dfs(i, j, k-i)
		// 递归构建右子树，注意剔除末尾根节点
		r := dfs(k+1, j+k-i, n-k+i-1)
		return &TreeNode{v, l, r}
	}
	return dfs(0, 0, len(inorder))
}