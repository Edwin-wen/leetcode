// ============================================================================
// 1577. 数的平方等于两数乘积的方法数 - 方法二：哈希表 + 枚举优化
//
// 【算法思路】
// 1. 仅用哈希表 cnt1、cnt2 统计两数组中每个单个元素的出现频次，将空间降至线性。
// 2. 枚举一侧元素 x 以及另一侧频次表中的 (y, v1)：若 y 整除 x^2，令 z = x^2 / y 并查得其频次 v2。
// 3. 若 y == z 则贡献 v1 * (v2 - 1)，否则贡献 v1 * v2；由于有序对 (j, k) 与 (k, j) 各计一次，最后除以 2 即可。
//
// 【图示推演】
// nums1 = [1, 1], nums2 = [1, 1, 1] -> cnt1={1:2}, cnt2={1:3}
// 类型 1: 每个 x=1 对应 y=1, z=1(v1=3, v2=3) -> 2 * (3 * 2) / 2 = 6
// 类型 2: 每个 x=1 对应 y=1, z=1(v1=2, v2=2) -> 3 * (2 * 1) / 2 = 3
// 总计: 6 + 3 = 9
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，其中 m、n 分别为两数组长度。
// - 空间复杂度：O(m + n)，哈希表仅存储单个元素的频次。
// ============================================================================

func numTriplets(nums1 []int, nums2 []int) int {
	cnt1 := count(nums1)
	cnt2 := count(nums2)
	return cal(cnt1, nums2) + cal(cnt2, nums1)
}

func count(nums []int) map[int]int {
	cnt := map[int]int{}
	for _, x := range nums {
		cnt[x]++
	}
	return cnt
}

func cal(cnt map[int]int, nums []int) (ans int) {
	for _, x := range nums {
		for y, v1 := range cnt {
			// 计算与 y 配对的另一因子 z = x^2 / y，并校验是否整除
			z := x * x / y
			if y*z == x*x {
				if v2, ok := cnt[z]; ok {
					// 若 y == z 不能选同一位置，可用个数减 1
					if y == z {
						v2--
					}
					ans += v1 * v2
				}
			}
		}
	}
	// 有序对 (j, k) 与 (k, j) 重复统计，除以 2 得无序对数
	ans /= 2
	return
}
