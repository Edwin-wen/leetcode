// ============================================================================
// 4028. 得到旋转回文字符串的最少操作次数 II - 方法一：FFT
// 【题目描述】
// 给你一个由小写英文字母组成的字符串 s 。
//
// 你可以按任意顺序执行以下操作任意次（包括零次）：
//
// - 递增：选择任意一个下标 i 并将 s[i] 替换为下一个小写英文字母。'z' 之后的字母是 'a' 。
//
// - 左旋：将字符串的第一个字符移动到末尾。
//
// 返回使 s 成为 回文串 所需的 最少 操作次数。
//
// 示例 1：
//
// 输入： s = "abc"
//
// 输出： 2
//
// 解释：
//
// 一种最优方案：
//
// - 左旋字符串："abc" -> "bca" 。
//
// - 递增 'a' 为 'b'："bca" -> "bcb" 。
//
// - "bcb" 是一个回文串。因此，答案是 2 。
//
// 示例 2：
//
// 输入： s = "yb"
//
// 输出： 3
//
// 解释：
//
// - 将第一个字符递增三次："yb" -> "zb" -> "ab" -> "bb" 。
//
// - "bb" 是一个回文串。因此，答案是 3 。
//
// 提示：
//
// - 2 <= s.length <= 5 * 10^4
//
// - s 仅由小写英文字母组成。
//
// 【算法思路】
// 左旋 k 次后，回文配对 (i, n-1-i) 在原串中的下标之和模 n 恒等于 c = (2k + n - 1) % n，一对字母的递增代价为环上较短弧长 min(d, 26-d)。
// 将代价函数在 Z/26Z 上做离散傅里叶变换展开：对每个频率 t，把字符映射为相位 e^(2*pi*i*t*x/26)，通过 FFT 圆周卷积一次性求出所有下标和 c 对应的配对总代价。
// 利用代价函数的偶对称性仅需计算 t = 0..13 共 14 个频率，卷积结果除以 52（每对计两次且含 DFT 因子 26）后四舍五入，再枚举 k 取 k + d 的最小值。
// 【图示推演】
// 示例 s = 「abc」(n=3)：
//   k=0 -> c = (0+2)%3 = 2，原串配对 (0,2)='a','c' -> 弧长 2，总代价 0+2 = 2
//   k=1 -> c = (2+2)%3 = 1，原串配对 (0,1)='a','b' -> 弧长 1，总代价 1+1 = 2
//   k=2 -> c = (4+2)%3 = 0，原串配对 (1,2)='b','c' -> 弧长 1，总代价 2+1 = 3
//   FFT 一次性算出所有 c 的配对总弧长 dp[c]/52，取 min(k + d) = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，固定 14 个频率，每次执行长度为 2^k (>= 2n) 的 FFT。
// 空间复杂度：O(n)，用于存储 FFT 复数数组与代价数组 dp。
// ============================================================================

func fft(a []complex128, inv bool) {
	n := len(a)

	// 位逆序置换，重排数组以进行迭代 FFT
	for i, j := 1, 0; i < n; i++ {
		bit := n >> 1

		for j&bit != 0 {
			j ^= bit
			bit >>= 1
		}

		j ^= bit

		if i < j {
			a[i], a[j] = a[j], a[i]
		}
	}

	for length := 2; length <= n; length <<= 1 {
		ang := 2 * math.Pi / float64(length)

		if inv {
			ang = -ang
		}

		wlen := complex(
			math.Cos(ang),
			math.Sin(ang),
		)

		half := length >> 1

		for i := 0; i < n; i += length {
			w := complex(1.0, 0.0)

			for j := 0; j < half; j++ {
				x := i + j
				y := x + half

				u := a[x]
				v := a[y] * w

				a[x] = u + v
				a[y] = u - v

				w *= wlen
			}
		}
	}

	if inv {
		for i := range a {
			a[i] /= complex(float64(n), 0)
		}
	}
}

func minOperations(s string) int {
	n := len(s)

	size := 1
	for size < 2*n {
		size <<= 1
	}

	nums := make([]int, n)
	for i := 0; i < n; i++ {
		nums[i] = int(s[i] - 'a')
	}

	cost := make([]float64, 26)

	// 预计算字母环弧长代价函数的 26 点余弦 DFT 系数
	for t := 0; t < 26; t++ {
		for z := 0; z < 26; z++ {
			d := min(z, 26-z)

			cost[t] += float64(d) * math.Cos(
				-2*math.Pi*float64(t*z)/26,
			)
		}
	}

	dp := make([]float64, n)

	a := make([]complex128, size)
	b := make([]complex128, size)

	// 仅遍历 14 个独立频率，用 FFT 圆周卷积累加各下标和 c 的贡献
	for t := 0; t < 14; t++ {
		theta := 2 * math.Pi * float64(t) / 26

		for i := 0; i < n; i++ {
			angle := theta * float64(nums[i])

			a[i] = complex(
				math.Cos(angle),
				math.Sin(angle),
			)
		}

		for i := n; i < size; i++ {
			a[i] = 0
		}

		fft(a, false)

		for i := 0; i < size; i++ {
			x := a[i]
			y := complex(
				real(a[(size-i)&(size-1)]),
				-imag(a[(size-i)&(size-1)]),
			)

			b[i] = x * y
			b[i] = complex(real(b[i]), -imag(b[i]))
		}

		fft(b, false)

		mult := 2.0
		if t == 0 || t == 13 {
			mult = 1.0
		}

		factor := mult * cost[t] / float64(size)

		for c := 0; c < n; c++ {
			dp[c] += factor *
				(real(b[c]) + real(b[c+n]))
		}
	}

	ans := int64(1 << 60)

	for k := 0; k < n; k++ {
		// 枚举左旋次数 k，换算对应下标和 c 并还原递增代价 d
		c := (2*k + n - 1) % n
		d := int64(math.Round(dp[c] / 52.0))

		if int64(k)+d < ans {
			ans = int64(k) + d
		}
	}

	return int(ans)
}
