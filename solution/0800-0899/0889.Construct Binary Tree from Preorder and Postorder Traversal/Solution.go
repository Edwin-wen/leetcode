// ============================================================================
// 889. 从前序与后序遍历序列构造二叉树 - 方法一：递归（双区间端点表示）
//
// 【算法思路】
// 前序遍历顺序为「根-左-右」，后序遍历顺序为「左-右-根」。先用哈希表记录后序遍历中每个值对应的下标以便快速切分。
// 设计递归函数 dfs(a, b, c, d)，根据前序区间 [a, b] 和后序区间 [c, d] 构造子树根结点 preorder[a]。
// 若区间长度为 1 直接返回叶结点；否则取 preorder[a + 1] 作为左子树的根，在后序中找到其下标 i，由此算出左子树结点数 m = i - c + 1，进而递归构造左右子树。
//
// 【图示推演】
// 以 preorder = [1, 2, 4, 5, 3, 6, 7], postorder = [4, 5, 2, 6, 7, 3, 1] 为例：
// 根为 preorder[0] = 1；左子根为 preorder[1] = 2，在 postorder 中下标 i = 2
// 左子树大小 m = 2 - 0 + 1 = 3：
//   前序: [1] | [2, 4, 5] | [3, 6, 7]
//          根    左子树     右子树
//   后序: [4, 5, 2] | [6, 7, 3] | [1]
//          左子树      右子树     根
// 递归构建左子树 (1,3,0,2) 与右子树 (4,6,3,5) 即得完整二叉树。
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树结点数（包含哈希表与递归栈空间）。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func constructFromPrePost(preorder []int, postorder []int) *TreeNode {
	pos := map[int]int{}
	// 构建后序值到下标的哈希表 pos
	for i, x := range postorder {
		pos[x] = i
	}
	var dfs func(int, int, int, int) *TreeNode
	dfs = func(a, b, c, d int) *TreeNode {
		// 前序区间左端点越过右端点，说明为空子树
		if a > b {
			return nil
		}
		// 以 preorder[a] 创建当前子树根结点
		root := &TreeNode{Val: preorder[a]}
		if a == b {
			return root
		}
		// 找到左子根 preorder[a+1] 在后序中的位置 i，并计算左子树大小 m
		i := pos[preorder[a+1]]
		m := i - c + 1
		// 递归构建左子树和右子树
		root.Left = dfs(a+1, a+m, c, i)
		root.Right = dfs(a+m+1, b, i+1, d-1)
		return root
	}
	return dfs(0, len(preorder)-1, 0, len(postorder)-1)
}