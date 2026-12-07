// ============================================================================
// 100. 相同的树 - 方法二：BFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 使用队列按层序同步遍历两棵二叉树。初始时校验根节点空与非空情况并将 p、q 入队。
// 每轮同步出队一对对应节点进行比较：首先检查节点值是否相等；其次检查左孩子和右孩子是否「同为空或同为非空」，若结构不对称直接返回 false；最后将成对存在的左右子节点同步入队，直至队列为空返回 true。
//
// 【图示推演】
// 示例：p = [1, 2, 3], q = [1, 2, 3]
// 1) 入队一对根 (1, 1) -> 值相等且均有左右孩子 -> 左右子成对入队
// 2) 出队 (2, 2) -> 值相等且均无孩子
// 3) 出队 (3, 3) -> 值相等且均无孩子
// 队列清空未发现差异，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))；空间复杂度：O(min(m, n))，队列至多保存一层节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isSameTree(p *TreeNode, q *TreeNode) bool {
	if p == q {
		return true
	}
	if p == nil || q == nil {
		return false
	}
	q1 := []*TreeNode{p}
	q2 := []*TreeNode{q}
	for len(q1) > 0 && len(q2) > 0 {
		p, q = q1[0], q2[0]
		// 同步比较当前出队节点的值
		if p.Val != q.Val {
			return false
		}
		q1, q2 = q1[1:], q2[1:]
		la, ra := p.Left, p.Right
		lb, rb := q.Left, q.Right
		// 校验左右子节点是否同时存在或同时为空
		if (la != nil && lb == nil) || (lb != nil && la == nil) {
			return false
		}
		if (ra != nil && rb == nil) || (rb != nil && ra == nil) {
			return false
		}
		// 成对将非空左孩子入队，保持两队列位置严格对应
		if la != nil {
			q1 = append(q1, la)
			q2 = append(q2, lb)
		}
		if ra != nil {
			q1 = append(q1, ra)
			q2 = append(q2, rb)
		}
	}
	return true
}