// ============================================================================
// 606. 根据二叉树创建字符串 - 方法二：显式栈前序遍历
//
// 【算法思路】
// 为避免深树递归栈溢出与反复拼接子串，使用显式栈配合状态机 (node, state) 模拟前序输出到单一字符串缓冲区：
// state=0 首次访问节点并写入值，若非叶子则写左括号并压入 (node, 1) 与左子节点；state=1 表示左子树结束，补右括号，若有右子树则再写左括号并压入 (node, 2) 与右子节点；state=2 补右子树闭括号。
//
// 【图示推演】
// 以 2 -> (null, 4) 为例:
//   弹出 (2, 0): 写入 「2(」, 压入 (2, 1), (null, 0)
//   弹出 (null, 0): 跳过
//   弹出 (2, 1): 写入 「)」 -> 形成 「2()」; 右子非空写入 「(」, 压入 (2, 2), (4, 0)
//   弹出 (4, 0): 叶子写入 「4」
//   弹出 (2, 2): 写入 「)」 -> 最终 「2()(4)」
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
func tree2str(root *TreeNode) string {
	var b strings.Builder
	type frame struct {
		node  *TreeNode
		state int
	}
	// 初始化状态栈，根节点从状态 0 开始遍历
	stk := []frame{{root, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		node, state := cur.node, cur.state
		// state=0：首次访问写入节点值并准备进入左子树
		if state == 0 {
			if node == nil {
				continue
			}
			b.WriteString(strconv.Itoa(node.Val))
			// 左右子节点均为空时直接跳过括号输出
			if node.Left == nil && node.Right == nil {
				continue
			}
			b.WriteByte('(')
			stk = append(stk, frame{node, 1}, frame{node.Left, 0})
			continue
		}
		// state=1：左子树结束补右括号，并按需展开右子树
		if state == 1 {
			b.WriteByte(')')
			if node.Right != nil {
				b.WriteByte('(')
				stk = append(stk, frame{node, 2}, frame{node.Right, 0})
			}
			continue
		}
		// state=2：补上右子树的闭合右括号
		b.WriteByte(')')
	}
	return b.String()
}
