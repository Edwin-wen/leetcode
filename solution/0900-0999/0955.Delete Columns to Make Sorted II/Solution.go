// ============================================================================
// 955. 删列造序 II - 方法一：贪心
// 【算法思路】
// 字典序由从左到右第一个不同字符决定。维护布尔数组 st[i]，表示相邻字符串 strs[i] 与 strs[i+1] 是否已经通过前面的保留列确定了严格递增关系（strs[i] < strs[i+1]）。
// 从左到右扫描每一列 j：若存在某对尚未确定关系的相邻行（!st[i]）在当前列出现逆序（strs[i][j] > strs[i+1][j]），则该列必须删除（ans++）；否则保留该列，并将所有在本列严格递增且未确定的相邻对标记为 st[i] = true。
// 【图示推演】
// 例：strs = [「ca」, 「bb」, 「ac」]，初始 st = [false, false]
// 列 0：c > b 逆序且 !st[0] -> 必须删除列 0（ans = 1），st 不变
// 列 1：a < b 且 b < c，无逆序 -> 保留列 1，更新 st = [true, true]
// 遍历结束，返回 ans = 1。
// 【复杂度分析】
// 时间复杂度：O(n * m)，n 为行数、m 为列数。空间复杂度：O(n)，存储状态数组 st。
// ============================================================================

func minDeletionSize(strs []string) int {
	n := len(strs)
	m := len(strs[0])
	// st[i] 记录第 i 对相邻字符串是否已分出大小
	st := make([]bool, n-1)
	ans := 0
	for j := 0; j < m; j++ {
		mustDel := false
		for i := 0; i < n-1; i++ {
			// 若未确定的相邻行在本列逆序，则必须删除该列
			if !st[i] && strs[i][j] > strs[i+1][j] {
				mustDel = true
				break
			}
		}
		if mustDel {
			ans++
		} else {
			for i := 0; i < n-1; i++ {
				// 保留该列，更新本列严格递增的相邻对状态
				if !st[i] && strs[i][j] < strs[i+1][j] {
					st[i] = true
				}
			}
		}
	}
	return ans
}
