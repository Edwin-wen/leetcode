// ============================================================================
// 1560. 圆形赛道上经过次数最多的扇区 - 方法一：考虑开始、结束的位置关系
// 【算法思路】
// 1. 马拉松沿逆时针方向连续经过若干完整圈，每一完整圈对所有 1..n 扇区的经过次数贡献相同。
// 2. 决定经过次数最多扇区的，只有起点 rounds[0] 到终点 rounds[m] 之间多走的那一段。
// 3. 若 rounds[0] <= rounds[m]，答案为 [rounds[0], rounds[m]]；否则跨过 n，按升序返回 [1, rounds[m]] 并 [rounds[0], n]。
// 【图示推演】
// 以 n = 4, rounds = [1, 3, 1, 2] 为例：
//   轨迹：1->2->3->4->1->2（完整 1 圈 + 多走 1->2）
//   起点 rounds[0]=1 <= 终点 rounds[3]=2
//   直接输出闭区间 [1, 2]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)（不计返回结果数组）。
// ============================================================================

func mostVisited(n int, rounds []int) []int {
	m := len(rounds) - 1
	var ans []int
	// 未跨过扇区 n，直接取 [rounds[0], rounds[m]]
	if rounds[0] <= rounds[m] {
		for i := rounds[0]; i <= rounds[m]; i++ {
			ans = append(ans, i)
		}
	} else {
		// 跨过扇区 n，先加入 [1, rounds[m]] 保持升序
		for i := 1; i <= rounds[m]; i++ {
			ans = append(ans, i)
		}
		// 再加入 [rounds[0], n]
		for i := rounds[0]; i <= n; i++ {
			ans = append(ans, i)
		}
	}
	return ans
}