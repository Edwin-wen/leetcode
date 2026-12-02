// ============================================================================
// 2018. 判断单词是否能放入填字游戏内 - 方法一：枚举起点与四方向校验
//
// 【算法思路】
// 单词必须完整占据被边界或障碍格 '#' 夹住的一整段连续空格/匹配字母，且可沿水平（左→右、右→左）或竖直（上→下、下→上）四个方向放置。
// 枚举矩阵每个位置 (i, j) 作为潜在起点：某方向合法起点的前提是其反方向相邻格越界或为 '#'。
// 校验函数 check(i, j, a, b) 先检查单词末端下一格 (i + a*k, j + b*k) 必须越界或为 '#'，再沿方向 (a, b) 逐格确认未越界且格子为空格 ' ' 或与 word 对应字符一致。
//
// 【图示推演】
// 以 board = [[「#」,「 」,「#」],[「 」,「 」,「#」],[「#」,「c」,「 」]], word = 「abc」 为例：
//   起点 (0, 1) 上方越界，尝试向下 (a=1, b=0)：
//   末端下一格 (3, 1) 越界 ✓
//   逐格匹配：(0,1)=' '✓, (1,1)=' '✓, (2,1)='c'=='c'✓ ==> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子在水平与竖直方向上至多被校验常数次。
// 空间复杂度：O(1)。
// ============================================================================

func placeWordInCrossword(board [][]byte, word string) bool {
	m, n := len(board), len(board[0])
	k := len(word)
	check := func(i, j, a, b int) bool {
		x, y := i+a*k, j+b*k
		// 单词末端之外紧邻的一格若未越界则必须为 '#'
		if x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '#' {
			return false
		}
		for _, c := range word {
			// 逐格校验是否在界内且为空格或与目标字符相同
			if i < 0 || i >= m || j < 0 || j >= n || (board[i][j] != ' ' && board[i][j] != byte(c)) {
				return false
			}
			i, j = i+a, j+b
		}
		return true
	}
	for i := range board {
		for j := range board[i] {
			// 分别判断四个方向是否满足起点边界条件并校验放置合法性
			leftToRight := (j == 0 || board[i][j-1] == '#') && check(i, j, 0, 1)
			rightToLeft := (j == n-1 || board[i][j+1] == '#') && check(i, j, 0, -1)
			upToDown := (i == 0 || board[i-1][j] == '#') && check(i, j, 1, 0)
			downToUp := (i == m-1 || board[i+1][j] == '#') && check(i, j, -1, 0)
			if leftToRight || rightToLeft || upToDown || downToUp {
				return true
			}
		}
	}
	return false
}