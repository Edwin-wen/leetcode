// ============================================================================
// 362. 敲击计数器 - 方法一：单调数组 + 二分查找
//
// 【算法思路】
// 题目保证调用时的 timestamp 单调非递减递增，因此可以用一个有序数组 ts 按时间顺序追加每次敲击的时间戳。
// 查询时刻 timestamp 过去 5 分钟（300 秒）内的敲击次数，即统计区间 [timestamp - 299, timestamp] 内记录的个数。
// 由于数组中所有元素均不超过当前 timestamp，只需二分查找第一个大于等于 timestamp - 300 + 1 的下标 pos，
// 数组总长度减去 pos 即为窗口内的敲击次数。
//
// 【图示推演】
// 操作序列：hit(1), hit(2), hit(3), getHits(4), hit(300), getHits(300), getHits(301)
//   hit(1..3) 后 ts = [1, 2, 3]
//   getHits(4)：下界 4 - 299 = -295，二分得 pos = 0，返回 3 - 0 = 3
//   hit(300) 后 ts = [1, 2, 3, 300]
//   getHits(300)：下界 300 - 299 = 1，二分得 pos = 0，返回 4 - 0 = 4
//   getHits(301)：下界 301 - 299 = 2，二分得 pos = 1（指向 2），返回 4 - 1 = 3
//
// 【复杂度分析】
// 时间复杂度：hit 为均摊 O(1)，getHits 为 O(log n)；空间复杂度：O(n)，其中 n 为总敲击次数。
// ============================================================================

type HitCounter struct {
	// 切片 ts 按时间顺序保存所有敲击的时间戳
	ts []int
}

func Constructor() HitCounter {
	return HitCounter{}
}

func (this *HitCounter) Hit(timestamp int) {
	// 将新敲击的时间戳追加到单调有序切片末尾
	this.ts = append(this.ts, timestamp)
}

func (this *HitCounter) GetHits(timestamp int) int {
	// SearchInts 返回首个 >= timestamp-299 的索引，右侧元素均为最近 300 秒内敲击
	return len(this.ts) - sort.SearchInts(this.ts, timestamp-300+1)
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Hit(timestamp);
 * param_2 := obj.GetHits(timestamp);
 */