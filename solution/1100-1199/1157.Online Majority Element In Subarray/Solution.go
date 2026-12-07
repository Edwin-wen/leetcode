// ============================================================================
// 1157. 子数组中占绝大多数的元素 - 方法一：线段树 + 摩尔投票 + 二分查找
// 【题目描述】
// 设计一个数据结构，有效地找到给定子数组的 多数元素 。
//
// 子数组的 多数元素 是在子数组中出现 threshold 次数或次数以上的元素。
//
// 实现 MajorityChecker 类:
//
// - MajorityChecker(int[] arr) 会用给定的数组 arr 对 MajorityChecker 初始化。
//
// - int query(int left, int right, int threshold) 返回子数组中的元素 arr[left...right] 至少出现 threshold 次数，如果不存在这样的元素则返回 -1。
//
// 示例 1：
//
// 输入:
// ["MajorityChecker", "query", "query", "query"]
// [[[1, 1, 2, 2, 1, 1]], [0, 5, 4], [0, 3, 3], [2, 3, 2]]
// 输出：
// [null, 1, -1, 2]
//
// 解释：
// MajorityChecker majorityChecker = new MajorityChecker([1,1,2,2,1,1]);
// majorityChecker.query(0,5,4); // 返回 1
// majorityChecker.query(0,3,3); // 返回 -1
// majorityChecker.query(2,3,2); // 返回 2
//
// 提示：
//
// - 1 <= arr.length <= 2 * 10^4
//
// - 1 <= arr[i] <= 2 * 10^4
//
// - 0 <= left <= right < arr.length
//
// - threshold <= right - left + 1
//
// - 2 * threshold > right - left + 1
//
// - 调用 query 的次数最多为 10^4
//
// 【算法思路】
// 摩尔投票满足结合律：若两子区间的候选众数相同则票数相加，不同则票数相减并保留票数较大者。因此可用线段树维护任意区间的摩尔投票候选众数 x。
// 同时用哈希表 d 记录每个值的所有有序下标；查询 [left, right] 时，先在线段树中查出唯一可能的候选众数 x，再在 d[x] 上二分统计其在 [left, right] 内的真实出现次数并与 threshold 比较。
// 【图示推演】
// 以 arr = [1, 1, 2, 2, 1, 1], query(0, 5, 4) 为例：
//   线段树左半 [1,1,2] -> (1, 1)，右半 [2,1,1] -> (1, 1)
//   合并得候选众数 x = 1（票数 2）
//   在 d[1] = [0, 1, 4, 5] 中二分 [0, 5] 范围内下标个数 = 4 >= 4 -> 返回 1。
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次查询 O(log n)；空间复杂度：O(n)。
// ============================================================================

type node struct {
	l, r, x, cnt int
}

type segmentTree struct {
	nums []int
	tr   []*node
}

type pair struct{ x, cnt int }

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
		t.tr[u].x = t.nums[l-1]
		t.tr[u].cnt = 1
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid)
	t.build(u<<1|1, mid+1, r)
	t.pushup(u)
}

func (t *segmentTree) query(u, l, r int) pair {
	if t.tr[u].l >= l && t.tr[u].r <= r {
		return pair{t.tr[u].x, t.tr[u].cnt}
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	if r <= mid {
		return t.query(u<<1, l, r)
	}
	if l > mid {
		return t.query(u<<1|1, l, r)
	}
	left, right := t.query(u<<1, l, r), t.query(u<<1|1, l, r)
	// 跨左右子区间查询时按摩尔投票规则合并候选与票数
	if left.x == right.x {
		left.cnt += right.cnt
	} else if left.cnt >= right.cnt {
		left.cnt -= right.cnt
	} else {
		right.cnt -= left.cnt
		left = right
	}
	return left
}

func (t *segmentTree) pushup(u int) {
	// pushup 合并左右子节点的候选众数
	if t.tr[u<<1].x == t.tr[u<<1|1].x {
		t.tr[u].x = t.tr[u<<1].x
		t.tr[u].cnt = t.tr[u<<1].cnt + t.tr[u<<1|1].cnt
	} else if t.tr[u<<1].cnt >= t.tr[u<<1|1].cnt {
		t.tr[u].x = t.tr[u<<1].x
		t.tr[u].cnt = t.tr[u<<1].cnt - t.tr[u<<1|1].cnt
	} else {
		t.tr[u].x = t.tr[u<<1|1].x
		t.tr[u].cnt = t.tr[u<<1|1].cnt - t.tr[u<<1].cnt
	}
}

type MajorityChecker struct {
	tree *segmentTree
	d    map[int][]int
}

func Constructor(arr []int) MajorityChecker {
	tree := newSegmentTree(arr)
	d := map[int][]int{}
	for i, x := range arr {
		d[x] = append(d[x], i)
	}
	return MajorityChecker{tree, d}
}

func (this *MajorityChecker) Query(left int, right int, threshold int) int {
	// 线段树查询区间候选众数 x
	x := this.tree.query(1, left+1, right+1).x
	// 在有序下标列表 d[x] 上二分统计 [left, right] 内出现次数
	l := sort.SearchInts(this.d[x], left)
	r := sort.SearchInts(this.d[x], right+1)
	if r-l >= threshold {
		return x
	}
	return -1
}

/**
 * Your MajorityChecker object will be instantiated and called as such:
 * obj := Constructor(arr);
 * param_1 := obj.Query(left,right,threshold);
 */