// ============================================================================
// 3535. 单位转换 II - 方法二：显式栈 + 模逆元
// 【算法思路】
// 转换关系构成以 0 为根的有向树，为避免链状树导致递归 DFS 栈溢出，改用显式栈迭代遍历求出每个单位相对于单位 0 的转换倍数 res[i]。
// 栈中存放 (单位 s, 累计因子 mul)，初始压入 (0, 1)；每次弹出后写入 res[s]，并将后继 (t, mul * w % MOD) 压栈。
// 处理查询 (unitA, unitB) 时，利用费马小定理快速幂计算 res[unitB] * res[unitA]^(MOD - 2) % MOD。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]] 为例：
// 1. 初始栈 [(0, 1)] -> 弹出 (0, 1)，res[0]=1，压入 (1, 2), (2, 6)
// 2. 依次弹出得 res[2]=6, res[1]=2
// 3. 查询 [1, 2] 得 6 * inv(2) % MOD = 3；查询 [1, 0] 得 1 * inv(2) % MOD = 500000004
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，显式栈遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，邻接表、res 数组与显式栈共占用 O(n) 空间。
// ============================================================================

func queryConversions(conversions [][]int, queries [][]int) []int {
	const mod = int(1e9 + 7)
	n := len(conversions) + 1

	g := make([][]struct{ t, w int }, n)
	for _, e := range conversions {
		s, t, w := e[0], e[1], e[2]
		g[s] = append(g[s], struct{ t, w int }{t, w})
	}

	res := make([]int, n)
	// 初始化显式栈，从根节点 (0, 1) 迭代遍历
	stk := [][2]int{{0, 1}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		s, mul := cur[0], cur[1]
		res[s] = mul
		for _, e := range g[s] {
			stk = append(stk, [2]int{e.t, mul * e.w % mod})
		}
	}

	// 快速幂函数，用于费马小定理求逆元
	qpow := func(x, n int) int {
		res := 1
		for n > 0 {
			if n&1 > 0 {
				res = res * x % mod
			}
			x = x * x % mod
			n >>= 1
		}
		return res
	}

	ans := make([]int, len(queries))
	for i, q := range queries {
		// 计算 res[q[1]] * inv(res[q[0]]) % mod
		ans[i] = res[q[1]] * qpow(res[q[0]], mod-2) % mod
	}
	return ans
}
