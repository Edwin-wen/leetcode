// ============================================================================
// 3700. 锯齿形数组的总数 II - 方法一：矩阵快速幂
//
// 【算法思路】
// 1. 数组长度 n <= 10^9，但值域大小 m = r - l + 1 <= 75，因此将动态规划的状态转移写成矩阵乘法，利用矩阵快速幂在 O(m^3 log n) 时间内求解。
// 2. 共定义 2m 个状态：前 m 个状态 [0..m-1] 表示以值 y 结尾且最后一步下降（down[y]），后 m 个状态 [m..2m-1] 表示以值 y 结尾且最后一步上升（up[y]）。
// 3. 构造 2m x 2m 转移矩阵 trans：up[x] 可转移到 down[y]（y < x），down[x] 可转移到 up[y]（y > x）；计算 trans^(n-1) 乘以全 1 初始向量，所有分量之和对 10^9 + 7 取模即为答案。
//
// 【图示推演】
// 示例: n = 3, l = 4, r = 5 (m = 2, 状态: down[0], down[1], up[0], up[1])
//   转移矩阵 trans (4x4): up[1]->down[0] (trans[0][3]=1), down[0]->up[1] (trans[3][0]=1)
//   初始向量 init = [1, 1, 1, 1]^T
//   trans^2 * init = [1, 0, 0, 1]^T -> 总和 = 1 + 0 + 0 + 1 = 2
//
// 【复杂度分析】
// 时间复杂度：O(m^3 log n)，其中 m = r - l + 1，矩阵维度为 2m x 2m。
// 空间复杂度：O(m^2)，用于存储转移矩阵与结果矩阵。
// ============================================================================

func zigZagArrays(n int, l int, r int) int {
	const mod = 1_000_000_007
	m := r - l + 1
	size := 2 * m
	trans := make([][]int, size)
	for i := range trans {
		trans[i] = make([]int, size)
	}
	for x := 0; x < m; x++ {
		for y := 0; y < x; y++ {
			// 上一步上升到 x，下一步可下降到任意 y < x
			trans[y][m+x] = 1
		}
	}
	for x := 0; x < m; x++ {
		for y := x + 1; y < m; y++ {
			// 上一步下降到 x，下一步可上升到任意 y > x
			trans[m+y][x] = 1
		}
	}
	// 利用矩阵快速幂计算转移矩阵的 n - 1 次方
	power := matrixPow(trans, n-1, mod)
	init := make([]int, size)
	for i := range init {
		init[i] = 1
	}
	result := mulVec(power, init, mod)
	ans := 0
	for _, v := range result {
		ans = (ans + v) % mod
	}
	return ans
}

func mulVec(mat [][]int, vec []int, mod int) []int {
	n := len(mat)
	res := make([]int, n)
	for i := 0; i < n; i++ {
		sum := 0
		for j := 0; j < n; j++ {
			sum = (sum + mat[i][j]*vec[j]) % mod
		}
		res[i] = sum
	}
	return res
}

func mulMat(a, b [][]int, mod int) [][]int {
	n := len(a)
	res := make([][]int, n)
	for i := range res {
		res[i] = make([]int, n)
	}
	for i := 0; i < n; i++ {
		for k := 0; k < n; k++ {
			if a[i][k] == 0 {
				continue
			}
			aik := a[i][k]
			for j := 0; j < n; j++ {
				if b[k][j] == 0 {
					continue
				}
				res[i][j] = (res[i][j] + aik*b[k][j]) % mod
			}
		}
	}
	return res
}

func matrixPow(mat [][]int, exp int, mod int) [][]int {
	n := len(mat)
	res := make([][]int, n)
	for i := range res {
		res[i] = make([]int, n)
		res[i][i] = 1
	}
	for exp > 0 {
		if exp&1 == 1 {
			res = mulMat(res, mat, mod)
		}
		mat = mulMat(mat, mat, mod)
		exp >>= 1
	}
	return res
}
