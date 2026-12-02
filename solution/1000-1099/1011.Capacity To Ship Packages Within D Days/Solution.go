// ============================================================================
// 1011. 在 D 天内送达包裹的能力 - 方法一：二分查找
//
// 【算法思路】
// 船的最低运载能力至少要装下最重的单个包裹 max(weights)，至多一次装完所有包裹 sum(weights)。
// 运载能力越大，按顺序装运所需的天数越少，具备单调性，因此可在 [max(weights), sum(weights)] 区间内二分查找最小可行能力。
// 判定函数 check(mx) 贪心按顺序装船：累加当前船载重，若超过 mx 则开启新的一天并将当前包裹放至下一天，最终判断所需天数是否不超过 days。
//
// 【图示推演】
// 以 weights = [1,2,3,4,5,6,7,8,9,10], days = 5 为例：
// 下界 left = max = 10，上界 right = sum = 55
// mid = 32 -> 2 天 <= 5 -> 收缩右边界 right = 32
// mid = 21 -> 3 天 <= 5 -> 收缩右边界 right = 21
// mid = 15 -> [1..5][6,7][8][9][10] 共 5 天 <= 5 -> right = 15
// mid = 14 -> 需 6 天 > 5 -> left = 15，最终收敛于 15。
//
// 【复杂度分析】
// 时间复杂度：O(n log(sum(weights)))，每次二分判定需 O(n) 顺序扫描包裹。
// 空间复杂度：O(1)，仅使用常数额外空间。
//
// 【语言实现说明】
// Go 版本利用标准库 sort.Search 在偏移区间 [0, right) 上二分查找首个使运力 left+mx 可行的偏移量。
// ============================================================================

func shipWithinDays(weights []int, days int) int {
	// 统计单件最大重量 left 与总重量 right
	var left, right int
	for _, w := range weights {
		if left < w {
			left = w
		}
		right += w
	}
	// 用 sort.Search 找最小偏移量，使运载能力 left + mx 可在 days 天内完成
	return left + sort.Search(right, func(mx int) bool {
		mx += left
		ws, cnt := 0, 1
		for _, w := range weights {
			ws += w
			// 当前天累计超重时，将包裹 w 放入新的一天并累加天数
			if ws > mx {
				ws = w
				cnt++
			}
		}
		return cnt <= days
	})
}