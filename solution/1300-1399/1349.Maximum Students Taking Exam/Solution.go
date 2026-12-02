// ============================================================================
// 1349. 参加考试的最大学生数 - 方法一：状态压缩 + 记忆化搜索
// 【算法思路】
// 由于列数 n <= 8，可将每一行可用座位压缩为一个 n 位二进制掩码 ss[i]（第 j 位为 1 表示 seats[i][j] == '.'）。
// 定义记忆化搜索 dfs(seat, i) 表示第 i 行当前可用掩码为 seat 时，从第 i 行到末尾最多能坐的学生数：枚举所有与 seat 相容且无左右相邻（(mask & (mask << 1)) == 0）的坐法 mask，再从下一行 ss[i+1] 中屏蔽斜前方位置（~(mask >> 1) 与 ~(mask << 1)）后递归。
// 【图示推演】
// 示例: seats 3x6 -> ss = [010010, 100001, 010010]
// 第 0 行 seat=010010: 选 mask=010010 (cnt=2)
// 屏蔽斜前方后第 1 行 nxt = 100001 & ~100100 & ~001001 = 000000 -> 第 1 行只能坐 0 人
// 第 2 行 seat=010010: 选 mask=010010 (cnt=2) -> 总人数 2 + 0 + 2 = 4
// 【复杂度分析】
// 时间复杂度：O(m * 4^n)，状态数为 O(m * 2^n)，每个状态枚举 2^n 种掩码。
// 空间复杂度：O(m * 2^n)，记忆化数组 f 与递归栈空间。
// ============================================================================

func maxStudents(seats [][]byte) int {
	m, n := len(seats), len(seats[0])
	ss := make([]int, m)
	f := make([][]int, 1<<n)
	for i, seat := range seats {
		for j, c := range seat {
			if c == '.' {
				ss[i] |= 1 << j
			// 预处理每行可用座位的二进制掩码 ss[i]
			}
		}
	}
	for i := range f {
		f[i] = make([]int, m)
		for j := range f[i] {
			f[i][j] = -1
		}
	}
	var dfs func(int, int) int
	dfs = func(seat, i int) int {
		if f[seat][i] != -1 {
			return f[seat][i]
		}
		ans := 0
		for mask := 0; mask < 1<<n; mask++ {
			// 过滤掉超出可用座位或存在左右相邻学生的掩码
			if (seat|mask) != seat || (mask&(mask<<1)) != 0 {
				continue
			}
			cnt := bits.OnesCount(uint(mask))
			if i == m-1 {
				ans = max(ans, cnt)
			} else {
				// 从下一行可用座位中剔除与当前行斜相邻的位置并递归
				nxt := ss[i+1] & ^(mask >> 1) & ^(mask << 1)
				ans = max(ans, cnt+dfs(nxt, i+1))
			}
		}
		f[seat][i] = ans
		return ans
	}
	return dfs(ss[0], 0)
}