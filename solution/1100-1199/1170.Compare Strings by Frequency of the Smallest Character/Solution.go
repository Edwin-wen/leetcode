// ============================================================================
// 1170. 比较字符串最小字母出现频次 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 定义函数 f(s)：用长度为 26 的计数数组统计各小写字母频次，从 「a」 到 「z」 找到第一个非零计数即为最小字母频次。
// 先计算 words 中所有单词的 f(w) 存入数组 nums 并升序排序；随后对每个查询 q 计算 x = f(q)。
// 在有序数组 nums 中二分查找第一个严格大于 x 的位置 l（即 upper_bound），则右侧元素数量 n - l 即为满足 f(q) < f(w) 的词数。
//
// 【图示推演】
// queries = [「bbb」, 「cc」], words = [「a」, 「aa」, 「aaa」, 「aaaa」]
// f(words) = [1, 2, 3, 4] -> 排序后 nums = [1, 2, 3, 4], n = 4
// q=「bbb」: x=f(「bbb」)=3 -> upper_bound(3) 下标 l=3 -> 4 - 3 = 1
// q=「cc」 : x=f(「cc」)=2  -> upper_bound(2) 下标 l=2 -> 4 - 2 = 2
// 最终返回 [1, 2]
//
// 【复杂度分析】
// 时间复杂度 O((n + q) * M + n log n + q log n)，M 为字符串最大长度；空间复杂度 O(n)。
// ============================================================================

func numSmallerByFrequency(queries []string, words []string) (ans []int) {
	// 辅助函数 f 计算字符串中最小字母的出现频次
	f := func(s string) int {
		cnt := [26]int{}
		for _, c := range s {
			cnt[c-'a']++
		}
		for _, x := range cnt {
			if x > 0 {
				return x
			}
		}
		return 0
	}
	n := len(words)
	nums := make([]int, n)
	for i, w := range words {
		nums[i] = f(w)
	}
	// 对 words 的频次数组升序排序以支持二分查找
	sort.Ints(nums)
	for _, q := range queries {
		x := f(q)
		// SearchInts(nums, x+1) 等价于查找首个严格大于 x 的下标
		ans = append(ans, n-sort.SearchInts(nums, x+1))
	}
	return
}