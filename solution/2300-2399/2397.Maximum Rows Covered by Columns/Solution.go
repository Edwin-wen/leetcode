// ============================================================================
// 2397. 被列覆盖的最多行数 - 方法一：二进制枚举
// 【算法思路】
// 由于列数 n <= 12，可以将矩阵每一行压缩为一个 n 位二进制整数 rows[i]，其第 j 位为 1 表示 matrix[i][j] == 1。
// 枚举所有 2^n 种列选择掩码 mask，仅保留二进制中 1 的个数恰好等于 numSelect 的掩码；若某行满足 (rows[i] & mask) == rows[i]，说明该行所有 1 均被选中列覆盖，统计并更新最大覆盖行数。
// 【图示推演】
// 以 matrix = [[0,0,0],[1,0,1],[0,1,1],[0,0,1]], numSelect = 2 为例：
//   行掩码（低位对应第 0 列）：rows = [000, 101, 110, 100]
//   枚举 mask = 101 (选第 0, 2 列，popcount=2)：
//     000 & 101 == 000 (覆盖)
//     101 & 101 == 101 (覆盖)
//     110 & 101 == 100 != 110 (未覆盖)
//     100 & 101 == 100 (覆盖)  => 共覆盖 3 行
// 【复杂度分析】
// 时间复杂度：O(m * n + C(n, numSelect) * m) <= O(2^n * m)，其中 m、n 为矩阵行列数。
// 空间复杂度：O(m)，用于存储每行压缩后的位掩码数组 rows。
// ============================================================================

func maximumRows(matrix [][]int, numSelect int) (ans int) {
	m, n := len(matrix), len(matrix[0])
	rows := make([]int, m)
	for i, row := range matrix {
		for j, x := range row {
			if x == 1 {
				// 将每行的 1 压缩进位掩码 rows[i]
				rows[i] |= 1 << j
			}
		}
	}
	for mask := 1; mask < 1<<n; mask++ {
		// 跳过选中列数不等于 numSelect 的掩码
		if bits.OnesCount(uint(mask)) != numSelect {
			continue
		}
		t := 0
		for _, x := range rows {
			// 按位与判断是否完全覆盖该行所有的 1
			if (x & mask) == x {
				t++
			}
		}
		if ans < t {
			ans = t
		}
	}
	return
}