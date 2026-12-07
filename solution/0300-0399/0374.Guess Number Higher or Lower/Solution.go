// ============================================================================
// 374. 猜数字大小 - 方法一：二分查找（Go sort.Search）
//
// 【题目描述】
// 我们正在玩猜数字游戏。猜数字游戏的规则如下：
//
// 我会从 1 到 n 随机选择一个数字。 请你猜选出的是哪个数字。（我选的数字在整个游戏中保持不变）。
//
// 如果你猜错了，我会告诉你，我选出的数字比你猜测的数字大了还是小了。
//
// 你可以通过调用一个预先定义好的接口 int guess(int num) 来获取猜测结果，返回值一共有三种可能的情况：
//
// - -1：你猜的数字比我选出的数字大 （即 num > pick）。
//
// - 1：你猜的数字比我选出的数字小 （即 num < pick）。
//
// - 0：你猜的数字与我选出的数字相等。（即 num == pick）。
//
// 返回我选出的数字。
//
// 示例 1：
//
// 输入：n = 10, pick = 6
// 输出：6
//
// 示例 2：
//
// 输入：n = 1, pick = 1
// 输出：1
//
// 示例 3：
//
// 输入：n = 2, pick = 1
// 输出：1
//
// 提示：
//
// - 1 <= n <= 2^31 - 1
//
// - 1 <= pick <= n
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