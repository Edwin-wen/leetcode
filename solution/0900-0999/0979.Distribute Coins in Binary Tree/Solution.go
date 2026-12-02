// ============================================================================
// 979. 在二叉树中分配硬币 - 方法一：后序遍历（子树净流量统计）
//
// 【算法思路】
// 整棵树共有 n 个节点和 n 枚硬币。每条父子边上净流过的硬币数量，只取决于其下方子树的硬币盈亏。
// 定义 dfs(node) 返回以 node 为根的子树的硬币超载量（子树总硬币数 - 子树节点数）：正数表示需向父节点移出，负数表示需从父节点移入。
// 递归取得左右子树的超载量 left 和 right 后，连接左右孩子的两条边分别必须承载 |left| 和 |right| 次单步移动，将其累加到答案；再向上返回 left + right + node.val - 1。
//
// 【图示推演】
// 以 root = [0, 3, 0] 为例：
//   左孩子(val=3)：left=0, right=0 -> 返回 0+0+3-1 = +2（多出 2 枚）
//   右孩子(val=0)：left=0, right=0 -> 返回 0+0+0-1 = -1（缺少 1 枚）
//   根节点(val=0)：ans += |+2| + |-1| = 3，返回 2 + (-1) + 0 - 1 = 0
//   总最少移动次数为 3。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)，其中 n 为节点数，h 为树高（递归栈开销）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func distributeCoins(root *TreeNode) (ans int) {
	var dfs func(*TreeNode) int
	dfs = func(root *TreeNode) int {
		// 空子树硬币超载量为 0
		if root == nil {
			return 0
		}
		left, right := dfs(root.Left), dfs(root.Right)
		// 左右子树的净盈亏必须经过连向父节点的边，累加其绝对值即为移动步数
		ans += abs(left) + abs(right)
		// 汇总当前子树的净硬币盈余（当前值减 1 为自身保留 1 枚）
		return left + right + root.Val - 1
	}
	dfs(root)
	return
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}