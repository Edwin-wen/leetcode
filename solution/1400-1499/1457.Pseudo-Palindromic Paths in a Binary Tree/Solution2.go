// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法二：显式栈迭代 + 位运算状态压缩
// 【算法思路】
// 为避免树退化为长度为 10^5 的链导致递归栈溢出，使用显式栈模拟先序遍历。
// 栈中存储 (节点, 到达该节点前的奇偶掩码 mask)；弹出后异或更新 mask ^= 1 << node.val，若为叶子节点则用 mask & (mask - 1) == 0 判定并计数，否则将右、左子节点连同新掩码压栈。
// 【图示推演】
// root = [2, 3, 1, 3, 1, null, 1]
// 入栈 (2, 0) -> 弹出更新 mask=0b100 -> 压入 (1, 0b100), (3, 0b100)
// 到达叶子 3(路径 2-3-3): mask=0b100 -> 伪回文(+1)
// 到达叶子 1(路径 2-1-1): mask=0b100 -> 伪回文(+1) -> 返回 2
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
func pseudoPalindromicPaths(root *TreeNode) (ans int) {
	stk := []struct {
		node *TreeNode
		mask int
	}{{root, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		node, mask := cur.node, cur.mask
		if node == nil {
			continue
		}
		// 异或更新路径奇偶掩码 mask
		mask ^= 1 << node.Val
		if node.Left == nil && node.Right == nil {
			// 叶子节点检查 mask&(mask-1)==0 以判定伪回文路径
			if mask&(mask-1) == 0 {
				ans++
			}
		} else {
			// 非叶子节点将右、左子节点连同新掩码压入显式栈
			stk = append(stk, struct {
				node *TreeNode
				mask int
			}{node.Right, mask}, struct {
				node *TreeNode
				mask int
			}{node.Left, mask})
		}
	}
	return
}
