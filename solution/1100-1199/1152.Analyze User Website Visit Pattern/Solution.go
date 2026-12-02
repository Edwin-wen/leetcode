// ============================================================================
// 1152. 用户网站访问行为分析 - 方法一：哈希表 + 排序
// 【算法思路】
// 将所有访问记录按用户分组并按时间戳升序排序，得到每个用户的有序访问序列。
// 对每个访问次数 ≥ 3 的用户，三重循环枚举其所有有序三元组并用集合去重（同一用户对同一模式只计 1 分），最后汇总所有用户的模式得分，取分最高且字典序最小的模式。
// 【图示推演】
// 假设用户 joe 访问序列（按时间戳排序后）为 [home, about, career]：
//   1. 枚举三元组并去重 -> {(home, about, career)}
//   2. 累加到全局计数器 cnt[(home, about, career)] += 1
//   3. 遍历 cnt，按「得分降序、字典序升序」选出最优三元组。
// 【复杂度分析】
// 时间复杂度：O(n^3)，最坏情况下单用户访问 n 次需枚举 O(n^3) 个三元组；空间复杂度：O(n^3)。
// ============================================================================

func mostVisitedPattern(username []string, timestamp []int, website []string) []string {
	d := map[string][]pair{}
	for i, user := range username {
		ts := timestamp[i]
		site := website[i]
		// 按用户收集 (时间戳, 网站) 记录
		d[user] = append(d[user], pair{ts, site})
	}
	cnt := map[string]int{}
	for _, sites := range d {
		m := len(sites)
		s := map[string]bool{}
		if m > 2 {
			// 按时间戳升序排序该用户的访问序列
			sort.Slice(sites, func(i, j int) bool { return sites[i].ts < sites[j].ts })
			for i := 0; i < m-2; i++ {
				for j := i + 1; j < m-1; j++ {
					for k := j + 1; k < m; k++ {
						// 枚举三元组并用 map 去重，避免同用户重复计分
						s[sites[i].site+","+sites[j].site+","+sites[k].site] = true
					}
				}
			}
		}
		for t := range s {
			cnt[t]++
		}
	}
	mx, t := 0, ""
	for p, v := range cnt {
		// 按得分最高、字典序最小更新答案
		if mx < v || (mx == v && p < t) {
			mx = v
			t = p
		}
	}
	return strings.Split(t, ",")
}

type pair struct {
	ts   int
	site string
}