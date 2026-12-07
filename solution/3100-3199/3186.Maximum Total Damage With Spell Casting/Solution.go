// ============================================================================
// 3186. 施咒的最大总伤害 - 方法一：二分查找 + 记忆化搜索
//
// 【算法思路】
// 选定伤害值 x 后，所有相同值的咒语都可以一并选取，但不能再选 [x - 2, x + 2] 内的其他伤害值。
// 先对 power 升序排序，统计每个伤害值的出现次数 cnt[x]，并利用二分查找预计算每个位置 i 之后第一个严格大于 power[i] + 2 的下标 nxt[i]。
// 定义记忆化递归 dfs(i) 表示从下标 i 开始能获得的最大总伤害：不选当前值则跳过全部相同副本到 i + cnt[x]；选当前值则获得 x * cnt[x] 并跳到 nxt[i]，二者取较大值。
//
// 【图示推演】
// 以 power = [1, 1, 3, 4] 为例：
//   排序后: [1, 1, 3, 4], cnt={1:2, 3:1, 4:1}, nxt=[3, 3, 4, 4]
//   dfs(0): 跳过 1 -> dfs(2) = max(dfs(3)=4, 3+dfs(4)=3) = 4
//           选 1   -> 1*2 + dfs(nxt[0]=3) = 2 + 4 = 6
//   最终返回 max(4, 6) = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 power 的长度。
// ============================================================================

func maximumTotalDamage(power []int) int64 {
	n := len(power)
	sort.Ints(power)
	cnt := map[int]int{}
	nxt := make([]int, n)
	f := make([]int64, n)
	for i, x := range power {
		cnt[x]++
		// 二分查找第一个大于等于 x + 3 的位置即 nxt[i]
		nxt[i] = sort.SearchInts(power, x+3)
	}
	var dfs func(int) int64
	dfs = func(i int) int64 {
		if i >= n {
			return 0
		}
		if f[i] != 0 {
			return f[i]
		}
		// 跳过当前伤害值的全部副本
		a := dfs(i + cnt[power[i]])
		// 选取当前伤害值的全部副本并跳至 nxt[i]
		b := int64(power[i]*cnt[power[i]]) + dfs(nxt[i])
		f[i] = max(a, b)
		return f[i]
	}
	return dfs(0)
}
