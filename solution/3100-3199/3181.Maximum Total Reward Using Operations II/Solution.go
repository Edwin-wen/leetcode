// ============================================================================
// 3181. 执行操作可获得的最大总奖励 II - 方法一：动态规划 + 位运算
//
// 【算法思路】
// 与 3180 题规则一致但数据规模更大，使用二进制位图（bitset 或大整数）压缩布尔 DP 数组 f，第 i 位为 1 表示总奖励 i 可达。
// 先对 rewardValues 排序去重，初始 f = 1；遍历每个奖励值 v 时，仅总奖励小于 v 的状态可加上 v，对应位运算 f |= (f & ((1 << v) - 1)) << v。
// 遍历结束后，f 中最高位 1 的下标即为可获得的最大总奖励。
//
// 【图示推演】
// 以 rewardValues = [1, 6, 4, 3, 2] 为例，排序得 [1, 2, 3, 4, 6]：
//   初始: f = {0}
//   v=1 : 低 1 位 {0} 左移 1 -> f = {0, 1}
//   v=2 : 低 2 位 {0,1} 左移 2 -> f = {0, 1, 2, 3}
//   v=3 : 低 3 位 {0,1,2} 左移 3 -> f = {0, 1, 2, 3, 4, 5}
//   v=4 : 低 4 位 {0..3} 左移 4 -> f = {0..7}
//   v=6 : 低 6 位 {0..5} 左移 6 -> 最高可达 5 + 6 = 11
//
// 【复杂度分析】
// 时间复杂度：O(n * M / w)，空间复杂度：O(n + M / w)，其中 M = 2 * max(rewardValues)，w 为机器字长。
// ============================================================================

func maxTotalReward(rewardValues []int) int {
	slices.Sort(rewardValues)
	rewardValues = slices.Compact(rewardValues)
	one := big.NewInt(1)
	f := big.NewInt(1)
	p := new(big.Int)
	for _, v := range rewardValues {
		// 构造低 v 位全为 1 的掩码
		mask := p.Sub(p.Lsh(one, uint(v)), one)
		// 将 f 的低 v 位左移 v 位后按位或回 f
		f.Or(f, p.Lsh(p.And(f, mask), uint(v)))
	}
	return f.BitLen() - 1
}