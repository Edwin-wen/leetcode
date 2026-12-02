// ============================================================================
// 1728. 猫和老鼠 II - 方法一：逆向拓扑排序（博弈论状态图）
//
// 【算法思路】
// 将二维网格展平为一维编号 v = i * n + j，分别预处理老鼠和猫从每个合法格子可一步跳达的邻接表 gMouse 与 gCat。
// 定义博弈状态 (m, c, t)：老鼠在 m、猫在 c、当前轮到 t 移动（0 表示鼠，1 表示猫）；ans[m][c][t] 为 1 表示鼠胜，2 表示猫胜，0 表示未决；degree[m][c][t] 记录该状态的合法后继状态数。
// 从所有已知终局（鼠先到食物、猫先到食物、猫鼠同格）入队出发做逆向拓扑排序：若前驱状态的行动方与当前胜方一致，则前驱状态立即必胜；否则将前驱状态出度减 1，若出度归零说明所有走法皆导致对方胜，故前驱状态必败。
//
// 【图示推演】
// 终局初始化（入队）：
//   (food, i, 1) -> ans=1（鼠刚跳到食物，鼠胜）
//   (i, food, 0) -> ans=2（猫刚跳到食物，猫胜）
//   (i, i, 0/1)  -> ans=2（猫鼠同格，猫胜）
// 逆推前驱 (pm, pc, pt) <- (m, c, t)（胜方 res）：
//   若 pt == res - 1：行动方可主动走到必胜态 -> ans[pm][pc][pt] = res 入队
//   否则：degree[pm][pc][pt]--，归 0 时说明无路可逃 -> ans[pm][pc][pt] = res 入队
// 最终判断初始态 ans[mouseStart][catStart][0] == 1
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * (m + n))，状态总数为 2 * (m*n)^2，每个状态最多沿四个方向扩展 O(m + n) 条边。
// - 空间复杂度：O(m^2 * n^2)，用于存储 degree、ans 状态表及拓扑队列。
// ============================================================================

func canMouseWin(grid []string, catJump int, mouseJump int) bool {
	m, n := len(grid), len(grid[0])
	catStart, mouseStart, food := 0, 0, 0
	dirs := []int{-1, 0, 1, 0, -1}
	gMouse := make([][]int, m*n)
	gCat := make([][]int, m*n)

	for i := 0; i < m; i++ {
		for j := 0; j < n; j++ {
			c := grid[i][j]
			if c == '#' {
				continue
			}
			v := i*n + j
			if c == 'C' {
				catStart = v
			} else if c == 'M' {
				mouseStart = v
			} else if c == 'F' {
				food = v
			}
			for d := 0; d < 4; d++ {
				a, b := dirs[d], dirs[d+1]
				// 沿四个方向预处理老鼠与猫的可达邻接表
				for k := 0; k <= mouseJump; k++ {
					x, y := i+k*a, j+k*b
					if !(0 <= x && x < m && 0 <= y && y < n && grid[x][y] != '#') {
						break
					}
					gMouse[v] = append(gMouse[v], x*n+y)
				}
				for k := 0; k <= catJump; k++ {
					x, y := i+k*a, j+k*b
					if !(0 <= x && x < m && 0 <= y && y < n && grid[x][y] != '#') {
						break
					}
					gCat[v] = append(gCat[v], x*n+y)
				}
			}
		}
	}
	return calc(gMouse, gCat, mouseStart, catStart, food) == 1
}

func calc(gMouse, gCat [][]int, mouseStart, catStart, hole int) int {
	n := len(gMouse)
	degree := make([][][]int, n)
	ans := make([][][]int, n)
	for i := 0; i < n; i++ {
		degree[i] = make([][]int, n)
		ans[i] = make([][]int, n)
		for j := 0; j < n; j++ {
			degree[i][j] = make([]int, 2)
			ans[i][j] = make([]int, 2)
			degree[i][j][0] = len(gMouse[i])
			degree[i][j][1] = len(gCat[j])
		}
	}

	q := list.New()
	for i := 0; i < n; i++ {
		// 初始化所有已知终局状态并加入拓扑队列
		ans[hole][i][1] = 1
		ans[i][hole][0] = 2
		ans[i][i][1] = 2
		ans[i][i][0] = 2
		q.PushBack([]int{hole, i, 1})
		q.PushBack([]int{i, hole, 0})
		q.PushBack([]int{i, i, 0})
		q.PushBack([]int{i, i, 1})
	}

	for q.Len() > 0 {
		front := q.Front()
		q.Remove(front)
		state := front.Value.([]int)
		m, c, t := state[0], state[1], state[2]
		currentAns := ans[m][c][t]
		for _, prevState := range getPrevStates(gMouse, gCat, m, c, t, ans) {
			pm, pc, pt := prevState[0], prevState[1], prevState[2]
			// 前驱行动方与当前胜方一致则立即必胜，否则扣减出度直至归 0
			if pt == currentAns-1 {
				ans[pm][pc][pt] = currentAns
				q.PushBack([]int{pm, pc, pt})
			} else {
				degree[pm][pc][pt]--
				if degree[pm][pc][pt] == 0 {
					ans[pm][pc][pt] = currentAns
					q.PushBack([]int{pm, pc, pt})
				}
			}
		}
	}
	return ans[mouseStart][catStart][0]
}

func getPrevStates(gMouse, gCat [][]int, m, c, t int, ans [][][]int) [][]int {
	// 根据当前状态反推上一轮未决的前驱状态列表
	pt := t ^ 1
	pre := [][]int{}
	if pt == 1 {
		for _, pc := range gCat[c] {
			if ans[m][pc][1] == 0 {
				pre = append(pre, []int{m, pc, pt})
			}
		}
	} else {
		for _, pm := range gMouse[m] {
			if ans[pm][c][0] == 0 {
				pre = append(pre, []int{pm, c, pt})
			}
		}
	}
	return pre
}
