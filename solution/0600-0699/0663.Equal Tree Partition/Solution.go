// ============================================================================
// 663. 均匀树划分 - 方法一：后序遍历求子树和
//
// 【算法思路】
// 如果删去树中的一条边可以将原树分成节点值之和相等的两部分，设整棵树的节点值总和为 s，那么这两部分的节点和必须各为 s / 2（因此若 s 为奇数，必然无解）。
// 通过一次后序遍历求出以每个节点为根的子树之和，并依次记录在列表 seen 中；由于整棵树的根节点最后才完成递归返回，seen 的最后一个元素恰好就是整棵树的总和 s。
// 关键细节：当 s == 0 时，整棵树总和也等于 s / 2 = 0，但不能在整棵树根上方「砍掉」一条不存在的边，因此必须先弹出 seen 末尾代表整棵树的总和 s，再判断剩余真子树的和中是否存在 s / 2。
//
// 【图示推演】
// 示例：root = [5, 10, 10, null, null, 2, 3]
// 后序收集子树和：10(左) -> 2 -> 3 -> 15(右子树 10+2+3) -> 30(整树 5+10+15)
// seen = [10, 2, 3, 15, 30], 总和 s = 30 (偶数, s/2 = 15)
// 弹出末尾 30 得 seen = [10, 2, 3, 15]，其中包含 15 -> 切断右子树边即可，返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉树节点数，后序遍历与线性查找均耗时 O(n)。
// - 空间复杂度：O(n)，列表 seen 存储 n 个子树和，递归栈深度最坏为 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func checkEqualTree(root *TreeNode) bool {
	var seen []int
	var sum func(root *TreeNode) int
	sum = func(root *TreeNode) int {
		if root == nil {
			return 0
		}
		// 后序统计以每个节点为根的子树和并依次写入 seen
		l, r := sum(root.Left), sum(root.Right)
		s := l + r + root.Val
		seen = append(seen, s)
		return s
	}

	s := sum(root)
	// 整树节点和为奇数时无法均匀划分
	if s%2 != 0 {
		return false
	}
	// 移除最后一个元素（整树总和），再查找是否存在和为 s/2 的真子树
	seen = seen[:len(seen)-1]
	for _, v := range seen {
		if v == s/2 {
			return true
		}
	}
	return false
}