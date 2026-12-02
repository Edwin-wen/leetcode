// ============================================================================
// 2307. 检查方程中的矛盾之处 - 方法一：带权并查集
// 【算法思路】
// 先将每个变量名映射为从 0 开始的整数编号，用带权并查集维护连通关系，其中 w[x] 表示父节点/根节点与 x 的比值（即 root / x = w[x]）。
// 在路径压缩 find(x) 时，按乘法规则更新 w[x] *= w[p[x]]，保持权值相对于根节点的正确性。
// 遍历每条等式 a / b = v：若 a、b 不连通则合并集合并令 w[pb] = v * w[a] / w[b]；若已连通则校验 |v * w[a] - w[b]| >= 1e-5，若超出误差则存在矛盾。
// 【图示推演】
// equations = [[「le」,「et」], [「le」,「code」], [「code」,「et」]], values = [2, 5, 0.5]
// 1. le/et=2: 合并 p[et]=le, w[et] = 2 * 1 / 1 = 2
// 2. le/code=5: 合并 p[code]=le, w[code] = 5 * 1 / 1 = 5
// 3. code/et=0.5: 同根 le, 校验 |0.5 * w[code] - w[et]| = |0.5*5 - 2| = 0.5 >= 1e-5 => 矛盾返回 true
// 【复杂度分析】
// 时间复杂度：O(n * α(n))，n 为等式数量，α 为反阿克曼函数。
// 空间复杂度：O(n)，哈希表、父节点数组与权值数组均为线性空间。
// ============================================================================

func checkContradictions(equations [][]string, values []float64) bool {
	d := make(map[string]int)
	n := 0

	for _, e := range equations {
		for _, s := range e {
			if _, ok := d[s]; !ok {
				// 将字符串变量映射为整数索引
				d[s] = n
				n++
			}
		}
	}

	p := make([]int, n)
	for i := range p {
		p[i] = i
	}

	w := make([]float64, n)
	for i := range w {
		w[i] = 1.0
	}

	var find func(int) int
	find = func(x int) int {
		if p[x] != x {
			root := find(p[x])
			// 路径压缩并按乘法链更新节点到根的权值
			w[x] *= w[p[x]]
			p[x] = root
		}
		return p[x]
	}
	for i, e := range equations {
		a, b := d[e[0]], d[e[1]]
		v := values[i]

		pa, pb := find(a), find(b)
		if pa != pb {
			p[pb] = pa
			// 合并集合并计算 pb 挂接到 pa 后的新权值
			w[pb] = v * w[a] / w[b]
		// 已同根，判断绝对误差是否达到 1e-5 判定矛盾
		} else if v*w[a]-w[b] >= 1e-5 || w[b]-v*w[a] >= 1e-5 {
			return true
		}
	}

	return false
}