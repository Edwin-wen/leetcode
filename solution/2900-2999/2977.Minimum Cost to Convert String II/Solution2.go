// ============================================================================
// 2977. 转换字符串的最小成本 II - 方法二：字典树 + Floyd 算法 + 动态规划
//
// 【算法思路】
// 预处理阶段与方法一相同：用字典树为 original 和 changed 中的所有子串编号，再用 Floyd 算法计算任意两个编号之间的最小转换代价 g。
// 将自顶向下的记忆化搜索改写为自底向上的迭代动态规划，避免长串递归栈开销：令 f[i] 表示转换后缀 source[i..] 到 target[i..] 的最小成本，初始化 f[n] = 0。
// 倒序枚举 i = n - 1..0：若 source[i] == target[i] 先取 f[i + 1]，再同步沿字典树匹配 source[i..j] 与 target[i..j]，用 g[p.v][q.v] + f[j + 1] 更新 f[i]。
//
// 【图示推演】
// 倒序 DP 状态转移方向：
//   f[n] = 0
//   对 i = n - 1 递减到 0：
//     若 source[i] == target[i] -> f[i] = min(f[i], f[i + 1])
//     沿字典树同步匹配 j >= i   -> f[i] = min(f[i], g[id(s[i..j])][id(t[i..j])] + f[j + 1])
//   最终若 f[0] >= inf 返回 -1，否则返回 f[0]
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + n^2 + m * L)，Floyd 耗时 O(m^3)，迭代 DP 耗时 O(n^2)。
// 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树与 DP 数组 f。
// ============================================================================

type Node struct {
	children [26]*Node
	v        int
}

func newNode() *Node {
	return &Node{v: -1}
}

func minimumCost(source string, target string, original []string, changed []string, cost []int) int64 {
	inf := 1 << 60
	root := newNode()
	idx := 0
	m := len(cost)
	g := make([][]int, m<<1)
	for i := range g {
		g[i] = make([]int, m<<1)
		for j := range g[i] {
			g[i][j] = inf
		}
		g[i][i] = 0
	}
	insert := func(w string) int {
		node := root
		for _, c := range w {
			i := c - 'a'
			if node.children[i] == nil {
				node.children[i] = newNode()
			}
			node = node.children[i]
		}
		if node.v < 0 {
			node.v = idx
			idx++
		}
		return node.v
	}
	for i := range original {
		x := insert(original[i])
		y := insert(changed[i])
		g[x][y] = min(g[x][y], cost[i])
	}
	for k := 0; k < idx; k++ {
		for i := 0; i < idx; i++ {
			if g[i][k] >= inf {
				continue
			}
			for j := 0; j < idx; j++ {
				// Floyd 算法求任意两编号子串间的最小转换代价
				g[i][j] = min(g[i][j], g[i][k]+g[k][j])
			}
		}
	}
	n := len(source)
	f := make([]int, n+1)
	for i := 0; i < n; i++ {
		f[i] = inf
	}
	// 倒序迭代计算后缀最小转换代价 f[i]
	for i := n - 1; i >= 0; i-- {
		if source[i] == target[i] {
			f[i] = f[i+1]
		}
		p, q := root, root
		// 双指针同步沿字典树匹配 source[i..j] 与 target[i..j]
		for j := i; j < n; j++ {
			p = p.children[source[j]-'a']
			q = q.children[target[j]-'a']
			if p == nil || q == nil {
				break
			}
			if p.v < 0 || q.v < 0 {
				continue
			}
			// 用子串转换代价加 f[j + 1] 更新 f[i]
			f[i] = min(f[i], f[j+1]+g[p.v][q.v])
		}
	}
	if f[0] >= inf {
		return -1
	}
	return int64(f[0])
}
