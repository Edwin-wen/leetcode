// ============================================================================
// 654. 最大二叉树 - 方法五：线段树 + 显式栈
//
// 【算法思路】
// 结合方法二的线段树与方法四的显式栈：既用线段树把区间最大值查询加速到 O(log n)，又用显式栈取代函数递归，彻底避免深度退化链引起的栈溢出。
// 预处理数值到 1-based 下标的映射 d[val] 与线段树；显式栈初始放入 Frame(1, n, 0, nullptr)。每次弹出合法区间 [cur.l, cur.r]，调用 tree->query(1, cur.l, cur.r) 得到最大值 val 并建节点挂载到父节点，随后查出下标 i = d[val]，将右区间 [i+1, cur.r] 和左区间 [cur.l, i-1] 依次压栈。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 栈初值：[Frame(1, 6, root)]
// 弹出 [1,6]: query -> val=6, i=d[6]=4 -> root=6，压入 [5,6] 与 [1,3]
// 弹出 [1,3]: query -> val=3, i=d[3]=1 -> 6.left=3，压入 [2,3] 与 [1,0](跳过)
// 持续出栈建树直至栈空
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，建树 O(n) 加 n 次 O(log n) 的线段树查询。
// - 空间复杂度：O(n)，线段树、位置映射数组与显式栈共占 O(n) 空间。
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
	d := make([]int, 1010)
	for i, v := range nums {
		d[v] = i + 1
	}
	tree := newSegmentTree(nums)
	type frame struct {
		l, r, side int
		parent     *TreeNode
	}
	var root *TreeNode
	stk := []frame{{1, len(nums), 0, nil}}
	// 使用显式栈代替递归，规避最坏 O(n) 层调用栈
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		if cur.l > cur.r {
			continue
		}
		// 调用线段树查询当前区间最大值 val 并挂载到父节点
		val := tree.query(1, cur.l, cur.r)
		node := &TreeNode{Val: val}
		if cur.parent == nil {
			root = node
		} else if cur.side == 0 {
			cur.parent.Left = node
		} else {
			cur.parent.Right = node
		}
		i := d[val]
		// 根据映射下标 i 切分出左右子区间并压栈
		stk = append(stk, frame{i + 1, cur.r, 1, node}, frame{cur.l, i - 1, 0, node})
	}
	return root
}

type node struct {
	l int
	r int
	v int
}

type segmentTree struct {
	nums []int
	tr   []*node
}

func newSegmentTree(nums []int) *segmentTree {
	n := len(nums)
	tr := make([]*node, n<<2)
	for i := range tr {
		tr[i] = &node{}
	}
	t := &segmentTree{nums, tr}
	t.build(1, 1, n)
	return t
}

func (t *segmentTree) build(u, l, r int) {
	t.tr[u].l, t.tr[u].r = l, r
	if l == r {
		t.tr[u].v = t.nums[l-1]
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid)
	t.build(u<<1|1, mid+1, r)
	t.pushup(u)
}

func (t *segmentTree) query(u, l, r int) int {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		return t.tr[u].v
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	v := 0
	if l <= mid {
		v = t.query(u<<1, l, r)
	}
	if r > mid {
		v = max(v, t.query(u<<1|1, l, r))
	}
	return v
}

func (t *segmentTree) pushup(u int) {
	t.tr[u].v = max(t.tr[u<<1].v, t.tr[u<<1|1].v)
}
