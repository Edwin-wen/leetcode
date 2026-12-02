// ============================================================================
// 2581. 统计可能的树根数目 - 方法二：换根 DP + 显式栈
//
// 【算法思路】
// 换根 DP 原理与方法一完全一致，但当树退化为长度为 10^5 的链时，递归 DFS 可能导致调用栈溢出。
// 本方法用两个显式栈迭代完成两遍遍历：
//   1) 第一遍栈 stk 存放 (i, fa)，从 0 出发累加所有顺向边 gs[(i, j)] 得到以 0 为根的猜中数 cnt；
//   2) 第二遍栈 walk 存放 (i, fa, c)，直接将换根后的猜中数 c - gs[(i, j)] + gs[(j, i)] 随栈帧压入，
//      出栈时若 c >= k 则 ans++，无需回溯恢复全局变量。
//
// 【图示推演】
// 以 0 - 1 - 2 为例，guesses = [[0,1], [1,0]]：
//   第一遍栈：从 0 到 1 命中 (0,1) -> cnt = 1
//   第二遍栈：初始 (0, -1, 1) -> 压入 (1, 0, 1 - 1 + 1 = 1) -> 压入 (2, 1, 1 - 0 + 0 = 1)
//   每次弹出检查 c >= k 并累计合法树根数。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n + m)，邻接表、哈希表及显式栈共占 O(n + m) 空间。
// ============================================================================

func rootCount(edges [][]int, guesses [][]int, k int) (ans int) {
	n := len(edges) + 1
	g := make([][]int, n)
	for _, e := range edges {
		a, b := e[0], e[1]
		g[a] = append(g[a], b)
		g[b] = append(g[b], a)
	}
	gs := map[int]int{}
	f := func(i, j int) int {
		return i*n + j
	}
	for _, e := range guesses {
		a, b := e[0], e[1]
		gs[f(a, b)]++
	}
	cnt := 0
	type frame struct{ i, fa int }
	// 显式栈第一遍遍历，统计以 0 为根的猜中边数
	stk := []frame{{0, -1}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		for _, j := range g[cur.i] {
			if j != cur.fa {
				cnt += gs[f(cur.i, j)]
				stk = append(stk, frame{j, cur.i})
			}
		}
	}
	type step struct{ i, fa, c int }
	// 显式栈第二遍换根遍历，每帧保存当前节点为根的猜中数
	walk := []step{{0, -1, cnt}}
	for len(walk) > 0 {
		cur := walk[len(walk)-1]
		walk = walk[:len(walk)-1]
		if cur.c >= k {
			ans++
		}
		for _, j := range g[cur.i] {
			if j != cur.fa {
				// 换根到子节点 j 并把更新后的猜中数压栈
				walk = append(walk, step{j, cur.i, cur.c - gs[f(cur.i, j)] + gs[f(j, cur.i)]})
			}
		}
	}
	return
}
