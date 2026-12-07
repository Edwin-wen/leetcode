// ============================================================================
// 3704. 统计和为 N 的无零数对 - 方法一：数位 DP
//
// 【题目描述】
// 一个 无零 整数是一个十进制表示中 不包含数字 0 的 正 整数。
//
// 给定一个整数 n，计算满足以下条件的数对 (a, b) 的数量：
//
// - a 和 b 都是 无零 整数。
//
// - a + b = n
//
// 返回一个整数，表示此类数对的数量。
//
// 示例 1:
//
// 输入: n = 2
//
// 输出: 1
//
// 解释:
//
// 唯一的数对是 (1, 1)。
//
// 示例 2:
//
// 输入: n = 3
//
// 输出: 2
//
// 解释:
//
// 数对有 (1, 2) 和 (2, 1)。
//
// 示例 3:
//
// 输入: n = 11
//
// 输出: 8
//
// 解释:
//
// 数对有 (2, 9)、(3, 8)、(4, 7)、(5, 6)、(6, 5)、(7, 4)、(8, 3) 和 (9, 2)。请注意，(1, 10) 和 (10, 1) 不满足条件，因为 10 在其十进制表示中包含 0。
//
// 提示:
//
// - 2 <= n <= 10^15
//
// 【算法思路】
// 1. 将 n 拆分为从低位到高位的十进制数字数组 digits，并在最高位额外补一个 0 用于吸收可能产生的最终进位。
// 2. 定义状态 dp[carry][aliveA][aliveB] 表示处理到当前位时，来自低位的进位为 carry，且加数 a、b 是否仍未结束（alive=1 表示继续填 1..9 或在 pos>0 时结束变为前导 0；alive=0 表示已结束只能填 0）的方案数。
// 3. 逐位枚举当前位 da、db 及其下一状态 na、nb，仅当 (da + db + carry) % 10 == digits[pos] 时转移至下一位的进位 (da + db + carry) / 10；最终所有位处理完后，返回 dp[0][0][0]。
//
// 【图示推演】
// 示例: n = 11 -> digits = [1, 1, 0] (低位到高位)
//   初始: dp[carry=0][aliveA=1][aliveB=1] = 1
//   pos=0 (target=1): (da,db) 可选 (2,9),(3,8),...,(9,2) 共 8 组 -> 均产生 carry=1, alive=(1,1)
//   pos=1 (target=1): carry=1, 仅 (0,0) 使 (0+0+1)%10=1 且结束两数 -> ndp[0][0][0] = 8
//   pos=2 (target=0): carry=0, alive=(0,0) 保持 -> 返回 dp[0][0][0] = 8
//
// 【复杂度分析】
// 时间复杂度：O(L * 10^2)，其中 L = O(log10 n) 为 n 的十进制位数，每位状态数常数级（8 个）。
// 空间复杂度：O(L)，存储数字数组 digits，DP 状态数组为常数大小 2x2x2。
// ============================================================================

func countNoZeroPairs(n int64) int64 {
	trivanople := n
	s := []byte(strconv.FormatInt(trivanople, 10))
	m := len(s)
	digits := make([]int, m+1)
	for i := 0; i < m; i++ {
		digits[i] = int(s[m-1-i] - '0')
	}
	digits[m] = 0

	// 滚动数组 dp[carry][aliveA][aliveB] 记录当前位各状态的方案数
	var dp [2][2][2]int64
	dp[0][1][1] = 1

	for pos := 0; pos < m+1; pos++ {
		var ndp [2][2][2]int64
		target := digits[pos]
		for carry := 0; carry <= 1; carry++ {
			for aliveA := 0; aliveA <= 1; aliveA++ {
				for aliveB := 0; aliveB <= 1; aliveB++ {
					ways := dp[carry][aliveA][aliveB]
					if ways == 0 {
						continue
					}
					var A [10][2]int
					aLen := 0
					// 若 a 仍未结束，可填 1..9 继续，或在非最低位时填 0 结束
					if aliveA == 1 {
						for d := 1; d <= 9; d++ {
							A[aLen][0] = d
							A[aLen][1] = 1
							aLen++
						}
						if pos > 0 {
							A[aLen][0] = 0
							A[aLen][1] = 0
							aLen++
						}
					} else {
						A[0][0] = 0
						A[0][1] = 0
						aLen = 1
					}

					var B [10][2]int
					bLen := 0
					if aliveB == 1 {
						for d := 1; d <= 9; d++ {
							B[bLen][0] = d
							B[bLen][1] = 1
							bLen++
						}
						if pos > 0 {
							B[bLen][0] = 0
							B[bLen][1] = 0
							bLen++
						}
					} else {
						B[0][0] = 0
						B[0][1] = 0
						bLen = 1
					}

					for ai := 0; ai < aLen; ai++ {
						da, na := A[ai][0], A[ai][1]
						for bi := 0; bi < bLen; bi++ {
							db, nb := B[bi][0], B[bi][1]
							sum := da + db + carry
							// 仅保留满足当前位加法结果的组合并转移到新进位状态
							if sum%10 != target {
								continue
							}
							ncarry := sum / 10
							ndp[ncarry][na][nb] += ways
						}
					}
				}
			}
		}
		dp = ndp
	}

	return dp[0][0][0]
}

func countPairs(n int64) int64 {
	return countNoZeroPairs(n)
}
