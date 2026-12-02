// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法一：哈希表 + 后序 DFS
//
// 【算法思路】
// 每个节点的子树元素和等于左子树和 + 右子树和 + 当前节点值，天然适合自底向上的后序遍历。
// 在递归回溯算出每棵子树和 s 后，立即在哈希表 cnt 中累加坡频次并实时维护最大频次 mx；整棵树遍历完毕后，收集 cnt 中出现次数等于 mx 的全部元素和。
//
// 【图示推演】
// 以 root = [5, 2, -3] 为例：
// 叶节点 2 -> 子树和 2 (cnt[2]=1)
// 叶节点 -3 -> 子树和 -3 (cnt[-3]=1)
// 根节点 5 -> 子树和 5 + 2 + (-3) = 4 (cnt[4]=1) -> 最大频次 mx=1，返回 [2, -3, 4]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findFrequentTreeSum(root *TreeNode) (ans []int) {
	cnt := map[int]int{}
	var mx int
	var dfs func(*TreeNode) int
	dfs = func(root *TreeNode) int {
		if root == nil {
			return 0
		}
		// 后序递归求当前子树元素和 s
		s := root.Val + dfs(root.Left) + dfs(root.Right)
		// 统计频次并更新最大出现次数 mx
		cnt[s]++
		mx = max(mx, cnt[s])
		return s
	}
	dfs(root)
	// 筛选出所有出现次数达到 mx 的元素和
	for k, v := range cnt {
		if v == mx {
			ans = append(ans, k)
		}
	}
	return
}
