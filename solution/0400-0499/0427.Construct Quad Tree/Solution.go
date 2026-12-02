// ============================================================================
// 427. 建立四叉树 - 方法一：DFS 分治构建
//
// 【算法思路】
// 定义递归函数 dfs(a, b, c, d) 为左上角 (a, b)、右下角 (c, d) 所围成的正方形子矩阵构造四叉树。
// 扫描该子矩阵是否仅包含同一种值（全 0 或全 1）：若是，则构造叶子节点（isLeaf = true，val 为该颜色）直接返回。
// 否则说明区域内同时存在 0 和 1，创建非叶节点并将子矩阵沿行中点 (a+c)/2 与列中点 (b+d)/2 均分为四块，递归构造 topLeft、topRight、bottomLeft 和 bottomRight 四个子节点。
//
// 【图示推演】
// 对区域 [a..c, b..d] 令 mr = (a+c)/2, mc = (b+d)/2：
//   +---------------+---------------+
//   | topLeft       | topRight      |
//   | (a,b)..(mr,mc)| (a,mc+1)..(mr,d)|
//   +---------------+---------------+
//   | bottomLeft    | bottomRight   |
//   | (mr+1,b)..(c,mc)| (mr+1,mc+1)..(c,d)|
//   +---------------+---------------+
//
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)，四叉树最多有 log n 层，每层所有子块总面积之和为 n^2。
// 空间复杂度：O(log n)，递归栈最大深度为 log n（不计返回四叉树本身占用的 O(n^2) 节点空间）。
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

func construct(grid [][]int) *Node {
	var dfs func(a, b, c, d int) *Node
	dfs = func(a, b, c, d int) *Node {
		// 扫描当前区域统计是否包含 0 或 1
		zero, one := 0, 0
		for i := a; i <= c; i++ {
			for j := b; j <= d; j++ {
				if grid[i][j] == 0 {
					zero = 1
				} else {
					one = 1
				}
			}
		}
		// 若区域内颜色完全一致（zero + one == 1），直接返回叶子节点
		isLeaf := zero+one == 1
		val := isLeaf && one == 1
		node := &Node{Val: val, IsLeaf: isLeaf}
		if isLeaf {
			return node
		}
		// 沿行列中点将矩阵四等分，递归构建四个方向的子树
		node.TopLeft = dfs(a, b, (a+c)/2, (b+d)/2)
		node.TopRight = dfs(a, (b+d)/2+1, (a+c)/2, d)
		node.BottomLeft = dfs((a+c)/2+1, b, c, (b+d)/2)
		node.BottomRight = dfs((a+c)/2+1, (b+d)/2+1, c, d)
		return node
	}
	return dfs(0, 0, len(grid)-1, len(grid[0])-1)
}