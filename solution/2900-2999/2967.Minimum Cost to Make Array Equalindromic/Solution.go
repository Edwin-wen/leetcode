// ============================================================================
// 2967. 使数组成为等数数组的最小代价 - 方法一：预处理 + 排序 + 二分查找
//
// 【算法思路】
// 将所有数变为同一个数 x 的总代价 sum(|nums[i] - x|) 在 x 取数组排序后的中位数时最小，且函数关于中位数单峰（凸函数）。
// 因此最优的目标回文数必在距离中位数最近的几个回文数之中。预先枚举半边 [1, 10^5] 构造所有奇偶长度回文数并排序存入数组 ps。
// 对 nums 排序取中位数 mid，在 ps 中二分定位 mid 附近位置 i，枚举 i - 1、i、i + 1 三个候选回文数计算代价取最小值。
//
// 【图示推演】
// 以 nums = [10, 12, 13, 14, 15] 为例：
//   排序后中位数 mid = nums[2] = 13
//   在回文表 ps 中二分查找 13 -> 邻近回文数为 11 和 22
//   代价 f(11) = |10-11|+|12-11|+|13-11|+|14-11|+|15-11| = 1+1+2+3+4 = 11
//   代价 f(22) = 12+10+9+8+7 = 46 -> 取较小值 11
//
// 【复杂度分析】
// 时间复杂度：O(n log n + log M)，排序 nums 需 O(n log n)，二分查找 O(log M)，计算邻近 3 个回文数代价 O(n)（预处理回文表均摊 O(1)）。
// 空间复杂度：O(M)，M = 2 * 10^5 为预处理回文数组 ps 的大小。
// ============================================================================

var ps [2 * 100000]int64

func init() {
	for i := 1; i <= 100000; i++ {
		s := strconv.Itoa(i)
		t1 := reverseString(s)
		t2 := reverseString(s[:len(s)-1])
		// 由左半边 s 分别镜像构造偶数长度与奇数长度回文数
		ps[2*i-2], _ = strconv.ParseInt(s+t1, 10, 64)
		ps[2*i-1], _ = strconv.ParseInt(s+t2, 10, 64)
	}
	sort.Slice(ps[:], func(i, j int) bool {
		return ps[i] < ps[j]
	})
}

func reverseString(s string) string {
	cs := []rune(s)
	for i, j := 0, len(cs)-1; i < j; i, j = i+1, j-1 {
		cs[i], cs[j] = cs[j], cs[i]
	}
	return string(cs)
}

func minimumCost(nums []int) int64 {
	sort.Ints(nums)
	// 在有序回文表中二分查找中位数的位置
	i := sort.Search(len(ps), func(i int) bool {
		return ps[i] >= int64(nums[len(nums)/2])
	})

	f := func(x int64) int64 {
		var ans int64
		for _, v := range nums {
			ans += int64(abs(int(x - int64(v))))
		}
		return ans
	}

	ans := int64(math.MaxInt64)
	// 检查中位数邻近的候选回文数，取最小总代价
	for j := i - 1; j <= i+1; j++ {
		if 0 <= j && j < len(ps) {
			ans = min(ans, f(ps[j]))
		}
	}
	return ans
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}