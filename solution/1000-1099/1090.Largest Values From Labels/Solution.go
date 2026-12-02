// ============================================================================
// 1090. 受标签影响的最大值 - 方法一：贪心 + 排序 + 哈希表
//
// 【算法思路】
// 要使选出子集的值之和最大，在满足总数不超过 numWanted 且同一标签最多选 useLimit 次的前提下，应贪心地优先选择数值大的元素。
// 将 (value, label) 配对后按 value 降序排列，顺序遍历并使用哈希表记录各标签已选次数，未达上限则选入，选满 numWanted 个即停止。
//
// 【图示推演】
// values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
// 按值降序：(5,1), (4,1), (3,2), (2,2), (1,3)
//   选 (5,1) -> cnt[1]=1 <= 1, num=1, ans=5
//   跳 (4,1) -> cnt[1]=1 已达上限
//   选 (3,2) -> cnt[2]=1 <= 1, num=2, ans=8
//   跳 (2,2) -> cnt[2]=1 已达上限
//   选 (1,3) -> cnt[3]=1 <= 1, num=3, ans=9 (达 numWanted 结束)
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为元素数量。
// ============================================================================

func largestValsFromLabels(values []int, labels []int, numWanted int, useLimit int) (ans int) {
	n := len(values)
	pairs := make([][2]int, n)
	for i := 0; i < n; i++ {
		pairs[i] = [2]int{values[i], labels[i]}
	}
	// 按元素值降序排序，优先考虑价值最高的项
	sort.Slice(pairs, func(i, j int) bool { return pairs[i][0] > pairs[j][0] })
	cnt := map[int]int{}
	// 遍历排序后的项，已选数量达到 numWanted 时提前结束
	for i, num := 0, 0; i < n && num < numWanted; i++ {
		v, l := pairs[i][0], pairs[i][1]
		// 检查当前标签配额是否未达上限 useLimit
		if cnt[l] < useLimit {
			cnt[l]++
			num++
			ans += v
		}
	}
	return
}