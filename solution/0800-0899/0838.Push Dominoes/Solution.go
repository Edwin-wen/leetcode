// ============================================================================
// 838. 推多米诺 - 方法一：多源 BFS
// 【算法思路】
// 将所有初始受力的骨牌（'L' 或 'R'）视为多源 BFS 的起点，初始受力时间 time[i] = 0，受力方向列表 force[i] = [dominoes[i]]，全部入队。
// 按时间层级出队扩展：只有当 force[i] 中恰好只有 1 个方向 f 时，骨牌 i 才会真正倒向 f，并尝试推动相邻骨牌 j（'L' 推 i-1，'R' 推 i+1）。
// 对于相邻骨牌 j：若 time[j] == -1 说明首次受力，记录 time[j] = time[i] + 1 并入队；若 time[j] == time[i] + 1 说明同一时刻收到来自另一侧的力，追加到 force[j] 中形成平衡（后续出队时因长度不为 1 而保持竖直 '.'）。
// 【图示推演】
// 以 dominoes = 「R.L」 为例：
//   t=0 初始入队: 0('R', t=0), 2('L', t=0)
//   弹出 0('R'): 推 1 -> time[1]=1, force[1]=['R'], 1 入队
//   弹出 2('L'): 推 1 -> time[1]==1 -> force[1]=['R','L']（两力对冲）
//   弹出 1: len(force[1])==2 != 1 -> 保持 '.'，最终返回 「R.L」。
// 【复杂度分析】
// 时间复杂度：O(n)，每张骨牌最多入队和出队一次。
// 空间复杂度：O(n)，用于队列、时间数组 time 和受力列表 force。
// ============================================================================

func pushDominoes(dominoes string) string {
	n := len(dominoes)
	q := []int{}
	time := make([]int, n)
	for i := range time {
		time[i] = -1
	}
	force := make([][]byte, n)
	for i, c := range dominoes {
		if c != '.' {
			// 将所有初始为 L/R 的骨牌加入多源 BFS 队列
			q = append(q, i)
			time[i] = 0
			force[i] = append(force[i], byte(c))
		}
	}

	ans := bytes.Repeat([]byte{'.'}, n)
	for len(q) > 0 {
		i := q[0]
		q = q[1:]
		// 同一时刻受两个相反方向力时保持平衡，不再继续推动
		if len(force[i]) > 1 {
			continue
		}
		f := force[i][0]
		ans[i] = f
		j := i - 1
		if f == 'R' {
			j = i + 1
		}
		if 0 <= j && j < n {
			t := time[i]
			if time[j] == -1 {
				q = append(q, j)
				time[j] = t + 1
				force[j] = append(force[j], f)
			// 若相邻骨牌在同一时刻已受过另一股力，追加形成对冲
			} else if time[j] == t+1 {
				force[j] = append(force[j], f)
			}
		}
	}
	return string(ans)
}