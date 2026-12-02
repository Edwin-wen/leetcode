// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法一：两次 DFS
// 【算法思路】
// 一个节点的堂兄弟节点值之和等于「该节点所在层的全部节点值之和」减去「该节点与其亲兄弟节点的值之和」。
// 第一次 DFS 统计每一层的节点值总和 s[depth]；将根节点置 0 后，第二次 DFS 在父节点处计算左右子节点之和 sub，并将存在的子节点值更新为 s[depth + 1] - sub。
// 【图示推演】
// 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
//   第1次 DFS 统计层和: s[0]=5, s[1]=4+9=13, s[2]=1+10+7=18
//   第2次 DFS 替换值  : 根 5 → 0
//     父=5: 子和 sub=4+9=13 → 左4→13-13=0, 右9→13-13=0
//     父=4: 子和 sub=1+10=11 → 左1→18-11=7, 右10→18-11=7；父=9: 子和 sub=7 → 右7→18-7=11
// 【复杂度分析】
// 时间复杂度：O(n)，n 为二叉树节点数，两次 DFS 各访问每个节点一次。
// 空间复杂度：O(n)，层和数组 s 与递归栈最多占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func replaceValueInTree(root *TreeNode) *TreeNode {
	s := []int{}
	var dfs1 func(*TreeNode, int)
	dfs1 = func(root *TreeNode, depth int) {
		if root == nil {
			return
		}
		if len(s) <= depth {
			s = append(s, 0)
		}
		// 累加当前节点值到第 depth 层的总和中
		s[depth] += root.Val
		dfs1(root.Left, depth+1)
		dfs1(root.Right, depth+1)
	}
	var dfs2 func(*TreeNode, int)
	dfs2 = func(root *TreeNode, depth int) {
		l, r := 0, 0
		if root.Left != nil {
			l = root.Left.Val
		}
		if root.Right != nil {
			r = root.Right.Val
		}
		// 计算左右子节点（亲兄弟）的值之和
		sub := l + r
		depth++
		if root.Left != nil {
			// 用子层总和减去亲兄弟之和更新左子节点值
			root.Left.Val = s[depth] - sub
			dfs2(root.Left, depth)
		}
		if root.Right != nil {
			root.Right.Val = s[depth] - sub
			dfs2(root.Right, depth)
		}
	}
	// 先统计各层总和，再将根置 0 并执行第二次 DFS 更新子节点
	dfs1(root, 0)
	root.Val = 0
	dfs2(root, 0)
	return root
}