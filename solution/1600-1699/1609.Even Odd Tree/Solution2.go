// ============================================================================
// 1609. 奇偶树 - 方法二：DFS
// 【算法思路】
// 先序遍历（根 -> 左 -> 右）访问同一深度的节点时，天然保持从左到右的顺序。
// 用哈希表 d 记录每一层 i 最近一次访问到的节点值 prev：递归到达节点时，按层号奇偶性校验当前节点值的奇偶性与严格单调性，校验通过后更新 d[i] = root.val 并继续递归左右子树。
// 【图示推演】
// 以 root = [1, 10, 4, 3, null, 7, 9] 为例（先序遍历）：
// dfs(1, 0): 偶层，1 > 0 且为奇 -> d[0] = 1
// dfs(10, 1): 奇层，10 < INF 且为偶 -> d[1] = 10
// dfs(3, 2): 偶层，3 > 0 且为奇 -> d[2] = 3；后续访问 4 更新 d[1]=4，访问 7, 9 依次校验并更新 d[2]
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被递归访问一次。
// 空间复杂度：O(n)，哈希表与递归调用栈空间均不超过 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isEvenOddTree(root *TreeNode) bool {
	d := map[int]int{}
	var dfs func(*TreeNode, int) bool
	dfs = func(root *TreeNode, i int) bool {
		if root == nil {
			return true
		}
		even := i%2 == 0
		// 获取第 i 层前驱值，未访问过该层时初始化哨兵值
		prev, ok := d[i]
		if !ok {
			if even {
				prev = 0
			} else {
				prev = 10000000
			}
		}
		// 偶数层须为奇数且严格递增
		if even && (root.Val%2 == 0 || prev >= root.Val) {
			return false
		}
		// 奇数层须为偶数且严格递减
		if !even && (root.Val%2 == 1 || prev <= root.Val) {
			return false
		}
		// 记录当前节点为第 i 层的最新前驱
		d[i] = root.Val
		return dfs(root.Left, i+1) && dfs(root.Right, i+1)
	}
	return dfs(root, 0)
}