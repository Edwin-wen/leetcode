// ============================================================================
// 315. 计算右侧小于当前元素的个数 - 方法二：离散化 + 线段树
//
// 【题目描述】
// 给你一个整数数组 nums ，按要求返回一个新数组 counts 。数组 counts 有该性质： counts[i] 的值是 nums[i] 右侧小于 nums[i] 的元素的数量。
//
// 示例 1：
//
// 输入：nums = [5,2,6,1]
// 输出：[2,1,1,0]
// 解释：
// 5 的右侧有 2 个更小的元素 (2 和 1)
// 2 的右侧仅有 1 个更小的元素 (1)
// 6 的右侧有 1 个更小的元素 (1)
// 1 的右侧有 0 个更小的元素
//
// 示例 2：
//
// 输入：nums = [-1]
// 输出：[0]
//
// 示例 3：
//
// 输入：nums = [-1,-1]
// 输出：[0,0]
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - -10^4 <= nums[i] <= 10^4
//
// 【算法思路】
// 与方法一相同，先将原数组去重并排序得到 1..k 的离散化值域映射。
// 在值域 [1, k] 上建立一棵线段树维护各排名出现频次之和。从右向左逆序遍历 nums，设当前元素排名为 x：
// 查询区间 [1, x - 1] 的节点频次和即为右侧严格小于 nums[i] 的元素数量，同时将排名 x 处的计数加 1（tree.modify(1, x, 1)）。
//
// 【图示推演】
// 示例：nums = [5, 2, 6, 1]，离散化值域 [1, 4]
// i=3 (1->1): 改位置1为1, 查[1,0]=0 -> ans[3]=0
// i=2 (6->4): 改位置4为1, 查[1,3]=1 -> ans[2]=1
// i=1 (2->2): 改位置2为1, 查[1,1]=1 -> ans[1]=1
// i=0 (5->3): 改位置3为1, 查[1,2]=2 -> ans[0]=2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，离散化排序与 n 次线段树单点加 1、区间求和均为 O(n log n)。
// - 空间复杂度：O(n)，4n 大小的线段树及离散化结构占线性空间。
// ============================================================================

type node struct {
	l, r, v int
}

type segmentTree struct {
	tr []node
}

func newSegmentTree(n int) *segmentTree {
	t := &segmentTree{tr: make([]node, n<<2)}
	t.build(1, 1, n)
	return t
}

func (t *segmentTree) build(u, l, r int) {
	t.tr[u].l, t.tr[u].r = l, r
	if l == r {
		return
	}
	mid := (l + r) >> 1
	t.build(u<<1, l, mid)
	t.build(u<<1|1, mid+1, r)
}

func (t *segmentTree) modify(u, x, v int) {
	// 线段树定位叶子节点累加计数 v 并回溯 pushup
	if t.tr[u].l == x && t.tr[u].r == x {
		t.tr[u].v += v
		return
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	if x <= mid {
		t.modify(u<<1, x, v)
	} else {
		t.modify(u<<1|1, x, v)
	}
	t.pushup(u)
}

func (t *segmentTree) pushup(u int) {
	t.tr[u].v = t.tr[u<<1].v + t.tr[u<<1|1].v
}

func (t *segmentTree) query(u, l, r int) int {
	// 完全覆盖直接返回区间和，否则按中点二分左右子树
	if t.tr[u].l >= l && t.tr[u].r <= r {
		return t.tr[u].v
	}
	mid := (t.tr[u].l + t.tr[u].r) >> 1
	v := 0
	if l <= mid {
		v += t.query(u<<1, l, r)
	}
	if r > mid {
		v += t.query(u<<1|1, l, r)
	}
	return v
}

func countSmaller(nums []int) []int {
	s := map[int]struct{}{}
	for _, v := range nums {
		s[v] = struct{}{}
	}
	alls := make([]int, 0, len(s))
	for v := range s {
		alls = append(alls, v)
	}
	sort.Ints(alls)
	m := map[int]int{}
	for i, v := range alls {
		m[v] = i + 1
	}
	tree := newSegmentTree(len(alls))
	ans := make([]int, len(nums))
	for i := len(nums) - 1; i >= 0; i-- {
		x := m[nums[i]]
		// 从右向左依次插入排名并查询严格更小值域区间的元素个数
		tree.modify(1, x, 1)
		ans[i] = tree.query(1, 1, x-1)
	}
	return ans
}
