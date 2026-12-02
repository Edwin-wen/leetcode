// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法二：预处理结点数
//
// 【算法思路】
// 若在静态 BST 上频繁查询不同的第 k 小元素，每次重新中序遍历会重复扫描左侧路径。为此可预先统计并缓存每个节点为根的子树节点总数 cnt[node]。
// 查询时从根下行：设左子树节点数为 v。若 v == k - 1，则当前节点正是第 k 小；若 v < k - 1，说明目标在右子树，跳过左子树和根（令 k -= v + 1）并转向右孩子；若 v > k - 1，则只需转向左孩子。
//
// 【图示推演】
// 以 root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例（括号内为子树大小 cnt）：
//           5(6)
//          ╱   ╲
//        3(4)   6(1)
//        ╱ ╲
//      2(2) 4(1)
//      ╱
//    1(1)
//   在 5 处: 左子树 3 的大小 v=4 > k-1(=2) => 往左走至 3
//   在 3 处: 左子树 2 的大小 v=2 == k-1(=2) => 直接返回 3。
//
// 【复杂度分析】
// 时间复杂度：预处理 O(n)，单次查询 O(H)，其中 H 为树高（频繁查询场景下优势显著）。
// 空间复杂度：O(n)，哈希表 cnt 需存储全树 n 个节点的子树规模。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
type BST struct {
	cnt  map[*TreeNode]int
	root *TreeNode
}

func newBST(root *TreeNode) *BST {
	var count func(*TreeNode) int
	cnt := map[*TreeNode]int{}
	count = func(root *TreeNode) int {
		if root == nil {
			return 0
		}
		// 后序遍历统计并缓存每个子树的节点总数
		n := 1 + count(root.Left) + count(root.Right)
		cnt[root] = n
		return n
	}
	count(root)
	return &BST{cnt, root}
}

func (bst *BST) kthSmallest(k int) int {
	node := bst.root
	for node != nil {
		v := 0
		if node.Left != nil {
			v = bst.cnt[node.Left]
		}
		// 若左子树节点数恰好为 k-1，当前节点即为答案
		if v == k-1 {
			return node.Val
		}
		// 目标在右子树时扣除左子树与根的 v+1 个名额后右移，否则左移
		if v < k-1 {
			k -= (v + 1)
			node = node.Right
		} else {
			node = node.Left
		}
	}
	return 0
}

func kthSmallest(root *TreeNode, k int) int {
	bst := newBST(root)
	return bst.kthSmallest(k)
}