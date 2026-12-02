// ============================================================================
// 655. 输出二叉树 - 方法二：两次 BFS（层序求高 + 层序填表）
//
// 【算法思路】
// 把方法一中的两次递归 DFS 改写为两次迭代层序 BFS：
// 第一次 BFS 按层遍历二叉树，每完整扩展一层就将高度 h 加 1（初始 h = -1，遍历完根所在层后变为 0），从而求出树高 h 并创建 (h + 1) x (2^(h + 1) - 1) 的结果矩阵。
// 第二次 BFS 在队列中维护三元组 (node, r, c)，初始将 (root, 0, (n - 1) / 2) 入队；每次出队填写矩阵位置 [r][c]，再把非空左右子节点按列偏移量 2^(h - r - 1) 推入队列。
//
// 【图示推演】
// 示例：root = [1, 2]，首次 BFS 经历 2 层 -> h = 1 -> m = 2, n = 3
// 二次 BFS 初始队列：[(1, r=0, c=1)]
// 出队 (1, 0, 1): 填 ans[0][1]='1'，偏移 2^(1-0-1)=1，左子入队 (2, 1, 0)
// 出队 (2, 1, 0): 填 ans[1][0]='2'，得到 [['','1',''], ['2','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，受限于输出矩阵的总单元格数量。
// - 空间复杂度：O(2^h)（树节点队列宽度上界；不计返回矩阵时，队列最多容纳一层的节点）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func printTree(root *TreeNode) [][]string {
	h := height(root)
	m, n := h+1, (1<<(h+1))-1
	ans := make([][]string, m)
	for i := range ans {
		ans[i] = make([]string, n)
		for j := range ans[i] {
			ans[i][j] = ""
		}
	}
	// 第二次 BFS 从顶行中心列 (0, (n-1)/2) 开始逐层填表
	q := []tuple{tuple{root, 0, (n - 1) / 2}}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		root := p.node
		r, c := p.r, p.c
		ans[r][c] = strconv.Itoa(root.Val)
		// 将非空左右子节点按列偏移量推入队列
		if root.Left != nil {
			q = append(q, tuple{root.Left, r + 1, c - int(math.Pow(float64(2), float64(h-r-1)))})
		}
		if root.Right != nil {
			q = append(q, tuple{root.Right, r + 1, c + int(math.Pow(float64(2), float64(h-r-1)))})
		}
	}
	return ans
}

// 第一次 BFS 按层数扩展计算树高 h
func height(root *TreeNode) int {
	h := -1
	q := []*TreeNode{root}
	for len(q) > 0 {
		h++
		for n := len(q); n > 0; n-- {
			root := q[0]
			q = q[1:]
			if root.Left != nil {
				q = append(q, root.Left)
			}
			if root.Right != nil {
				q = append(q, root.Right)
			}
		}
	}
	return h
}

type tuple struct {
	node *TreeNode
	r    int
	c    int
}