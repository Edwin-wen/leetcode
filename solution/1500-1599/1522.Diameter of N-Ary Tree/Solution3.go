// ============================================================================
// 1522. N 叉树的直径 - 方法三：显式栈（后序求直径）
// 【算法思路】
// 为避免树深度较大时递归爆栈，用显式栈模拟后序遍历，栈中记录 (节点, 状态)。
// 状态 0 时压入 (node, 1) 及所有非空子节点 (child, 0)；状态 1 时所有子节点高度已存入 height 表，取最大两个高度 m1、m2 更新直径并记录 height[node] = m1 + 1。
// 【图示推演】
// 以树 1 -> [3(->5,6), 2] 为例：
//   节点 5, 6 状态 1 结算: height[5]=1, height[6]=1
//   节点 3 状态 1 结算: m1=1, m2=1 -> ans=2, height[3]=2
//   节点 2 状态 1 结算: height[2]=1
//   节点 1 状态 1 结算: m1=2, m2=1 -> ans=3, height[1]=3 -> 返回 3。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，显式栈与高度哈希表占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a Node.
 * type Node struct {
 *     Val int
 *     Children []*Node
 * }
 */

func diameter(root *Node) int {
	if root == nil {
		return 0
	}
	type frame struct {
		node  *Node
		state int
	}
	ans := 0
	height := map[*Node]int{}
	stk := []frame{{root, 0}}
	for len(stk) > 0 {
		f := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		if f.state == 0 {
			// 压入状态 1 标记，待子节点全部处理后再结算
			stk = append(stk, frame{f.node, 1})
			children := f.node.Children
			for i := len(children) - 1; i >= 0; i-- {
				if children[i] != nil {
					stk = append(stk, frame{children[i], 0})
				}
			}
		} else {
			m1, m2 := 0, 0
			for _, child := range f.node.Children {
				t := height[child]
				if t > m1 {
					m2, m1 = m1, t
				} else if t > m2 {
					m2 = t
				}
			}
			// 用最大两棵子树高度之和更新全局直径
			ans = max(ans, m1+m2)
			// 记录当前节点的子树高度
			height[f.node] = m1 + 1
		}
	}
	return ans
}
