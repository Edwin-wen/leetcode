// ============================================================================
// 662. 二叉树最大宽度 - 方法二：DFS 深度优先遍历
//
// 【算法思路】
// 利用数组 t 记录每一层 depth 首次访问到的节点编号（t[depth]）。在先序（先左后右）DFS 过程中，每一层最先被访问到的非空节点必然是该层最左侧的节点，因此 t[depth] 就是该层的最小编号。
// 当之后再次访问到同一层 depth 的节点（当前编号为 i）时，它与该层最左端节点的距离宽度即为 i - t[depth] + 1，用来更新全局最大宽度 ans。向下递归时左孩子编号为 i << 1，右孩子编号为 i << 1 | 1。
//
// 【图示推演】
// 示例：root = [1, 3, 2, 5, null, null, 9, 6, null, 7]
// 先序首次到各层：t[0]=1 (根1), t[1]=2 (左3), t[2]=4 (左5), t[3]=8 (左6)
// 回溯向右分支：第1层节点2(id=3) -> 宽 3-2+1=2；第2层节点9(id=7) -> 宽 7-4+1=4；第3层节点7(id=14) -> 宽 14-8+1=7
// 最终返回最大宽度 7
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅遍历一次。
// - 空间复杂度：O(h)，其中 h 为树高（最坏 O(n)），用于存储每层最左节点编号及递归栈。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func widthOfBinaryTree(root *TreeNode) int {
	ans := 1
	t := []int{}
	var dfs func(root *TreeNode, depth, i int)
	dfs = func(root *TreeNode, depth, i int) {
		if root == nil {
			return
		}
		// 首次到达深度 depth 的节点必为该层最左节点，记录其编号 t[depth]
		if len(t) == depth {
			t = append(t, i)
		} else {
			// 用当前节点编号与该层最左编号的差加 1 更新最大宽度
			ans = max(ans, i-t[depth]+1)
		}
		// 递归遍历左右子树，分别传入编号 i<<1 与 i<<1|1
		dfs(root.Left, depth+1, i<<1)
		dfs(root.Right, depth+1, i<<1|1)
	}
	dfs(root, 0, 1)
	return ans
}