// ============================================================================
// 933. 最近的请求次数 - 方法二：二分查找
//
// 【算法思路】
// 因为时间戳 t 严格单调递增，若将历次请求的时间戳顺序保存在线性数组 s 中，则 s 天然有序。
// 每次调用 ping(t) 时，先将 t 追加到数组末尾，再在有序数组 s 中二分查找第一个大于等于 t - 3000 的下标 idx（lower_bound）。
// 下标 idx 及其之后的所有元素都落在闭区间 [t - 3000, t] 内，因此总长度减去 idx 即为所求请求次数。
//
// 【图示推演】
// 假设已有历史数组 s = [1, 100, 3001]，此时调用 ping(3002)：
//   1. 追加 3002 ──> s = [1, 100, 3001, 3002], 长度为 4
//   2. 二分查找下界 target = 3002 - 3000 = 2：
//      s[0]=1 < 2, s[1]=100 >= 2 ──> lower_bound 下标 idx = 1
//   3. 有效后缀长度 = 4 - 1 = 3（对应请求 100, 3001, 3002）。
//
// 【复杂度分析】
// 时间复杂度：每次查询 O(log n)，其中 n 为累计调用 ping 的总次数；空间复杂度：O(n)，保存历史所有请求时间戳。
// ============================================================================

type RecentCounter struct {
	s []int
}

func Constructor() RecentCounter {
	return RecentCounter{[]int{}}
}

func (this *RecentCounter) Ping(t int) int {
	// 追加最新时间戳，保持切片 s 严格升序
	this.s = append(this.s, t)
	// 二分查找首个大于等于 t - 3000 的位置
	search := func(x int) int {
		left, right := 0, len(this.s)
		for left < right {
			mid := (left + right) >> 1
			if this.s[mid] >= x {
				right = mid
			} else {
				left = mid + 1
			}
		}
		return left
	}
	// 切片总长减去起始下标即为 [t - 3000, t] 内的请求数
	return len(this.s) - search(t-3000)
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * obj := Constructor();
 * param_1 := obj.Ping(t);
 */