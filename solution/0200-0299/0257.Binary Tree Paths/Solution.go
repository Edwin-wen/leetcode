// ============================================================================
// 257. 二叉树的所有路径 - 方法一：深度优先搜索 + 回溯
//
// 【算法思路】
// 从根节点出发沿树向下做深度优先搜索（DFS），使用路径列表 t 动态记录从根到当前节点的节点值序列。
// 每次进入非空节点先将其值加入 t；若当前节点为叶子节点（左右孩子均为空），则将 t 中的元素用 「->」 拼接成完整路径存入答案；否则继续递归左右子树。
// 在离开当前节点返回上层前，将当前节点从 t 末尾弹出（回溯），恢复状态以供其他分支复用。
//
// 【图示推演】
// 以 root = [1, 2, 3, null, 5] 为例：
//        1
//       ╱ ╲
//      2   3
//       ╲
//        5
// DFS 路径轨迹：
//   入 1 -> t=[1] -> 入 2 -> t=[1,2] -> 入 5(叶子) -> 收录 「1->2->5」 -> 弹 5, 弹 2
//   入 3(叶子) -> t=[1,3] -> 收录 「1->3」 -> 弹 3, 弹 1
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个节点访问一次，但在叶子节点拼接路径字符串最多耗时 O(n)，共有 O(n) 个叶子。
// 空间复杂度：O(n)，递归栈与路径数组 t 的最大深度不超过节点总数 n。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func binaryTreePaths(root *TreeNode) (ans []string) {
	t := []string{}
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		if root == nil {
			return
		}
		// 下行时把当前节点值转为字符串追加至路径切片
		t = append(t, strconv.Itoa(root.Val))
		// 命中叶子节点，用 「->」 拼接并存入结果集
		if root.Left == nil && root.Right == nil {
			ans = append(ans, strings.Join(t, "->"))
		} else {
			dfs(root.Left)
			dfs(root.Right)
		}
		// 回溯弹出当前节点，避免影响兄弟分支
		t = t[:len(t)-1]
	}
	dfs(root)
	return
}