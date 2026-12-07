// ============================================================================
// 2407. 最长递增子序列 II - 方法一：值域线段树优化 DP
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 k 。
//
// 找到 nums 中满足以下要求的最长子序列：
//
// - 子序列 严格递增
//
// - 子序列中相邻元素的差值 不超过 k 。
//
// 请你返回满足上述要求的 最长子序列 的长度。
//
// 子序列 是从一个数组中删除部分元素后，剩余元素不改变顺序得到的数组。
//
// 示例 1：
//
// 输入：nums = [4,2,1,4,3,4,5,8,15], k = 3
// 输出：5
// 解释：
// 满足要求的最长子序列是 [1,3,4,5,8] 。
// 子序列长度为 5 ，所以我们返回 5 。
// 注意子序列 [1,3,4,5,8,15] 不满足要求，因为 15 - 8 = 7 大于 3 。
//
// 示例 2：
//
// 输入：nums = [7,4,5,1,8,12,4,7], k = 5
// 输出：4
// 解释：
// 满足要求的最长子序列是 [4,5,8,12] 。
// 子序列长度为 4 ，所以我们返回 4 。
//
// 示例 3：
//
// 输入：nums = [1,5], k = 1
// 输出：1
// 解释：
// 满足要求的最长子序列是 [1] 。
// 子序列长度为 1 ，所以我们返回 1 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i], k <= 10^5
//
// 【算法思路】
// 设 f[v] 表示以数值 v 结尾、且相邻差不超过 k 的最长严格递增子序列长度。遍历到元素 v 时，其合法前驱值域为 [v - k, v - 1]，转移方程为 f[v] = max_{x in [v-k, v-1]} f[x] + 1。
// 由于值域最大为 max(nums) <= 10^5，使用值域线段树维护区间最大值：对每个元素 v，先 O(log V) 查询区间 [v - k, v - 1] 的最大值加 1 得到 t，再单点更新位置 v 的值为 t。
// 【图示推演】
// 以 nums = [4, 2, 1, 4, 3, 4, 5, 8, 15], k = 3 为例：
//   v=4: 查 [1,3] 得 0 -> f[4]=1
//   v=2: 查 [-1,1] 得 0 -> f[2]=1; v=1 -> f[1]=1
//   v=3: 查 [0,2] 得 f[2]=1 -> f[3]=2
//   v=4: 查 [1,3] 得 f[3]=2 -> f[4]=3
//   v=5: 查 [2,4] 得 f[4]=3 -> f[5]=4; v=8: 查 [5,7] 得 f[5]=4 -> f[8]=5
//   v=15: 查 [12,14] 得 0 -> f[15]=1  => 最长长度为 5
// 【复杂度分析】
// 时间复杂度：O(n log V)，其中 n 为数组长度，V = max(nums) <= 10^5 为值域上限。
// 空间复杂度：O(V)，线段树数组占用 4V 空间。
// ============================================================================

func lengthOfLIS(nums []int, k int) int {
	mx := slices.Max(nums)
	tree := newSegmentTree(mx)
	ans := 1
	for _, v := range nums {
		// 在线段树中查询合法前驱区间 [v-k, v-1] 的最大长度并加 1
		t := tree.query(1, v-k, v-1) + 1
		ans = max(ans, t)
		// 单点更新值 v 对应的最长递增子序列长度
		tree.modify(1, v, t)
	}
	return ans
}

type node struct {
	l int
	r int
	v int
}

type segmentTree struct {
	tr []*node
}

func newSegmentTree(n int) *segmentTree {
	tr := make([]*node, n<<2)
	for i := range tr {
		tr[i] = &node{}
	}
	t := &segmentTree{tr}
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
	t.pushup(u)
}

func (t *segmentTree) modify(u, x, v int) {
	if t.tr[u].l == x && t.tr[u].r == x {
		t.tr[u].v = v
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
	// 合并左右子节点维护区间最大值
	t.tr[u].v = max(t.tr[u<<1].v, t.tr[u<<1|1].v)
}