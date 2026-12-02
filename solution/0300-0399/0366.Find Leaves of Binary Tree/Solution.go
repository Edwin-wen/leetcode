// ============================================================================
// 366. 寻找二叉树的叶子节点 - 方法一：后序遍历求节点高度
//
// 【算法思路】
// 观察剥离过程：第 1 轮被移除的是叶子节点（到叶子的距离为 0）；
// 移除它们后，新的叶子节点正是那些左右子树高度最大值减 1 为 1 的节点；依此类推。
// 因此，一个节点在第几轮被剥离（从 0 开始计数），严格等于它作为根的子树高度 h = max(leftHeight, rightHeight)，其中空节点返回高度 0。
// 使用后序遍历递归计算每个节点的左右子树高度 l 和 r，得到 h = max(l, r)，
// 将当前节点值加入答案数组 ans[h] 中（必要时先扩充一层），并向父节点返回 h + 1。
//
// 【图示推演】
// 示例二叉树 root = [1, 2, 3, 4, 5]：
//         1 (h=max(2,1)=2) -> ans[2] = [1]
//        ╱ ╲
//     2(h=1) 3(h=0)       -> ans[1] = [2], ans[0] 含 3
//      ╱ ╲
//   4(h=0) 5(h=0)         -> ans[0] = [4, 5, 3]
//   最终输出：[[4, 5, 3], [2], [1]]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问一次；空间复杂度：O(n)，递归栈及结果列表所需空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findLeaves(root *TreeNode) (ans [][]int) {
	var dfs func(*TreeNode) int
	dfs = func(root *TreeNode) int {
		// 空节点返回 0，确保所有真实叶子节点的索引 h 为 0
		if root == nil {
			return 0
		}
		l, r := dfs(root.Left), dfs(root.Right)
		// 后序汇总左右子树高度，取较大值作为当前节点的轮次下标 h
		h := max(l, r)
		// 当前层尚未创建时动态扩展二维切片 ans
		if len(ans) == h {
			ans = append(ans, []int{})
		}
		// 追加当前节点值到 ans[h] 并向上返回 h + 1
		ans[h] = append(ans[h], root.Val)
		return h + 1
	}
	dfs(root)
	return
}