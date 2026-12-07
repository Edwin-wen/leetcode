// ============================================================================
// 1361. 验证二叉树 - 方法二：入度统计 + BFS
// 【题目描述】
// 二叉树上有 n 个节点，按从 0 到 n - 1 编号，其中节点 i 的两个子节点分别是 leftChild[i] 和 rightChild[i]。
//
// 只有 所有 节点能够形成且 只 形成 一颗 有效的二叉树时，返回 true；否则返回 false。
//
// 如果节点 i 没有左子节点，那么 leftChild[i] 就等于 -1。右子节点也符合该规则。
//
// 注意：节点没有值，本问题中仅仅使用节点编号。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 2, leftChild = [1,0], rightChild = [-1,-1]
// 输出：false
//
// 提示：
//
// - n == leftChild.length == rightChild.length
//
// - 1 <= n <= 10^4
//
// - -1 <= leftChild[i], rightChild[i] <= n - 1
//
// 【算法思路】
// 先统计所有节点的入度，找到入度为 0 的节点作为根节点；若不存在入度为 0 的节点则必有环，返回 false。
// 从根节点出发进行 BFS，用集合 vis 记录已访问节点；若遇到已访问的子节点说明存在多父或环，返回 false；遍历结束后检查访问总数是否等于 n。
// 【图示推演】
// n=4, left=[1,-1,3,-1], right=[2,-1,-1,-1]
// 入度: indeg=[0, 1, 1, 1] -> 唯一入度 0 节点 root=0
// BFS: 0 -> 访问 1, 2 -> 2 访问 3 -> |vis|=4 == n，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
// ============================================================================

func validateBinaryTreeNodes(n int, leftChild []int, rightChild []int) bool {
	indeg := make([]int, n)

	for _, c := range leftChild {
		if c != -1 {
			// 统计所有节点的入度
			indeg[c]++
		}
	}
	for _, c := range rightChild {
		if c != -1 {
			indeg[c]++
		}
	}

	root := -1
	for i, x := range indeg {
		// 找到入度为 0 的根节点
		if x == 0 {
			root = i
			break
		}
	}
	if root == -1 {
		return false
	}

	q := []int{root}
	vis := map[int]bool{root: true}

	for len(q) > 0 {
		i := q[0]
		q = q[1:]

		j := leftChild[i]
		if j != -1 {
			// 子节点已被访问过说明存在多父或环
			if vis[j] {
				return false
			}
			vis[j] = true
			q = append(q, j)
		}

		j = rightChild[i]
		if j != -1 {
			if vis[j] {
				return false
			}
			vis[j] = true
			q = append(q, j)
		}
	}

	return len(vis) == n
}