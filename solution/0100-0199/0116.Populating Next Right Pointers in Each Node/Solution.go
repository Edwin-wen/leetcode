// ============================================================================
// 116. 填充每个节点的下一个右侧节点指针 - 方法一：层序遍历（BFS）
//
// 【算法思路】
// 利用队列执行广度优先搜索，在逐层访问节点的同时串联同一层的 next 指针：
// 1. 若树为空直接返回；否则将根节点入队；
// 2. 每轮开始前记录当前层节点数 n，并维护前驱节点指针 p = null；
// 3. 依次出队本层节点 node，若 p 非空则令 p.next = node，随后更新 p = node；
// 4. 按先左后右将 node 的非空子节点入队，继续下一层连接。
//
// 【图示推演】
// 以完美二叉树 [1, 2, 3, 4, 5, 6, 7] 为例：
//   第 1 层：出队 1 (p=null) -> 1.next=null，入队 [2, 3]
//   第 2 层：出队 2 (p=null->2)；出队 3 (2.next=3, p=3)，入队 [4, 5, 6, 7]
//   第 3 层：依次出队并串联 4 -> 5 -> 6 -> 7 -> null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅入队、出队一次；空间复杂度：O(n)，队列最多同时保存底层 n/2 个节点。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Left *Node
 *     Right *Node
 *     Next *Node
 * }
 */

func connect(root *Node) *Node {
	if root == nil {
		return root
	}
	q := []*Node{root}
	for len(q) > 0 {
		// p 维护当前层前一个访问到的节点
		var p *Node
		// 固定处理当前层的 len(q) 个节点
		for n := len(q); n > 0; n-- {
			node := q[0]
			q = q[1:]
			if p != nil {
				// 串联同层相邻节点的 Next 指针
				p.Next = node
			}
			p = node
			// 按从左到右顺序压入下一层子节点
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
	}
	return root
}