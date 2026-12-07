// ============================================================================
// 3709. 设计考试分数记录器 - 方法一：前缀和 + 二分查找
//
// 【算法思路】
// 1. record 调用按时间严格递增，因此可以用数组 times 顺序保存每次考试时间，并同步用前缀和数组 pre 保存前 i 次考试的总分（初始各放一个哨兵 0 以避免边界判断）。
// 2. 查询 totalScore(startTime, endTime) 时，在有序数组 times 上二分查找第一个 >= startTime 的下标减 1 作为左边界 l，第一个 >= endTime + 1 的下标减 1 作为右边界 r。
// 3. 区间 [startTime, endTime] 内的总分即为 pre[r] - pre[l]。
//
// 【图示推演】
// 示例: record(1, 98), record(5, 99)
//   times = [0, 1, 5], pre = [0, 98, 197]
//   totalScore(1, 3): l = lower_bound(1)-1 = 0, r = lower_bound(4)-1 = 1 -> pre[1]-pre[0] = 98
//   totalScore(2, 5): l = lower_bound(2)-1 = 1, r = lower_bound(6)-1 = 2 -> pre[2]-pre[1] = 99
//
// 【复杂度分析】
// 时间复杂度：record 为 O(1)，totalScore 为 O(log n)，其中 n 为已记录的考试次数。
// 空间复杂度：O(n)，用于存储时间数组与前缀和数组。
// ============================================================================

type ExamTracker struct {
	times []int
	pre   []int64
}

func Constructor() ExamTracker {
	// 初始化哨兵 0，简化区间前缀和相减
	return ExamTracker{[]int{0}, []int64{int64(0)}}
}

func (this *ExamTracker) Record(time int, score int) {
	this.times = append(this.times, time)
	// 追加新考试分数并维护前缀和
	this.pre = append(this.pre, this.pre[len(this.pre)-1]+int64(score))
}

func (this *ExamTracker) TotalScore(startTime int, endTime int) int64 {
	// 二分定位 [startTime, endTime] 对应的前缀和区间端点
	l := sort.SearchInts(this.times, startTime) - 1
	r := sort.SearchInts(this.times, endTime+1) - 1
	return this.pre[r] - this.pre[l]
}

/**
 * Your ExamTracker object will be instantiated and called as such:
 * obj := Constructor();
 * obj.Record(time,score);
 * param_2 := obj.TotalScore(startTime,endTime);
 */
