// ============================================================================
// 756. 金字塔转换矩阵 - 方法一：记忆化搜索
// 【算法思路】
// 将 allowed 中的所有三元组预处理为映射关系：任意相邻两块 (a, b) 对应其上方可放置的候选字符集合。从底层 bottom 开始自底向上递归构建上一层，当当前层长度缩减至 1 时说明成功到达金字塔顶，返回 true。
// 由于不同构建路径可能生成相同的中间层字符串或中间构造状态，使用记忆化哈希表缓存已搜索过的状态结果，避免重复递归同一子问题。
// 【图示推演】
// 以 bottom = 「BCD」, allowed = [「BCC」, 「CDE」, 「CEA」, 「FFF」] 为例：
//   底层 「BCD」：相邻对 (B,C)->{C}, (C,D)->{E}，生成下一层 「CE」
//   二层 「CE」 ：相邻对 (C,E)->{A}，生成顶层 「A」
//   顶层 「A」 长度为 1，递归返回 true。
// 【复杂度分析】
// 时间复杂度：O(A^n)，其中 A <= 7 为字符集大小，n 为 bottom 长度（n <= 6），记忆化剪枝后实际状态远少于上界。
// 空间复杂度：O(A^n)，用于存储记忆化缓存与递归调用栈。
//
// 【语言实现说明】
// 使用 7x7 位掩码数组 d[a][b] 存储候选字符，dfs(s, t) 逐位回溯构造上一层 t 并以 「s.t」 记忆化。
// ============================================================================

func pyramidTransition(bottom string, allowed []string) bool {
	d := make([][]int, 7)
	for i := 0; i < 7; i++ {
		d[i] = make([]int, 7)
	}

	for _, s := range allowed {
		a := int(s[0] - 'A')
		b := int(s[1] - 'A')
		c := int(s[2] - 'A')
		// 将合法顶部字符压缩存入位掩码 d[a][b]
		d[a][b] |= 1 << c
	}

	f := make(map[string]bool)

	var dfs func(s string, t []byte) bool
	dfs = func(s string, t []byte) bool {
		if len(s) == 1 {
			return true
		}
		// 上一层构造完毕，切换到新的一层继续递归
		if len(t)+1 == len(s) {
			return dfs(string(t), []byte{})
		}

		// 拼接当前层与已构造前缀作为记忆化缓存键
		key := s + "." + string(t)
		if v, ok := f[key]; ok {
			return v
		}

		i := len(t)
		a := int(s[i] - 'A')
		b := int(s[i+1] - 'A')
		cs := d[a][b]

		for c := 0; c < 7; c++ {
			// 遍历所有允许放在 (a, b) 上方的候选字符并回溯
			if (cs>>c)&1 == 1 {
				t = append(t, byte('A'+c))
				if dfs(s, t) {
					f[key] = true
					return true
				}
				t = t[:len(t)-1]
			}
		}

		f[key] = false
		return false
	}

	return dfs(bottom, []byte{})
}
