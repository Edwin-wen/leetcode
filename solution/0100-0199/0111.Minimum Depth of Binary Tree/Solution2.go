// ============================================================================
// 111. 二叉树的最小深度 - 方法二：广度优先搜索（BFS 最短路）
//
// 【算法思路】
// 最小深度本质上是树中从根出发到最近叶子节点的最短路径长度，非常适合用 BFS 按层扩张求解：
// 1. 空树直接返回 0；否则将根节点入队，深度 ans 初始化为 0；
// 2. 每轮外层循环代表向下一层（ans 自增 1），锁定当前层队列大小并逐一取出节点；
// 3. 一旦遇到第一个左右子节点均为空的叶子节点，当前层数 ans 即为全局最小深度，立即返回；
// 4. 否则将其非空子节点入队，继续搜索下一层。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
// 第 1 层 (ans=1)：出队 3 -> 非叶子，入队 [9, 20]
// 第 2 层 (ans=2)：出队 9 -> left==null && right==null，遇到首个叶子！立即返回 ans = 2
// 相比 DFS，BFS 无需深入遍历节点 20 下的更深子树即可提前结束。
//
// 【复杂度分析】
// 时间复杂度：O(n)，最坏情况下遍历整棵树；空间复杂度：O(n)，队列最多存储一层节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func minDepth(root *TreeNode) (ans int) {
	if root == nil {
		return 0
	}
	q := []*TreeNode{root}
	for {
		// 进入新的一层，深度计数加 1
		ans++
		// 只弹出并检查当前层的节点
		for n := len(q); n > 0; n-- {
			node := q[0]
			q = q[1:]
			// 首次遇到左右孩子均为空的叶子节点即返回当前深度
			if node.Left == nil && node.Right == nil {
				return
			}
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
	}
}