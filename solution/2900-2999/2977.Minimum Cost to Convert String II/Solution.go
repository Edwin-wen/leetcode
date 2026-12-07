// ============================================================================
// 2977. 转换字符串的最小成本 II - 方法一：字典树 + Floyd 算法 + 记忆化搜索
//
// 【算法思路】
// 将 original 和 changed 中出现的所有子串插入字典树并分配唯一整数编号 0..idx-1（idx <= 2m <= 200），按转换规则建有向图并用 Floyd 算法求出任意两个子串编号间的最小转换成本 g[x][y]。
// 定义记忆化搜索 dfs(i) 表示将 source[i..] 转换为 target[i..] 的最小成本：若 source[i] == target[i]，可免费转移到 dfs(i + 1)。
// 同时用双指针 p、q 从字典树根同步匹配 source[i..j] 与 target[i..j]，每当两者均对应有效编号且可达时，用 g[p.v][q.v] + dfs(j + 1) 更新最小值。
//
// 【图示推演】
// 以 source = 「abcd」, target = 「acbe」 为例：
//   字典树为规则中的子串分配编号，Floyd 计算任意两编号间最小代价 g
//   dfs(0): s[0]==t[0]('a') -> 免费尝试 dfs(1)
//   dfs(1): 同步沿字典树匹配，尝试单字符/子串替换 g[p.v][q.v] + dfs(j + 1)
//   回溯汇总得到 dfs(0) = 28（若 >= inf 则返回 -1）
//
// 【复杂度分析】
// 时间复杂度：O(m^3 + n^2 + m * L)，m 为规则数，n 为字符串长度，L 为规则串平均长度；Floyd 耗时 O(m^3)，记忆化搜索状态数 O(n) 且每次最多沿字典树走 O(n) 步。
// 空间复杂度：O(m^2 + m * L + n)，存储 Floyd 矩阵、字典树及记忆化数组。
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
		// 将规则子串插入字典树编号并更新图 g 的边权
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
				// Floyd 算法求任意两子串编号间的最小转换代价
				g[i][j] = min(g[i][j], g[i][k]+g[k][j])
			}
		}
	}
	n := len(source)
	f := make([]int, n)
	for i := range f {
		f[i] = -1
	}
	var dfs func(int) int
	dfs = func(i int) int {
		if i >= n {
			return 0
		}
		if f[i] >= 0 {
			return f[i]
		}
		f[i] = inf
		if source[i] == target[i] {
			f[i] = dfs(i + 1)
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
			// 用当前子串转换代价加上 dfs(j + 1) 更新状态 f[i]
			f[i] = min(f[i], dfs(j+1)+g[p.v][q.v])
		}
		return f[i]
	}
	ans := dfs(0)
	if ans >= inf {
		ans = -1
	}
	return int64(ans)
}
