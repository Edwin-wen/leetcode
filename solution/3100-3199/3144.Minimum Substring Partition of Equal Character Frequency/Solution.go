// ============================================================================
// 3144. 分割字符频率相等的最少子字符串 - 方法一：记忆化搜索 + 哈希表
//
// 【算法思路】
// 定义 dfs(i) 表示将后缀 s[i..n-1] 分割成平衡子字符串的最少段数。边界为 i >= n 时返回 0。
// 在 dfs(i) 中向右枚举右端点 j，用 cnt 记录 s[i..j] 中每个字符的出现次数，用 freq 记录「每种出现次数」各有几个字符。当 freq 的大小恰好为 1 时，说明所有已出现字符频次相等，s[i..j] 为平衡子串，可用 1 + dfs(j+1) 更新答案。
//
// 【图示推演】
// 示例：s = 「fabccddg」
//   dfs(0): 尝试平衡前缀 「f」, 「fa」, 「fab」 (freq={1:3}, 平衡) -> 1 + dfs(3)
//   dfs(3): 尝试 「ccdd」 (freq={2:2}, 平衡) -> 1 + dfs(7)
//   dfs(7): 「g」 (freq={1:1}, 平衡) -> 1 + dfs(8) = 1
//   回溯得最少分割数 = 1 + 1 + 1 = 3（如 「fab」|「ccdd」|「g」）
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，共 n 个状态，每个状态向右扩展 O(n) 次，单步更新哈希表 O(1)。
// 空间复杂度：O(n * |Σ|)，记忆化数组与递归栈每层维护字符计数，|Σ| = 26。
// ============================================================================

func minimumSubstringsInPartition(s string) int {
	n := len(s)
	f := make([]int, n)
	for i := range f {
		f[i] = -1
	}
	var dfs func(int) int
	dfs = func(i int) int {
		if i >= n {
			return 0
		}
		// 若状态已计算则直接返回缓存结果
		if f[i] != -1 {
			return f[i]
		}
		cnt := [26]int{}
		freq := map[int]int{}
		f[i] = n - i
		for j := i; j < n; j++ {
			k := int(s[j] - 'a')
			// 字符频次变化，先从 freq 中移除旧频次计数
			if cnt[k] > 0 {
				freq[cnt[k]]--
				if freq[cnt[k]] == 0 {
					delete(freq, cnt[k])
				}
			}
			cnt[k]++
			freq[cnt[k]]++
			// 所有字符出现次数相同，用 1 + dfs(j+1) 更新最少段数
			if len(freq) == 1 {
				f[i] = min(f[i], 1+dfs(j+1))
			}
		}
		return f[i]
	}
	return dfs(0)
}
