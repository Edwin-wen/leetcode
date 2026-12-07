// ============================================================================
// 3078. 矩阵中的字母数字模式匹配 I - 方法一：枚举
//
// 【算法思路】
// 1. 按行优先、列次之的顺序枚举子矩阵左上角 (i, j)（0 <= i <= m-r, 0 <= j <= n-c），首次匹配成功即返回行号、列号最小的答案。
// 2. 对每个 (i, j)，使用两张映射表 d1（字母 -> 数字）和 d2（数字 -> 字母）校验字母与数字之间是否构成严格的双射。
// 3. 若 pattern[a][b] 是数字字符，直接校验是否等于 board[i+a][j+b]；若是小写字母，校验双向映射无冲突后记录映射关系。
//
// 【图示推演】
// 以 board = [[1,2,2],[2,2,3],[2,3,3]], pattern = [「ab」, 「bb」] 为例：
// 枚举左上角 (0, 0)，对应子矩阵 [[1, 2], [2, 2]]：
// (0,0): 'a' -> 1, 1 -> 'a'；(0,1): 'b' -> 2, 2 -> 'b'
// (1,0): 'b' 已映射 2 == 2；(1,1): 'b' 已映射 2 == 2 -> 全部匹配，返回 [0, 0]。
//
// 【复杂度分析】
// 时间复杂度：O(mnrc)，其中 m、n 为 board 行列数，r、c 为 pattern 行列数。
// 空间复杂度：O(|Σ|)，|Σ| <= 36 为字符与数字映射表大小。
// ============================================================================

func findPattern(board [][]int, pattern []string) []int {
	m, n := len(board), len(board[0])
	r, c := len(pattern), len(pattern[0])
	check := func(i, j int) bool {
		// d1/d2 分别维护字母与数字的双向映射（存 value+1 以区分未映射的 0）
		d1 := [26]int{}
		d2 := [10]int{}
		for a := 0; a < r; a++ {
			for b := 0; b < c; b++ {
				x, y := i+a, j+b
				// 模式格为数字字符时直接比较数值是否相等
				if pattern[a][b] >= '0' && pattern[a][b] <= '9' {
					v := int(pattern[a][b] - '0')
					if v != board[x][y] {
						return false
					}
				} else {
					v := int(pattern[a][b] - 'a')
					// 模式格为字母时校验双向映射一致性，避免多对一或一对多
					if d1[v] > 0 && d1[v]-1 != board[x][y] {
						return false
					}
					if d2[board[x][y]] > 0 && d2[board[x][y]]-1 != v {
						return false
					}
					d1[v] = board[x][y] + 1
					d2[board[x][y]] = v + 1
				}
			}
		}
		return true
	}
	for i := 0; i < m-r+1; i++ {
		for j := 0; j < n-c+1; j++ {
			if check(i, j) {
				return []int{i, j}
			}
		}
	}
	return []int{-1, -1}
}