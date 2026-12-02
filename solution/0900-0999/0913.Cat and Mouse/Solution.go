// ============================================================================
// 913. 猫和老鼠 - 方法一：拓扑排序
//
// 【算法思路】
// 1. 用三元组 (m, c, t) 表示游戏状态：老鼠在 m、猫在 c、当前轮到 t（0 为鼠、1 为猫）行动；ans[m][c][t] 记录胜负（默认 0 平局），degree[m][c][t] 记录该状态的合法出度（猫不能进入洞 0）。
// 2. 边界终局入队：老鼠在洞 (0, j, *) 必为鼠胜；猫鼠同格 (i, i, *) 必为猫胜。
// 3. 逆向拓扑排序：从已知胜负的状态 (m, c, t) 反推前驱状态 (pm, pc, pt)。若前驱行动方 pt 与当前胜者相同，则前驱直接必胜并入队；否则将前驱出度减 1，若出度归零说明所有出路均必败，前驱判为对方胜并入队。
// 4. 队列清空后，未被确定的状态即为平局，返回初始状态 ans[1][2][MOUSE_TURN]。
//
// 【图示推演】
// 状态转移逆向推导示意：
//   终局 (0, c, CAT_TURN) [鼠胜] <--- 前驱 (pm, c, MOUSE_TURN)
//     └─ 前驱轮到鼠行动且能一步入洞 -> 直接标记为鼠胜并入队
//   终局 (i, i, MOUSE_TURN) [猫胜] <--- 前驱 (i, pc, CAT_TURN)
//     └─ 前驱轮到猫行动且能一步抓鼠 -> 直接标记为猫胜并入队
//   若某前驱所有后继均被判定为对方胜，出度降为 0 时标记为对方胜。
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，状态数为 O(n^2)，每个状态最多入队一次并遍历 O(n) 个前驱。
// - 空间复杂度：O(n^2)，用于存储 ans、degree 与 BFS 队列。
// ============================================================================

const (
	hole       = 0
	mouseStart = 1
	catStart   = 2
	mouseTurn  = 0
	catTurn    = 1
	mouseWin   = 1
	catWin     = 2
	tie        = 0
)

func catMouseGame(graph [][]int) int {
	ans := [50][50][2]int{}
	degree := [50][50][2]int{}
	n := len(graph)
	for i := 0; i < n; i++ {
		for j := 1; j < n; j++ {
			// 初始化各状态出度，猫不能进入洞 0 故减去与洞相邻的边
			degree[i][j][mouseTurn] = len(graph[i])
			degree[i][j][catTurn] = len(graph[j])
		}
		for _, j := range graph[hole] {
			degree[i][j][catTurn]--
		}
	}
	type tuple struct{ m, c, t int }
	q := []tuple{}
	for j := 1; j < n; j++ {
		// 边界终局入队：老鼠进洞必胜，猫鼠同格猫必胜
		ans[0][j][mouseTurn], ans[0][j][catTurn] = mouseWin, mouseWin
		q = append(q, tuple{0, j, mouseTurn})
		q = append(q, tuple{0, j, catTurn})
	}
	for i := 1; i < n; i++ {
		ans[i][i][mouseTurn], ans[i][i][catTurn] = catWin, catWin
		q = append(q, tuple{i, i, mouseTurn})
		q = append(q, tuple{i, i, catTurn})
	}
	getPrevStates := func(m, c, t int) []tuple {
		pre := []tuple{}
		pt := t ^ 1
		if pt == catTurn {
			for _, pc := range graph[c] {
				if pc != hole {
					pre = append(pre, tuple{m, pc, pt})
				}
			}
		} else {
			for _, pm := range graph[m] {
				pre = append(pre, tuple{pm, c, pt})
			}
		}
		return pre
	}
	for len(q) > 0 {
		state := q[0]
		m, c, t := state.m, state.c, state.t
		q = q[1:]
		x := ans[m][c][t]
		for _, prevState := range getPrevStates(m, c, t) {
			pm, pc, pt := prevState.m, prevState.c, prevState.t
			if ans[pm][pc][pt] == tie {
				// 前驱行动方与当前胜者一致时，前驱直接必胜
				win := (x == mouseWin && pt == mouseTurn) || (x == catWin && pt == catTurn)
				if win {
					ans[pm][pc][pt] = x
					q = append(q, tuple{pm, pc, pt})
				} else {
					// 否则前驱出度减 1，出度归零说明无路可走、判为对方胜
					degree[pm][pc][pt]--
					if degree[pm][pc][pt] == 0 {
						ans[pm][pc][pt] = x
						q = append(q, tuple{pm, pc, pt})
					}
				}
			}
		}
	}
	return ans[mouseStart][catStart][mouseTurn]
}
