// ============================================================================
// 433. 最小基因变化 - 方法一：广度优先搜索（BFS）
//
// 【算法思路】
// 将每个合法的 8 位基因序列视为图中的一个节点，若两个基因序列恰好有 1 个字符不同，则在它们之间连一条边。
// 求从 startGene 到 endGene 的最少变化次数，等价于在无权图中求最短路径，因此使用广度优先搜索（BFS）。
// 从 startGene 出发按步数逐层扩展，每次在基因库 bank 中寻找尚未访问且与当前基因恰好相差 1 个字符的序列加入队列并标记已访问，首次到达 endGene 时的搜索深度即为最小变化次数。
//
// 【图示推演】
// 以 start=「AACCGGTT」, end=「AAACGGTA」, bank=[「AACCGGTA」,「AACCGCTA」,「AAACGGTA」]：
//   深度 0: 「AACCGGTT」
//   深度 1: 匹配差 1 位的「AACCGGTA」（改第 8 位 T->A）
//   深度 2: 匹配差 1 位的「AAACGGTA」（改第 3 位 C->A） == endGene -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(L * m^2) 或按字符替换视作 O(C * L * m)，其中 L = 8 为基因长度，m 为 bank 大小。
// 空间复杂度：O(L * m)，队列与已访问集合 vis 最多存储 bank 中全部序列。
// ============================================================================

func minMutation(startGene string, endGene string, bank []string) int {
	type pair struct {
		s     string
		depth int
	}
	q := []pair{pair{startGene, 0}}
	vis := map[string]bool{startGene: true}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		// 出队即等于目标基因，直接返回最短步数 p.depth
		if p.s == endGene {
			return p.depth
		}
		for _, next := range bank {
			// 计算当前基因与候选基因的汉明距离 diff
			diff := 0
			for i := 0; i < len(startGene); i++ {
				if p.s[i] != next[i] {
					diff++
				}
			}
			// 仅当恰好相差 1 个碱基且未访问过时入队
			if diff == 1 && !vis[next] {
				vis[next] = true
				q = append(q, pair{next, p.depth + 1})
			}
		}
	}
	return -1
}