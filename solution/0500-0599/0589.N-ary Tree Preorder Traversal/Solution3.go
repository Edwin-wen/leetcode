// ============================================================================
// 589. N 叉树的前序遍历 - 方法三：显式栈
//
// 【算法思路】
// 题目中 N 叉树最大深度可达 1000，深链递归容易触发栈溢出风险，因此采用显式栈进行迭代先序遍历。
// 空树直接返回空列表；非空时将根入栈，循环弹出节点记入答案并将子节点从右往左压栈，直至栈空。
//
// 【图示推演】
//   初始 stk = [1] (root)
//   弹出 1 -> ans=[1], 子节点 [3,2,4] 逆序入栈得 [4,2,3]
//   弹出 3 -> ans=[1,3], 子节点 [5,6] 逆序入栈得 [4,2,6,5] -> 最终 [1,3,5,6,2,4]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点总数。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

func preorder(root *Node) (ans []int) {
	// 处理空树边界
	if root == nil {
		return
	}
	stk := []*Node{root}
	for len(stk) > 0 {
		// 弹栈并记录节点值
		node := stk[len(stk)-1]
		ans = append(ans, node.Val)
		stk = stk[:len(stk)-1]
		children := node.Children
		// 逆序入栈子节点使最左子节点最先弹出
		for i := len(children) - 1; i >= 0; i-- {
			stk = append(stk, children[i])
		}
	}
	return
}
