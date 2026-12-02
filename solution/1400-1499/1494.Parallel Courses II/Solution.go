// ============================================================================
// 1494. 并行课程 II - 方法一：状态压缩 + BFS + 子集枚举
// 【算法思路】
// 课程数 n <= 15，用二进制掩码 cur 表示已修课程集合（第 1..n 位），d[i] 表示课程 i 的先修课程掩码。每学期相当于图上一步，BFS 最短路径即为最少学期数。
// 在状态 cur 下，找出所有先修已满足且尚未修的课程集合 nxt：若 popcount(nxt) <= k 则本学期全部修完；否则用 (s - 1) & nxt 枚举恰好包含 k 门课的子集入队。
// 【图示推演】
// n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
// t=0: cur=0, 可修 nxt={2,3} (数量<=2) -> 全部修完入队 cur={2,3}, t=1
// t=1: cur={2,3}, 可修 nxt={1} -> 入队 cur={1,2,3}, t=2
// t=2: cur={1,2,3}, 可修 nxt={4} -> 入队 cur={1,2,3,4}, t=3 -> 到达终点返回 3
// 【复杂度分析】
// 时间复杂度：O(3^n)，空间复杂度：O(2^n)，其中 n 为课程总数。
// ============================================================================

func minNumberOfSemesters(n int, relations [][]int, k int) int {
	d := make([]int, n+1)
	for _, e := range relations {
		// 压缩记录每门课程的先修课程掩码
		d[e[1]] |= 1 << e[0]
	}
	type pair struct{ v, t int }
	q := []pair{pair{0, 0}}
	vis := map[int]bool{0: true}
	for len(q) > 0 {
		p := q[0]
		q = q[1:]
		cur, t := p.v, p.t
		if cur == (1<<(n+1))-2 {
			return t
		}
		nxt := 0
		for i := 1; i <= n; i++ {
			if (cur & d[i]) == d[i] {
				nxt |= 1 << i
			}
		}
		// 从满足先修条件的课程中排除已修课程
		nxt ^= cur
		if bits.OnesCount(uint(nxt)) <= k {
			if !vis[nxt|cur] {
				vis[nxt|cur] = true
				q = append(q, pair{nxt | cur, t + 1})
			}
		} else {
			x := nxt
			for nxt > 0 {
				if bits.OnesCount(uint(nxt)) == k && !vis[nxt|cur] {
					vis[nxt|cur] = true
					q = append(q, pair{nxt | cur, t + 1})
				}
				// 利用 (nxt - 1) & x 枚举可选课程的所有子集
				nxt = (nxt - 1) & x
			}
		}
	}
	return 0
}