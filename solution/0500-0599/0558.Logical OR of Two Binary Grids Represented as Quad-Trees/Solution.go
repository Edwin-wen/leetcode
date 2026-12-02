// ============================================================================
// 558. 四叉树交集 - 方法一：分治递归 + 叶子短路与合并
//
// 【算法思路】
// 两棵表示相同尺寸网格的四叉树做按位逻辑或（OR）时，可直接基于四叉树结构分治合并而无需展开成网格：
// 1) 若两节点均为叶子，直接返回值为 t1.val || t2.val 的叶子节点；2) 若仅一方为叶子（如 t1），当 t1.val 为 true 时该区域全 1（OR 短路），直接返回 t1，否则全 0 与 t2 相或等于 t2，直接返回 t2；
// 3) 若均为内部节点，递归合并四个象限；若合并后的四个子节点全部为叶子且值完全相同，说明该区域已变为纯色，必须合并回单个叶子节点（复用 topLeft 即可）以符合四叉树规范。
//
// 【图示推演】
// 示例：t1 为内部节点 [0,1 / 1,1]，t2 为内部节点 [1,0 / 1,1]
// 四个象限各自递归 OR：
//   topLeft: 0||1=1 (叶), topRight: 1||0=1 (叶), bottomLeft: 1||1=1 (叶), bottomRight: 1||1=1 (叶)
// 四个子节点均为 val=true 的叶子 -> 触发合并，整棵树收拢为单个叶子 Node(val=true, isLeaf=true)
//
// 【复杂度分析】
// - 时间复杂度：O(N1 + N2)，其中 N1、N2 分别为两棵四叉树的节点数，遇到叶子即可短路返回。
// - 空间复杂度：O(max(H1, H2))，递归调用栈深度不超过较高四叉树的高度（网格边长为 n 时高度不超过 log n）。
// ============================================================================

/**
 * Definition for a QuadTree node.
 * type Node struct {
 *     Val bool
 *     IsLeaf bool
 *     TopLeft *Node
 *     TopRight *Node
 *     BottomLeft *Node
 *     BottomRight *Node
 * }
 */

func intersect(quadTree1 *Node, quadTree2 *Node) *Node {
	var dfs func(*Node, *Node) *Node
	dfs = func(t1, t2 *Node) *Node {
		// 两节点均为叶子，直接按位或并返回叶子节点
		if t1.IsLeaf && t2.IsLeaf {
			return &Node{Val: t1.Val || t2.Val, IsLeaf: true}
		}
		// 单方为叶子时的短路逻辑：真值叶子吞并整块区域，假值叶子直接返回对方
		if t1.IsLeaf {
			if t1.Val {
				return t1
			}
			return t2
		}
		if t2.IsLeaf {
			if t2.Val {
				return t2
			}
			return t1
		}
		res := &Node{}
		res.TopLeft = dfs(t1.TopLeft, t2.TopLeft)
		res.TopRight = dfs(t1.TopRight, t2.TopRight)
		res.BottomLeft = dfs(t1.BottomLeft, t2.BottomLeft)
		res.BottomRight = dfs(t1.BottomRight, t2.BottomRight)
		// 检查四子象限是否均为相同值的叶子节点，若是则合并为单叶子
		isLeaf := res.TopLeft.IsLeaf && res.TopRight.IsLeaf && res.BottomLeft.IsLeaf && res.BottomRight.IsLeaf
		sameVal := res.TopLeft.Val == res.TopRight.Val && res.TopRight.Val == res.BottomLeft.Val && res.BottomLeft.Val == res.BottomRight.Val
		if isLeaf && sameVal {
			res = res.TopLeft
		}
		return res
	}

	return dfs(quadTree1, quadTree2)
}