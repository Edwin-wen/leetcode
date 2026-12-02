// ============================================================================
// 314. 二叉树的垂直遍历 - 方法一：DFS 记录深度与列偏移 + 排序
//
// 【算法思路】
// 设根节点处于水平列偏移 offset = 0、深度 depth = 0。递归时，左孩子转移为 (depth + 1, offset - 1)，右孩子转移为 (depth + 1, offset + 1)。
// 用有序映射（或字典后对列键排序）按 offset 分桶收集所有节点的 (depth, val) 二元组。
// 由于先序 DFS 总是先访问左子树再访问右子树，同列同深度的节点已天然满足从左到右的相对顺序；只需对每个列桶内部按 depth 升序（稳定）排序，再提取节点值即可。
//
// 【图示推演】
// 示例：root = [3, 9, 20, null, null, 15, 7]
//      3 (d=0, off=0)
//     ╱ ╲
//    9   20 (d=1, off=-1, +1)
//       ╱  ╲
//      15   7 (d=2, off=0, +2)
// 分桶并按深度排序：-1:[9], 0:[3,15], 1:[20], 2:[7]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，DFS 遍历 O(n)，按列键及列内按深度排序总计不超过 O(n log n)。
// - 空间复杂度：O(n)，哈希表与递归调用栈共占用线性空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func verticalOrder(root *TreeNode) [][]int {
	d := map[int][][]int{}
	var dfs func(*TreeNode, int, int)
	dfs = func(root *TreeNode, depth, offset int) {
		if root == nil {
			return
		}
		// 按列偏移收集 (深度, 节点值) 二元组
		d[offset] = append(d[offset], []int{depth, root.Val})
		dfs(root.Left, depth+1, offset-1)
		dfs(root.Right, depth+1, offset+1)
	}
	dfs(root, 0, 0)
	idx := []int{}
	for i := range d {
		idx = append(idx, i)
	}
	// 将所有出现过的列偏移从小到大排序，确保从左到右输出
	sort.Ints(idx)
	ans := [][]int{}
	for _, i := range idx {
		v := d[i]
		// 使用 SliceStable 按深度排序，保持同深度节点从左到右的相对顺序
		sort.SliceStable(v, func(i, j int) bool { return v[i][0] < v[j][0] })
		t := []int{}
		for _, x := range v {
			t = append(t, x[1])
		}
		ans = append(ans, t)
	}
	return ans
}