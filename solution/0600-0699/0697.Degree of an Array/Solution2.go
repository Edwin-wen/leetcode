// ============================================================================
// 697. 数组的度 - 方法二：模块化子函数查找众数首末下标
//
// 【题目描述】
// 给定一个非空且只包含非负数的整数数组 nums，数组的 度 的定义是指数组里任一元素出现频数的最大值。
//
// 你的任务是在 nums 中找到与 nums 拥有相同大小的度的最短连续子数组，返回其长度。
//
// 示例 1：
//
// 输入：nums = [1,2,2,3,1]
// 输出：2
// 解释：
// 输入数组的度是 2 ，因为元素 1 和 2 的出现频数最大，均为 2 。
// 连续子数组里面拥有相同度的有如下所示：
// [1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
// 最短连续子数组 [2, 2] 的长度为 2 ，所以返回 2 。
//
// 示例 2：
//
// 输入：nums = [1,2,2,3,1,4,2]
// 输出：6
// 解释：
// 数组的度是 3 ，因为元素 2 重复出现 3 次。
// 所以 [2,2,3,1,4,2] 是最短子数组，因此返回 6 。
//
// 提示：
//
// - nums.length 在 1 到 50,000 范围内。
//
// - nums[i] 是一个在 0 到 49,999 范围内的整数。
//
// 【算法思路】
// 将求解过程拆分为独立子函数：先通过哈希表 numsMap 统计各元素频次并求出数组最大度 maxDegree；再调用 getMaxDegreeElem 收集所有出现次数等于 maxDegree 的众数列表。
// 随后针对每一个众数，分别从左向右调用 getStartIdx 找首次出现位置、从右向左调用 getEndIdx 找末次出现位置，计算 (end - start) + 1 并取最小值。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 3, 1]
// 1) numsMap = {1:2, 2:2, 3:1}, maxDegree = 2
// 2) degreeNums = [1, 2]
// 3) 对 1：start=0, end=4 -> 长度 5；对 2：start=1, end=2 -> 长度 2
// 4) 取最小长度 min(5, 2) = 2
//
// 【复杂度分析】
// - 时间复杂度：O(k * n)，其中 k 为频次等于 maxDegree 的众数个数，每个众数线性扫首末位置；当所有元素互异时 k = n，最坏退化为 O(n^2)。
// - 空间复杂度：O(n)，哈希表与众数列表最多占用 O(n) 空间。
// ============================================================================

func findShortestSubArray(nums []int) (ans int) {
	ans = 50000
	numsMap := make(map[int]int, len(nums))
	// 统计每个数字的出现次数
	for _, num := range nums {
		numsMap[num]++
	}
	var maxDegree int
	// 遍历哈希表求得数组的最大度 maxDegree
	for _, num := range numsMap {
		maxDegree = max(num, maxDegree)
	}
	// 提取所有频次等于 maxDegree 的众数
	degreeNums := getMaxDegreeElem(maxDegree, numsMap)
	for _, num := range degreeNums {
		f := findSubArray(num, nums)
		ans = min(ans, f)
	// 逐个众数计算其首末出现位置构成的最小子数组长度
	}
	return
}

func findSubArray(target int, nums []int) int {
	start := getStartIdx(target, nums)
	end := getEndIdx(target, nums)
	return (end - start) + 1
}

// 从左向右定位目标众数的首次出现下标
func getStartIdx(target int, nums []int) (start int) {
	for idx, num := range nums {
		if num == target {
			start = idx
			break
		}
	}
	return start
}

// 从右向左定位目标众数的末次出现下标
func getEndIdx(target int, nums []int) (end int) {
	for i := len(nums) - 1; i > 0; i-- {
		if nums[i] == target {
			end = i
			break
		}
	}
	return
}

func getMaxDegreeElem(maxDegree int, numsMap map[int]int) []int {
	var ans []int
	for key, value := range numsMap {
		if value == maxDegree {
			ans = append(ans, key)
		}
	}
	return ans
}