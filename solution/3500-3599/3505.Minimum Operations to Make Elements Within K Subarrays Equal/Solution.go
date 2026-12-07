// ============================================================================
// 3505. 使 K 个子数组内元素相等的最少操作数 - 方法一：有序集合（对顶结构） + 动态规划
// 【算法思路】
// 将长度为 x 的子数组变为所有元素相等，最少操作数是将所有元素变为该子数组的中位数 mid，代价为 |l| * mid - s1 + s2 - |r| * mid。
// 设计 MedianCost 数据结构，用两个有序多重集合 l（较小一半，元素和 s1）与 r（较大一半，元素和 s2）维护大小为 x 的滑动窗口，始终保持 0 <= |l| - |r| <= 1，使 l 的最大值即为中位数，从而 O(log x) 增删元素、O(1) 查询当前窗口代价 w。
// 随后用动态规划求解选 k 个不重叠长度为 x 子数组的最小总代价：f[i][j] 表示前 i 个元素选出 j 个子数组的最小操作数，转移为 f[i][j] = min(f[i-1][j], f[i-x][j-1] + w)，最终返回 f[n][k]。
// 【图示推演】
// 以 nums = [5, -2, 1, 3, 7, 3, 6, 4, -1], x = 3, k = 2 为例：
//   滑动窗口求各长度为 3 子数组变为中位数的最小代价 w：
//     [5,-2,1]  mid=1 -> w=7;   [-2,1,3] mid=1 -> w=5
//     [1,3,7]   mid=3 -> w=6;   [3,7,3]  mid=3 -> w=4
//     [7,3,6]   mid=6 -> w=4;   [3,6,4]  mid=4 -> w=3
//   DP 选 2 个不重叠窗口：选 [-2,1,3](w=5) 与 [3,6,4](w=3) -> 总代价 5 + 3 = 8。
// 【复杂度分析】
// 时间复杂度：O(n * (log x + k))，其中 n 为数组长度，滑动窗口维护耗时 O(n log x)，DP 转移耗时 O(n * k)。
// 空间复杂度：O(n * k + x)，用于存储 DP 表 f 与滑动窗口有序集合。
// ============================================================================

type MedianCost struct {
	l, r   *redblacktree.Tree
	n1, n2 int
	s1, s2 int64
}

func NewMedianCost() *MedianCost {
	return &MedianCost{
		l: redblacktree.NewWithIntComparator(),
		r: redblacktree.NewWithIntComparator(),
	}
}

func addTo(tree *redblacktree.Tree, x int) {
	v, ok := tree.Get(x)
	if ok {
		tree.Put(x, v.(int)+1)
	} else {
		tree.Put(x, 1)
	}
}

func removeFrom(tree *redblacktree.Tree, x int) {
	v, _ := tree.Get(x)
	if v.(int) == 1 {
		tree.Remove(x)
	} else {
		tree.Put(x, v.(int)-1)
	}
}

// 通过红黑树调整左右两部分元素数量，保持 |l| >= |r| 且差值不超过 1
func (mc *MedianCost) adjust() {
	for mc.n1-mc.n2 > 1 {
		x := mc.l.Right().Key.(int)
		removeFrom(mc.l, x)
		mc.n1--
		mc.s1 -= int64(x)

		addTo(mc.r, x)
		mc.n2++
		mc.s2 += int64(x)
	}

	for mc.n2 > mc.n1 {
		x := mc.r.Left().Key.(int)
		removeFrom(mc.r, x)
		mc.n2--
		mc.s2 -= int64(x)

		addTo(mc.l, x)
		mc.n1++
		mc.s1 += int64(x)
	}
}

func (mc *MedianCost) add(x int) {
	addTo(mc.r, x)
	mc.n2++
	mc.s2 += int64(x)

	y := mc.r.Left().Key.(int)
	removeFrom(mc.r, y)
	mc.n2--
	mc.s2 -= int64(y)

	addTo(mc.l, y)
	mc.n1++
	mc.s1 += int64(y)

	mc.adjust()
}

func (mc *MedianCost) remove(x int) {
	if _, ok := mc.l.Get(x); ok {
		removeFrom(mc.l, x)
		mc.n1--
		mc.s1 -= int64(x)
	} else {
		removeFrom(mc.r, x)
		mc.n2--
		mc.s2 -= int64(x)
	}
	mc.adjust()
}

func (mc *MedianCost) query() int64 {
	mid := int64(mc.l.Right().Key.(int))
	// 基于中位数与左右部分和 O(1) 计算当前窗口最小操作代价
	return int64(mc.n1)*mid - mc.s1 + mc.s2 - int64(mc.n2)*mid
}

func minOperations(nums []int, x int, k int) int64 {
	n := len(nums)
	const INF int64 = math.MaxInt64 / 4

	f := make([][]int64, n+1)
	for i := range f {
		f[i] = make([]int64, k+1)
		for j := range f[i] {
			f[i][j] = INF
		}
	}
	f[0][0] = 0

	mc := NewMedianCost()
	for i := 1; i <= n; i++ {
		mc.add(nums[i-1])
		w := mc.query()

		for j := 0; j <= k; j++ {
			f[i][j] = f[i-1][j]
			if j > 0 && i >= x {
				// DP 转移：跳过当前位置或将当前长度为 x 的窗口作为第 j 个子数组
				f[i][j] = min(f[i][j], f[i-x][j-1]+w)
			}
		}

		if i >= x {
			mc.remove(nums[i-x])
		}
	}

	return f[n][k]
}
