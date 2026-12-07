// ============================================================================
// 943. 最短超级串 - 方法一：状态压缩 + 动态规划
// 【题目描述】
// 给定一个字符串数组 words，找到以 words 中每个字符串作为子字符串的最短字符串。如果有多个有效最短字符串满足题目条件，返回其中 任意一个 即可。
//
// 我们可以假设 words 中没有字符串是 words 中另一个字符串的子字符串。
//
// 示例 1：
//
// 输入：words = ["alex","loves","leetcode"]
// 输出："alexlovesleetcode"
// 解释："alex"，"loves"，"leetcode" 的所有排列都会被接受。
//
// 示例 2：
//
// 输入：words = ["catg","ctaagt","gcta","ttca","atgcatc"]
// 输出："gctaagttcatgcatc"
//
// 提示：
//
// - 1
//
// - 1
//
// - words[i] 由小写英文字母组成
//
// - words 中的所有字符串 互不相同
//
// 【算法思路】
// 使拼接后的超级串最短等价于使相邻单词的重叠长度总和最大。由于单词数 n <= 12，先预处理 g[i][j] 表示 words[i] 的后缀与 words[j] 的前缀的最大重叠长度。
// 用二进制状态 i 表示已选单词集合，定义 dp[i][j] 为已选集合为 i 且最后一个单词为 words[j] 时的最大总重叠长度，同时用 p[i][j] 记录前驱单词下标。转移方程为 dp[i][j] = max(dp[i ^ (1 << j)][k] + g[k][j])。最后从全集状态最大值出发沿 p 逆推路径，补齐重叠为 0 而未串入的剩余单词并拼接。
// 【图示推演】
// 例：words = [「catg」, 「gcta」, 「ctaagt」]
// 预处理重叠：g[0][1]=1(「g」)，g[1][2]=3(「cta」)
// 状压 DP：选集合 {0,1,2} 止于 2，前驱链 0 -> 1 -> 2，总重叠 1+3=4
// 按路径拼接：「catg」 + 「cta」(去重1) + 「agt」(去重3) = 「catgctaagt」。
// 【复杂度分析】
// 时间复杂度：O(n^2 * L + 2^n * n^2)，其中 L 为单词最大长度。空间复杂度：O(2^n * n)。
// ============================================================================

func shortestSuperstring(words []string) string {
	n := len(words)
	g := make([][]int, n)
	for i, a := range words {
		g[i] = make([]int, n)
		for j, b := range words {
			if i != j {
				for k := min(len(a), len(b)); k > 0; k-- {
					// 计算 words[i] 接 words[j] 的最大前后缀重叠长度
					if a[len(a)-k:] == b[:k] {
						g[i][j] = k
						break
					}
				}
			}
		}
	}
	dp := make([][]int, 1<<n)
	p := make([][]int, 1<<n)
	for i := 0; i < 1<<n; i++ {
		dp[i] = make([]int, n)
		p[i] = make([]int, n)
		for j := 0; j < n; j++ {
			p[i][j] = -1
			if ((i >> j) & 1) == 1 {
				// pi 为不包含单词 j 的前驱集合状态
				pi := i ^ (1 << j)
				for k := 0; k < n; k++ {
					if ((pi >> k) & 1) == 1 {
						// 状态转移：累加前驱重叠与 g[k][j]
						v := dp[pi][k] + g[k][j]
						if v > dp[i][j] {
							dp[i][j] = v
							p[i][j] = k
						}
					}
				}
			}
		}
	}
	j := 0
	for i := 0; i < n; i++ {
		if dp[(1<<n)-1][i] > dp[(1<<n)-1][j] {
			j = i
		}
	}
	arr := []int{j}
	vis := make([]bool, n)
	vis[j] = true
	for i := (1 << n) - 1; p[i][j] != -1; {
		k := i
		// 逆向回溯前驱数组 p 还原单词顺序
		i ^= (1 << j)
		j = p[k][j]
		arr = append(arr, j)
		vis[j] = true
	}
	for i := 0; i < n; i++ {
		if !vis[i] {
			arr = append(arr, i)
		}
	}
	ans := &strings.Builder{}
	ans.WriteString(words[arr[n-1]])
	for i := n - 2; i >= 0; i-- {
		// 倒序遍历 arr 拼接非重叠后缀
		k := g[arr[i+1]][arr[i]]
		ans.WriteString(words[arr[i]][k:])
	}
	return ans.String()
}