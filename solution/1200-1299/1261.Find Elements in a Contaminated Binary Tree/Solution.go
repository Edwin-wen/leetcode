// ============================================================================
// 1261. 在受污染的二叉树中查找元素 - 方法一：DFS + 哈希表
//
// 【算法思路】
// 二叉树节点值满足固定递推规则：根节点为 0，任意值为 x 的节点其左子节点为 2 * x + 1，右子节点为 2 * x + 2。
// 在构造函数中将 root->val 置为 0 后执行一次 DFS，自顶向下还原每个节点的真实值，并同步将所有节点值存入哈希集合 s。
// 调用 find(target) 时直接查询 target 是否在哈希集合 s 中即可，单次查询达到 O(1)。
//
// 【图示推演】
// 受污染树: [-1, null, -1]
// DFS 还原: root = 0 -> right = 2*0+2 = 2 -> 集合 s = {0, 2}
// find(1) -> false; find(2) -> true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次 find 查询 O(1)，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，用于存储所有节点值的哈希集合与 DFS 递归栈。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
type FindElements struct {
	s map[int]bool
}

func Constructor(root *TreeNode) FindElements {
	// 将根节点值恢复为 0
	root.Val = 0
	s := map[int]bool{}
	var dfs func(*TreeNode)
	dfs = func(root *TreeNode) {
		s[root.Val] = true
		if root.Left != nil {
			// 按公式 2*val+1 和 2*val+2 递推还原左右子树节点值
			root.Left.Val = root.Val*2 + 1
			dfs(root.Left)
		}
		if root.Right != nil {
			root.Right.Val = root.Val*2 + 2
			dfs(root.Right)
		}
	}
	dfs(root)
	return FindElements{s}
}

func (this *FindElements) Find(target int) bool {
	// 直接从哈希表中 O(1) 查询 target 是否存在
	return this.s[target]
}

/**
 * Your FindElements object will be instantiated and called as such:
 * obj := Constructor(root);
 * param_1 := obj.Find(target);
 */