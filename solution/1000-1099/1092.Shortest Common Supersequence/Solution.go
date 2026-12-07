// ============================================================================
// 1092. 最短公共超序列 - 方法一：动态规划 + 构造
//
// 【题目描述】
// 给你两个字符串 str1 和 str2，返回同时以 str1 和 str2 作为 子序列 的最短字符串。如果答案不止一个，则可以返回满足条件的 任意一个 答案。
//
// 如果从字符串 t 中删除一些字符（也可能不删除），可以得到字符串 s ，那么 s 就是 t 的一个子序列。
//
// 示例 1：
//
// 输入：str1 = "abac", str2 = "cab"
// 输出："cabac"
// 解释：
// str1 = "abac" 是 "cabac" 的一个子串，因为我们可以删去 "cabac" 的第一个 "c"得到 "abac"。
// str2 = "cab" 是 "cabac" 的一个子串，因为我们可以删去 "cabac" 末尾的 "ac" 得到 "cab"。
// 最终我们给出的答案是满足上述属性的最短字符串。
//
// 示例 2：
//
// 输入：str1 = "aaaaaaaa", str2 = "aaaaaaaa"
// 输出："aaaaaaaa"
//
// 提示：
//
// - 1 <= str1.length, str2.length <= 1000
//
// - str1 和 str2 都由小写英文字母组成。
//
// 【算法思路】
// 最短公共超序列的长度等于 |str1| + |str2| - LCS(str1, str2)，其中公共子序列只需保留一次，其余字符按相对顺序插入。
// 先用二维动态规划求出两串前缀的最长公共子序列长度表 f[i][j]，再从右下角 (m, n) 逆向回溯转移路径，收集字符后反转即可。
//
// 【图示推演】
// str1 = 「abac」(m=4), str2 = 「cab」(n=3), LCS = 「ab」(长度 2)
// 从 (i=4, j=3) 回溯：
//   (4,3) f[4][3]=2 == f[3][3] -> 取 str1[3]='c', i->3
//   (3,3) f[3][3]=2 == f[2][3] -> 取 str1[2]='a', i->2
//   (2,3) f[2][3]=2 != f[1][3], f[2][2] -> str1[1]==str2[2]='b', 取 'b', i->1, j->2
//   (1,2) str1[0]==str2[1]='a', 取 'a', i->0, j->1
//   (0,1) i==0 -> 取 str2[0]='c', j->0
// 逆序收集 「cabac」 反转后得 「cabac」
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为两字符串长度。
// ============================================================================

func shortestCommonSupersequence(str1 string, str2 string) string {
	m, n := len(str1), len(str2)
	f := make([][]int, m+1)
	for i := range f {
		f[i] = make([]int, n+1)
	}
	// 二维 DP 计算 str1 前 i 位与 str2 前 j 位的 LCS 长度
	for i := 1; i <= m; i++ {
		for j := 1; j <= n; j++ {
			if str1[i-1] == str2[j-1] {
				f[i][j] = f[i-1][j-1] + 1
			} else {
				f[i][j] = max(f[i-1][j], f[i][j-1])
			}
		}
	}
	ans := []byte{}
	i, j := m, n
	// 从右下角回溯状态表：某一串耗尽时直接补齐另一串剩余前缀
	for i > 0 || j > 0 {
		if i == 0 {
			j--
			ans = append(ans, str2[j])
		} else if j == 0 {
			i--
			ans = append(ans, str1[i])
		} else {
			// 根据 f[i][j] 来源决定消耗 str1[i-1]、str2[j-1] 或公共字符
			if f[i][j] == f[i-1][j] {
				i--
				ans = append(ans, str1[i])
			} else if f[i][j] == f[i][j-1] {
				j--
				ans = append(ans, str2[j])
			} else {
				i, j = i-1, j-1
				ans = append(ans, str1[i])
			}
		}
	}
	for i, j = 0, len(ans)-1; i < j; i, j = i+1, j-1 {
		ans[i], ans[j] = ans[j], ans[i]
	}
	return string(ans)
}