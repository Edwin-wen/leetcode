// ============================================================================
// 374. 猜数字大小 - 方法一：二分查找（Go sort.Search）
//
// 【算法思路】
// 目标数字位于 [1, n] 中，利用标准库 sort.Search(n, f) 在 [0, n) 范围查找首个使 f(i) 为 true 的最小下标。
// 将 i 映射为 i + 1（即范围 [1, n]），条件 f(i) 设为 guess(i + 1) <= 0，
// 返回的 0-based 最小下标加 1 即为满足 guess(x) <= 0 的首个整数 pick。
//
// 【图示推演】
// 示例 n = 10, pick = 6，检查 i in [0..9] 对应的 guess(i+1) <= 0：
//   i=0..4 (数 1..5): guess > 0 -> false
//   i=5..9 (数 6..10): guess <= 0 -> true
//   sort.Search 返回首个 true 的下标 i = 5，最终返回 5 + 1 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(log n)；空间复杂度：O(1)。
// ============================================================================

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * func guess(num int) int;
 */

func guessNumber(n int) int {
	// sort.Search 在 [0, n) 查找首个满足 guess(i+1) <= 0 的 0-based 下标，加 1 得答案
	return sort.Search(n, func(i int) bool {
		// 将 0-based 索引转为题目要求的 1-based 猜数范围 [1, n]
		i++
		// 当 guess(i) <= 0 时说明真实值 <= i，满足二分上界收缩条件
		return guess(i) <= 0
	}) + 1
}