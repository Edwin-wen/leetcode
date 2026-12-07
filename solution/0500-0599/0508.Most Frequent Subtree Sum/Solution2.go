// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法二：哈希表 + 显式栈后序遍历
//
// 【题目描述】
// 给你一个二叉树的根结点 root ，请返回出现次数最多的子树元素和。如果有多个元素出现的次数相同，返回所有出现次数最多的子树元素和（不限顺序）。
//
// 一个结点的 「子树元素和」 定义为以该结点为根的二叉树上所有结点的元素之和（包括结点本身）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,2,-3]
// 输出: [2,-3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,2,-5]
// 输出: [2]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 为避免极端退化链树（节点数达 10^4）导致递归调用栈溢出，使用显式栈模拟后序遍历：每个栈帧记录 (node, state)，state=0 表示首次展开，先压回 (node, 1) 再压入右、左子节点。
// 当以 state=1 弹出时，左右子树和已计算并保存在映射 sub 中，由此算得当前子树和 s 并更新频次表 cnt 与 sub[node]，最后筛选出现次数等于最大频次 mx 的全部子树和。
//
// 【图示推演】
// 显式栈后序流转：
// 弹出 (node, 0) -> 入栈 (node, 1), (right, 0), (left, 0)
// 待左右子树均以 state=1 算完并写入 sub 后，弹出 (node, 1)：
// s = node.val + sub[left] + sub[right] -> 更新 cnt[s] 与 sub[node]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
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
	sub := map[*TreeNode]int{}
	mx := 0
	type frame struct {
		node  *TreeNode
		state int
	}
	stk := []frame{{root, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		node, state := cur.node, cur.state
		if node == nil {
			continue
		}
		// 首次访问压回 state=1，随后按右、左顺序入栈子节点
		if state == 0 {
			stk = append(stk, frame{node, 1})
			if node.Right != nil {
				stk = append(stk, frame{node.Right, 0})
			}
			if node.Left != nil {
				stk = append(stk, frame{node.Left, 0})
			}
			continue
		}
		// 从 sub 映射中读取已算好的左右子树和
		l, r := 0, 0
		if node.Left != nil {
			l = sub[node.Left]
		}
		if node.Right != nil {
			r = sub[node.Right]
		}
		s := node.Val + l + r
		// 统计子树和频次、刷新 mx 并记录当前节点子树和
		cnt[s]++
		mx = max(mx, cnt[s])
		sub[node] = s
	}
	for k, v := range cnt {
		if v == mx {
			ans = append(ans, k)
		}
	}
	return
}
