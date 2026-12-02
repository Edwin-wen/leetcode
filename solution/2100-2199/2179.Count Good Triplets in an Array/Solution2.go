// ============================================================================
// 2179. 统计数组中好三元组数目 - 方法二：线段树
//
// 【算法思路】
// 整体思路与方法一相同：枚举 nums1 中的每个元素作为好三元组的中间值 y，设其在 nums2 中的 1-based 位置为 p。
// 使用线段树维护区间 [1, n] 内已遍历元素的个数，单次查询 [1, p] 得到左侧合法元素数 left，结合 [1, n] 总数算出右侧尚未遍历且位置大于 p 的元素数 right = (n - p) - (total - left)，累加 left * right 后单点更新位置 p 加 1。
//
// 【图示推演】
// 以 nums1 = [2,0,1,3], nums2 = [0,1,2,3] 为例，pos = {0:1, 1:2, 2:3, 3:4}：
//   num=2 (p=3): query[1,3]=0 -> left=0, right=1 -> +0, modify(3,+1)
//   num=0 (p=1): query[1,1]=0 -> left=0, right=2 -> +0, modify(1,+1)
//   num=1 (p=2): query[1,2]=1 -> left=1, right=1 -> +1, modify(2,+1)
//   num=3 (p=4): query[1,4]=3 -> left=3, right=0 -> +0 -> 总计 1 个好三元组
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，建树 O(n)，每次单点修改与区间查询均为 O(log n)。
// - 空间复杂度：O(n)，线段树节点数组大小为 4n。
// ============================================================================

type Node struct {
	l, r, v int
}

type SegmentTree struct {
	tr []Node
}

func NewSegmentTree(n int) *SegmentTree {
	tr := make([]Node, 4*n)
	st := &SegmentTree{tr: tr}
	st.build(1, 1, n)
	return st
}

func (st *SegmentTree) build(u, l, r int) {
	st.tr[u].l = l
	st.tr[u].r = r
	if l == r {
		return
	}
	mid := (l + r) >> 1
	st.build(u<<1, l, mid)
	st.build(u<<1|1, mid+1, r)
}

func (st *SegmentTree) modify(u, x, v int) {
	if st.tr[u].l == x && st.tr[u].r == x {
		st.tr[u].v += v
		return
	}
	mid := (st.tr[u].l + st.tr[u].r) >> 1
	if x <= mid {
		st.modify(u<<1, x, v)
	} else {
		st.modify(u<<1|1, x, v)
	}
	st.pushup(u)
}

func (st *SegmentTree) pushup(u int) {
	st.tr[u].v = st.tr[u<<1].v + st.tr[u<<1|1].v
}

func (st *SegmentTree) query(u, l, r int) int {
	if st.tr[u].l >= l && st.tr[u].r <= r {
		return st.tr[u].v
	}
	mid := (st.tr[u].l + st.tr[u].r) >> 1
	res := 0
	if l <= mid {
		res += st.query(u<<1, l, r)
	}
	if r > mid {
		res += st.query(u<<1|1, l, r)
	}
	return res
}

func goodTriplets(nums1 []int, nums2 []int) int64 {
	n := len(nums1)
	pos := make(map[int]int)
	for i, v := range nums2 {
		// 记录每个值在 nums2 中的 1-based 位置
		pos[v] = i + 1
	}

	tree := NewSegmentTree(n)
	var ans int64

	for _, num := range nums1 {
		p := pos[num]
		// 线段树查询左侧已出现元素数 left 与右侧未出现元素数 right
		left := tree.query(1, 1, p)
		right := n - p - (tree.query(1, 1, n) - tree.query(1, 1, p))
		ans += int64(left * right)
		// 单点更新位置 p 计数加 1
		tree.modify(1, p, 1)
	}

	return ans
}
