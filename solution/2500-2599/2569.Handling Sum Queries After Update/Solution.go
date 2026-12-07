// ============================================================================
// 2569. 更新数组后处理求和查询 - 方法一：线段树
//
// 【题目描述】
// 给你两个下标从 0 开始的数组 nums1 和 nums2 ，和一个二维数组 queries 表示一些操作。总共有 3 种类型的操作：
//
// - 操作类型 1 为 queries[i] = [1, l, r] 。你需要将 nums1 从下标 l 到下标 r 的所有 0 反转成 1 并且所有 1 反转成 0 。l 和 r 下标都从 0 开始。
//
// - 操作类型 2 为 queries[i] = [2, p, 0] 。对于 0 <= i < n 中的所有下标，令 nums2[i] = nums2[i] + nums1[i] * p 。
//
// - 操作类型 3 为 queries[i] = [3, 0, 0] 。求 nums2 中所有元素的和。
//
// 请你返回一个 数组，包含 所有第三种操作类型 的答案。
//
// 示例 1：
//
// 输入：nums1 = [1,0,1], nums2 = [0,0,0], queries = [[1,1,1],[2,1,0],[3,0,0]]
// 输出：[3]
// 解释：第一个操作后 nums1 变为 [1,1,1] 。第二个操作后，nums2 变成 [1,1,1] ，所以第三个操作的答案为 3 。所以返回 [3] 。
//
// 示例 2：
//
// 输入：nums1 = [1], nums2 = [5], queries = [[2,0,0],[3,0,0]]
// 输出：[5]
// 解释：第一个操作后，nums2 保持不变为 [5] ，所以第二个操作的答案是 5 。所以返回 [5] 。
//
// 提示：
//
// - 1 <= nums1.length,nums2.length <= 10^5
//
// - nums1.length = nums2.length
//
// - 1 <= queries.length <= 10^5
//
// - queries[i].length = 3
//
// - 0 <= l <= r <= nums1.length - 1
//
// - 0 <= p <= 10^6
//
// - 0 <= nums1[i] <= 1
//
// - 0 <= nums2[i] <= 10^9
//
// 【算法思路】
// 操作 3 仅查询 nums2 所有元素的总和，操作 2 使 nums2 总和增加 p * sum(nums1)，
// 因此无需维护 nums2 的每个元素，只需用一个 64 位整数 s 实时记录 sum(nums2)。
// 核心瓶颈在于操作 1 对 nums1 的区间 [l, r] 执行 0/1 翻转：使用带懒标记（lazy）的线段树维护 nums1 的区间和（1 的个数）。
// 整段翻转时，将 lazy 异或 1，区间和更新为 (r - l + 1) - s；操作 2 查询根节点总和并累加 p * sum(nums1) 到 s。
//
// 【图示推演】
// 以 nums1 = [1, 0, 1], nums2 = [0, 0, 0], queries = [[1,1,1],[2,1,0],[3,0,0]] 为例：
//   初始：s = 0，线段树根区间 [1,3] 和为 2
//   [1,1,1]：翻转 1-based [2,2] -> 根区间和变为 3
//   [2,1,0]：s += 1 * query(1,1,3) = 0 + 3 = 3
//   [3,0,0]：记录当前 s = 3，最终返回 [3]。
//
// 【复杂度分析】
// 时间复杂度：O(n + m log n)，其中 n 为数组长度，m 为操作次数，建树 O(n)，每次区间修改/查询 O(log n)。
// 空间复杂度：O(n)，线段树节点数组占用 4n 空间。
// ============================================================================

type node struct {
	l, r, s, lazy int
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
		t.tr[u].s = t.nums[l-1]
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid)
	t.build(u<<1|1, mid+1, r)
	t.pushup(u)
}

func (t *segmentTree) modify(u, l, r int) {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		// 整段覆盖时翻转懒标记并更新区间 1 的个数为 len - s
		t.tr[u].lazy ^= 1
		t.tr[u].s = t.tr[u].r - t.tr[u].l + 1 - t.tr[u].s
		return
	}
	t.pushdown(u)
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	if l <= mid {
		t.modify(u<<1, l, r)
	}
	if r > mid {
		t.modify(u<<1|1, l, r)
	}
	t.pushup(u)
}

func (t *segmentTree) query(u, l, r int) int {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		return t.tr[u].s
	}
	t.pushdown(u)
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	res := 0
	if l <= mid {
		res += t.query(u<<1, l, r)
	}
	if r > mid {
		res += t.query(u<<1|1, l, r)
	}
	return res
}

func (t *segmentTree) pushup(u int) {
	t.tr[u].s = t.tr[u<<1].s + t.tr[u<<1|1].s
}

func (t *segmentTree) pushdown(u int) {
	// 将翻转标记下传给左右子树并清空当前节点标记
	if t.tr[u].lazy == 1 {
		mid := (t.tr[u].l + t.tr[u].r) >> 1
		t.tr[u<<1].s = mid - t.tr[u].l + 1 - t.tr[u<<1].s
		t.tr[u<<1].lazy ^= 1
		t.tr[u<<1|1].s = t.tr[u].r - mid - t.tr[u<<1|1].s
		t.tr[u<<1|1].lazy ^= 1
		t.tr[u].lazy ^= 1
	}
}

func handleQuery(nums1 []int, nums2 []int, queries [][]int) (ans []int64) {
	tree := newSegmentTree(nums1)
	var s int64
	for _, x := range nums2 {
		s += int64(x)
	}
	for _, q := range queries {
		if q[0] == 1 {
			tree.modify(1, q[1]+1, q[2]+1)
		} else if q[0] == 2 {
			// 操作 2 利用线段树根节点总和 O(1) 增量更新 nums2 总和
			s += int64(q[1] * tree.query(1, 1, len(nums1)))
		} else {
			ans = append(ans, s)
		}
	}
	return
}