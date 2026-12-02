// ============================================================================
// 173. 二叉搜索树迭代器 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列恰好是严格递增序列。
// 在构造函数中一次性递归执行「左 -> 根 -> 右」中序遍历，将所有节点值按升序存入数组 vals，并初始化读取指针 cur = 0。
// next() 直接返回 vals[cur++]，hasNext() 判断 cur < vals.size()，单次调用均为严格 O(1)。
//
// 【图示推演】
// BST:     7
//         ╱ ╲
//        3   15
//           ╱  ╲
//          9   20
//   构造中序展平 -> vals = [3, 7, 9, 15, 20], cur = 0
//   next()->3 (cur=1), next()->7 (cur=2), hasNext()->true (2<5)
//
// 【复杂度分析】
// 时间复杂度：构造为 O(n)，next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(n)，需要数组存储树中全部 n 个节点的值。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
type BSTIterator struct {
	cur  int
	vals []int
}

func Constructor(root *TreeNode) BSTIterator {
	it := BSTIterator{vals: []int{}}
	var inorder func(*TreeNode)
	inorder = func(root *TreeNode) {
		if root != nil {
			inorder(root.Left)
			// 按左-根-右顺序记录节点值，保证 vals 严格升序
			it.vals = append(it.vals, root.Val)
			inorder(root.Right)
		}
	}
	inorder(root)
	return it
}

func (this *BSTIterator) Next() int {
	// 取出当前游标指向的值并后移游标
	res := this.vals[this.cur]
	this.cur++
	return res
}

func (this *BSTIterator) HasNext() bool {
	// 通过游标位置判断是否还有剩余元素
	return this.cur < len(this.vals)
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * obj := Constructor(root);
 * param_1 := obj.Next();
 * param_2 := obj.HasNext();
 */
