// ============================================================================
// 1697. 检查边长度限制的路径是否存在 - 方法一：离线查询 + 并查集
// 【算法思路】
// 将所有边按边权升序排列，并将所有查询按 limit 升序离线排序（保留原始查询下标 qid）。
// 按 limit 从小到大处理每个查询：用指针 j 将所有边权严格小于当前 limit 的边加入并查集，然后直接判断两点是否在同一个连通分量中。
// 【图示推演】
// 以 edgeList = [[0,1,2],[1,2,4],[2,0,8]], queries = [[0,1,2],[0,2,5]] 为例：
// 1. 排序后边权：2, 4, 8；查询 limit：2 (id=0), 5 (id=1)
// 2. 查询 0 (limit=2)：无边权 < 2 -> find(0) != find(1) -> ans[0]=false
// 3. 查询 1 (limit=5)：加入边(0,1,2)和(1,2,4) -> find(0) == find(2) -> ans[1]=true
// 【复杂度分析】
// 时间复杂度：O(m log m + q log q + (m + q) alpha(n))；空间复杂度：O(n + q)，m 为边数，q 为查询数。
// ============================================================================

func distanceLimitedPathsExist(n int, edgeList [][]int, queries [][]int) []bool {
	p := make([]int, n)
	for i := range p {
		p[i] = i
	}
	// 将所有边按边权升序排列
	sort.Slice(edgeList, func(i, j int) bool { return edgeList[i][2] < edgeList[j][2] })
	var find func(int) int
	find = func(x int) int {
		if p[x] != x {
			p[x] = find(p[x])
		}
		// 按查询 limit 升序排列查询下标 qid
		return p[x]
	}
	m := len(queries)
	qid := make([]int, m)
	// 将边权严格小于 limit 的边依次合并进并查集
	ans := make([]bool, m)
	for i := range qid {
		qid[i] = i
	}
	sort.Slice(qid, func(i, j int) bool { return queries[qid[i]][2] < queries[qid[j]][2] })
	j := 0
	for _, i := range qid {
		a, b, limit := queries[i][0], queries[i][1], queries[i][2]
		for j < len(edgeList) && edgeList[j][2] < limit {
			u, v := edgeList[j][0], edgeList[j][1]
			p[find(u)] = find(v)
			j++
		}
		ans[i] = find(a) == find(b)
	}
	return ans
}