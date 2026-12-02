// ============================================================================
// 1125. 最小的必要团队 - 方法一：状态压缩动态规划
// 【算法思路】
// 需求技能数 m <= 16，可用 m 位二进制掩码表示技能集合；将每个人掌握的技能压缩为整数 p[j]。
// 定义 f[i] 为覆盖技能集合 i 所需的最少人数（初值 f[0]=0，其余为 inf），并用 g[i] 记录转移到状态 i 时最后加入的人员编号、h[i] 记录转移前的上一个状态。
// 枚举可达状态 i 与每个人 j，若 f[i] + 1 < f[i | p[j]] 则更新 f、g、h；最后从全集 (1 << m) - 1 沿 h[i] 回溯收集 g[i] 即可还原最小团队。
// 【图示推演】
// 示例：req_skills = [java(0), nodejs(1), reactjs(2)], m = 3
// 人员掩码：p[0]=001, p[1]=010, p[2]=110
// f[000]=0 -> 加人0得 f[001]=1 (g=0, h=000)
//          -> 加人2得 f[110]=1 (g=2, h=000)
// f[001]=1 -> 加人2得 f[111]=2 (g=2, h=001)
// 回溯 i=111 -> 取 g[111]=2, i=001 -> 取 g[001]=0, i=000 -> 团队 [2, 0]
// 【复杂度分析】
// 时间复杂度：O(2^m * n)，其中 m 为技能数，n 为候选人数。
// 空间复杂度：O(2^m)，用于存储 DP 数组 f、g、h。
// ============================================================================

func smallestSufficientTeam(req_skills []string, people [][]string) (ans []int) {
	d := map[string]int{}
	for i, s := range req_skills {
		d[s] = i
	}
	m, n := len(req_skills), len(people)
	p := make([]int, n)
	for i, ss := range people {
		for _, s := range ss {
			// 将每人掌握的技能压缩为位掩码 p[i]
			p[i] |= 1 << d[s]
		}
	}
	const inf = 1 << 30
	f := make([]int, 1<<m)
	g := make([]int, 1<<m)
	h := make([]int, 1<<m)
	for i := range f {
		f[i] = inf
	}
	f[0] = 0
	for i := range f {
		if f[i] == inf {
			continue
		}
		for j := 0; j < n; j++ {
			// 状态转移：若加入第 j 人能使新状态人数更少则更新
			if f[i]+1 < f[i|p[j]] {
				f[i|p[j]] = f[i] + 1
				// 记录转移来源：新增人员 g 与上一状态 h
				g[i|p[j]] = j
				h[i|p[j]] = i
			}
		}
	}
	// 从全集掩码反向回溯得到最小必要团队
	for i := 1<<m - 1; i != 0; i = h[i] {
		ans = append(ans, g[i])
	}
	return
}