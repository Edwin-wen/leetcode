// ============================================================================
// 2251. 花期内花的数目 - 方法一：排序 + 二分查找
// 【算法思路】
// 在时刻 p 处于花期的花满足 start <= p <= end，其数量等于「在时刻 p 及之前已经开放的花数」减去「在时刻 p 之前已经凋谢的花数」。
// 将所有花的开放时间 start 与凋谢时间 end 分别提取并升序排序。
// 对每个人的到达时刻 p，用 upper_bound(start, p) 求出 start <= p 的数量，用 lower_bound(end, p) 求出 end < p 的数量，两者相减即为答案。
// 【图示推演】
// 以 flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11] 为例：
// start = [1, 3, 4, 9], end = [6, 7, 12, 13]
//   p=2:  upper(start,2)=1, lower(end,2)=0  -> 1 - 0 = 1
//   p=3:  upper(start,3)=2, lower(end,3)=0  -> 2 - 0 = 2
//   p=7:  upper(start,7)=3, lower(end,7)=1  -> 3 - 1 = 2
//   p=11: upper(start,11)=4, lower(end,11)=2 -> 4 - 2 = 2
// 返回 [1, 2, 2, 2]。
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n)，用于存储排序后的 start 和 end 数组。
// ============================================================================

func fullBloomFlowers(flowers [][]int, people []int) (ans []int) {
	n := len(flowers)
	start := make([]int, n)
	end := make([]int, n)
	for i, f := range flowers {
		start[i] = f[0]
		end[i] = f[1]
	}
	// 将开花时间 start 与凋谢时间 end 分别升序排序
	sort.Ints(start)
	sort.Ints(end)
	for _, p := range people {
		// SearchInts(start, p+1) 等价于统计 start <= p 的数量
		r := sort.SearchInts(start, p+1)
		// SearchInts(end, p) 统计 end < p 的数量，作差即答案
		l := sort.SearchInts(end, p)
		ans = append(ans, r-l)
	}
	return
}