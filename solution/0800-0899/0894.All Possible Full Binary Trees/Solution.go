// ============================================================================
// 894. 所有可能的真二叉树 - 方法一：记忆化搜索
//
// 【算法思路】
// 真二叉树中每个结点要么有 0 个子结点，要么有 2 个子结点（总结点数必为奇数，偶数时构造结果为空列表）。
// 定义 dfs(n) 返回含 n 个结点的所有真二叉树根结点列表：当 n == 1 时直接返回仅含单根结点的列表。
// 当 n > 1 时，根结点占 1 个结点，枚举左子树结点数 i（0 到 n - 2），右子树结点数为 j = n - 1 - i，分别递归构造左右子树列表并进行笛卡尔积组合，同时用数组记忆化缓存中间结果。
//
// 【图示推演】
// 以 n = 5 为例（仅奇数子问题非空）：
// dfs(1) -> [单结点]
// dfs(3) -> 左=1, 右=1 -> 1 种：
//     0
//    ╱ ╲
//   0   0
// dfs(5) -> 两种合法拆分：(左=1, 右=3) 与 (左=3, 右=1)，各 1 * 1 = 1 种，共 2 种真二叉树。
//
// 【复杂度分析】
// 时间复杂度 O(2^n / sqrt(n))，空间复杂度 O(2^n / sqrt(n))，等价于对应卡特兰数级别的方案总数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func allPossibleFBT(n int) []*TreeNode {
	f := make([][]*TreeNode, n+1)
	var dfs func(int) []*TreeNode
	dfs = func(n int) []*TreeNode {
		// 若已缓存 n 个结点的构造结果则直接返回
		if len(f[n]) > 0 {
			return f[n]
		}
		// 单结点真二叉树为递归终止条件
		if n == 1 {
			return []*TreeNode{&TreeNode{Val: 0}}
		}
		ans := []*TreeNode{}
		// 枚举分配给左子树的结点数 i
		for i := 0; i < n-1; i++ {
			j := n - 1 - i
			// 遍历左右子树的所有组合并构造新根结点
			for _, left := range dfs(i) {
				for _, right := range dfs(j) {
					ans = append(ans, &TreeNode{0, left, right})
				}
			}
		}
		// 保存当前规模的构造结果供后续复用
		f[n] = ans
		return ans
	}
	return dfs(n)
}