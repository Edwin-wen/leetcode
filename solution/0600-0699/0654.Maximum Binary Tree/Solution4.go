// ============================================================================
// 654. 最大二叉树 - 方法四：显式栈模拟区间分治
//
// 【算法思路】
// 在数组递增或递减的极端输入下，方法一的递归深度可达 n。为消除递归栈溢出的风险，使用显式栈保存待构建的子问题帧 Frame(l, r, side, parent)，表示把区间 [l, r]（或半开区间 [l, r)）构建出的子树挂到 parent 的左（side=0）或右（side=1）孩子上。
// 每次从栈顶弹出一帧：若区间为空则跳过；否则线性扫描区间找出最大值下标并创建节点 node，将其挂接到父节点对应侧（若 parent 为空则作为全局 root），再按「先右后左」顺序将右子区间和左子区间压栈。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 初始栈：[Frame(0, 5, root)]
// 弹出 [0,5]: 最大值 6 (idx=3) -> root=6，压入右 [4,5]、左 [0,2]
// 先弹出左 [0,2]: 最大值 3 -> 6.left=3，压入右 [1,2]、左 [0,-1](空)
// 依此类推直到显式栈为空，返回 root
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每次出栈对区间做线性扫描求最大值。
// - 空间复杂度：O(n)，显式栈最多保存 O(n) 个待处理区间帧。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func constructMaximumBinaryTree(nums []int) *TreeNode {
	type frame struct {
		l, r, side int
		parent     *TreeNode
	}
	n := len(nums)
	var root *TreeNode
	stk := []frame{{0, n - 1, 0, nil}}
	// 利用显式切片栈模拟区间分治过程
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		if cur.l > cur.r {
			continue
		}
		i := cur.l
		// 扫描当前区间找出最大值位置 i 并生成节点
		for j := cur.l; j <= cur.r; j++ {
			if nums[j] > nums[i] {
				i = j
			}
		}
		node := &TreeNode{Val: nums[i]}
		if cur.parent == nil {
			root = node
		} else if cur.side == 0 {
			cur.parent.Left = node
		} else {
			cur.parent.Right = node
		}
		// 按先右区间后左区间的顺序压栈
		stk = append(stk, frame{i + 1, cur.r, 1, node}, frame{cur.l, i - 1, 0, node})
	}
	return root
}
