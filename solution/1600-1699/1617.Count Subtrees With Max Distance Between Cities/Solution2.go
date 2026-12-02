// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法二：二进制枚举 + BFS 求直径
// 【算法思路】
// 与方法一相同，利用二进制掩码 mask 枚举所有至少包含 2 个节点的城市子集。
// 将求连通性与树直径的两次搜索改为队列实现的按层 BFS：首次 BFS 清除访问过的节点位并记录最后出队的最远节点 nxt；若 msk 归零说明子集连通，再从 nxt 做第二次 BFS，扩展层数即为子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 mask = 1111(2)（节点 {0, 1, 2, 3}，中心为 1）为例：
// 第 1 次 BFS 从 cur=3 出发：层 0={3} -> 层 1={1} -> 层 2={0, 2}，msk=0（连通），nxt=2
// 第 2 次 BFS 从 nxt=2 出发：层 0={2} -> 层 1={1} -> 层 2={0, 3}，层数 mx = 2
// 更新 ans[2 - 1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 BFS。
// 空间复杂度：O(n)，存储邻接表与 BFS 队列。
// ============================================================================

func countSubgraphsForEachDiameter(n int, edges [][]int) []int {
	g := make([][]int, n)
	for _, e := range edges {
		u, v := e[0]-1, e[1]-1
		g[u] = append(g[u], v)
		g[v] = append(g[v], u)
	}
	ans := make([]int, n-1)
	var msk, nxt int
	bfs := func(u int) int {
		d := -1
		q := []int{u}
		msk ^= 1 << u
		for len(q) > 0 {
			d++
			for k := len(q); k > 0; k-- {
				u = q[0]
				q = q[1:]
				nxt = u
				for _, v := range g[u] {
					if msk>>v&1 == 1 {
						// 清除邻接点 v 的掩码位并入队
						msk ^= 1 << v
						q = append(q, v)
					}
				}
			}
		}
		return d
	}
	for mask := 1; mask < 1<<n; mask++ {
		// 跳过单节点掩码
		if mask&(mask-1) == 0 {
			continue
		}
		msk = mask
		cur := bits.Len(uint(msk)) - 1
		bfs(cur)
		// msk 归零说明连通，二次 BFS 返回子树直径
		if msk == 0 {
			msk = mask
			mx := bfs(nxt)
			ans[mx-1]++
		}
	}
	return ans
}