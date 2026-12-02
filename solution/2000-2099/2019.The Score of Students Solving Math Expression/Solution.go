// ============================================================================
// 2019. 解出数学表达式的学生分数 - 方法一：区间动态规划
//
// 【算法思路】
// 先按标准「先乘后加」优先级用 cal(s) 算出表达式的唯一正确答案 x。
// 表达式含 m = (n + 1) / 2 个数字，用区间 DP 集合 f[i][j] 记录第 i 到第 j 个数字按任意运算顺序可能得到的所有不超过 1000 的结果（题目保证学生答案不超过 1000，且运算符只有 + 与 *，中间结果单调不减故可剪枝）。
// 枚举分割点 k 合并 f[i][k] 与 f[k + 1][j] 后，统计 answers 频次：等于 x 每人得 5 分，否则若在 f[0][m - 1] 中每人得 2 分。
//
// 【图示推演】
// 以 s = 「7+3*1*2」, answers = [20, 13, 42] 为例：
//   正确计算 cal(s)：7 + (3*1*2) = 13
//   区间 DP 合并 f[0][3]：{13, 20}（如 (7+3)*1*2 = 20）
//   打分：13 得 5 分，20 得 2 分，42 得 0 分  ==> 总分 7
//
// 【复杂度分析】
// 时间复杂度：O(m^3 * M^2)，其中 m <= 16 为数字个数，M <= 1000 为值域剪枝上限。
// 空间复杂度：O(m^2 * M)。
// ============================================================================

func scoreOfStudents(s string, answers []int) int {
	n := len(s)
	x := cal(s)
	m := (n + 1) >> 1
	f := make([][]map[int]bool, m)
	for i := range f {
		f[i] = make([]map[int]bool, m)
		for j := range f[i] {
			f[i][j] = make(map[int]bool)
		}
		// 初始化长度为 1 的区间集合为对应数字本身
		f[i][i][int(s[i<<1]-'0')] = true
	}
	for i := m - 1; i >= 0; i-- {
		for j := i; j < m; j++ {
			for k := i; k < j; k++ {
				for l := range f[i][k] {
					for r := range f[k+1][j] {
						// 取出分界运算符 op，合并左右子区间并过滤超过 1000 的结果
						op := s[k<<1|1]
						if op == '+' && l+r <= 1000 {
							f[i][j][l+r] = true
						} else if op == '*' && l*r <= 1000 {
							f[i][j][l*r] = true
						}
					}
				}
			}
		}
	}
	cnt := [1001]int{}
	for _, v := range answers {
		cnt[v]++
	}
	ans := cnt[x] * 5
	for k, v := range cnt {
		// 统计落在可能结果集但非正确答案的学生，每人加 2 分
		if k != x && f[0][m-1][k] {
			ans += v << 1
		}
	}
	return ans
}

func cal(s string) int {
	res, pre := 0, int(s[0]-'0')
	for i := 1; i < len(s); i += 2 {
		cur := int(s[i+1] - '0')
		// 按先乘后加规则计算表达式的精确结果
		if s[i] == '+' {
			res += pre
			pre = cur
		} else {
			pre *= cur
		}
	}
	res += pre
	return res
}