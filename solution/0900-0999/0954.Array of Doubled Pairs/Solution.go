// ============================================================================
// 954. 二倍数对数组 - 方法一：哈希表 + 按绝对值排序
// 【题目描述】
// 给定一个长度为偶数的整数数组 arr，只有对 arr 进行重组后可以满足 “对于每个 0 <= i < len(arr) / 2，都有 arr[2 * i + 1] = 2 * arr[2 * i]” 时，返回 true；否则，返回 false。
//
// 示例 1：
//
// 输入：arr = [3,1,3,6]
// 输出：false
//
// 示例 2：
//
// 输入：arr = [2,1,2,6]
// 输出：false
//
// 示例 3：
//
// 输入：arr = [4,-2,2,-4]
// 输出：true
// 解释：可以用 [-2,-4] 和 [2,4] 这两组组成 [-2,-4,2,4] 或是 [2,4,-2,-4]
//
// 提示：
//
// - 0 <= arr.length <= 3 * 10^4
//
// - arr.length 是偶数
//
// - -10^5 <= arr[i] <= 10^5
//
// 【算法思路】
// 统计每个数的出现频次 freq。数字 0 只能与自身配对，若 freq[0] 为奇数则直接返回 false。
// 将所有不同的键按绝对值从小到大排序：对于当前绝对值最小的数 k，它无法作为更小绝对值数的 2 倍，只能与 2 * k 配对。若 freq[2 * k] < freq[k] 则无法配对返回 false；否则扣除 freq[2 * k] -= freq[k]，继续处理下一个键。
// 【图示推演】
// 例：arr = [4, -2, 2, -4]
// freq = {-2:1, 2:1, -4:1, 4:1}，按绝对值排序 keys = [-2, 2, -4, 4]
// k=-2：freq[-4]=1 >= 1 -> freq[-4]=0；k=2：freq[4]=1 >= 1 -> freq[4]=0
// k=-4, 4：剩余频次均为 0，全部配对成功，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对不同键排序。空间复杂度：O(n)，存储频次哈希表。
// ============================================================================

func canReorderDoubled(arr []int) bool {
	freq := make(map[int]int)
	for _, v := range arr {
		freq[v]++
	}
	// 0 的个数必须为偶数
	if freq[0]%2 != 0 {
		return false
	}
	var keys []int
	for k := range freq {
		keys = append(keys, k)
	}
	// 按绝对值升序排列去重后的键
	sort.Slice(keys, func(i, j int) bool {
		return abs(keys[i]) < abs(keys[j])
	})
	for _, k := range keys {
		// 检查 2*k 是否足够配对，并扣除已配对数量
		if freq[k*2] < freq[k] {
			return false
		}
		freq[k*2] -= freq[k]
	}
	return true
}

func abs(x int) int {
	if x < 0 {
		return -x
	}
	return x
}