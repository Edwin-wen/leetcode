// ============================================================================
// 3608. 包含 K 个连通分量需要的最小时间 - 方法一：并查集
//
// 【算法思路】
// 正面随时间推移不断删边难以直接用并查集维护，因此将过程倒流：将所有边按移除时间升序排序，再从时间最大的边开始逆序加回图中。
// 初始时图中无边，连通分量数 cnt = n。每成功合并两个不同连通分量，cnt 减 1。
// 一旦 cnt 首次严格小于 k，说明若保留当前边（即 t 小于当前边的时间），连通分量数就不足 k，因此必须移除当前边，当前边的时间 t 即为最小时间；若全部边加完后 cnt 仍 >= k，则返回 0。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2], [1,2,4]], k = 3 为例：
// 按时间降序加边，初始 cnt = 3
// 加入边 [1,2,4]：合并 1 与 2，cnt = 2 < 3 -> 立即返回 t = 4
// 说明在 t = 4 移除 [1,2] 及更早边后，图恰好有 3 个连通分量
//
// 【复杂度分析】
// 时间复杂度 O(m log m + m * alpha(n))，空间复杂度 O(n)，其中 n 为点数，m 为边数。
// ============================================================================

type UnionFind struct {
    p    []int
    size []int
}

func NewUnionFind(n int) *UnionFind {
    uf := &UnionFind{
        p:    make([]int, n),
        size: make([]int, n),
    }
    for i := 0; i < n; i++ {
        uf.p[i] = i
        uf.size[i] = 1
    }
    return uf
}

func (uf *UnionFind) find(x int) int {
    if uf.p[x] != x {
        uf.p[x] = uf.find(uf.p[x])
    }
    return uf.p[x]
}

func (uf *UnionFind) union(a, b int) bool {
    pa := uf.find(a)
    pb := uf.find(b)
    if pa == pb {
        return false
    }

    if uf.size[pa] > uf.size[pb] {
        uf.p[pb] = pa
        uf.size[pa] += uf.size[pb]
    } else {
        uf.p[pa] = pb
        uf.size[pb] += uf.size[pa]
    }
    return true
}

func minTime(n int, edges [][]int, k int) int {
    // 将所有边按移除时间升序排序，便于后续逆序加边
    sort.Slice(edges, func(i, j int) bool {
        return edges[i][2] < edges[j][2]
    })

    uf := NewUnionFind(n)
    cnt := n

    // 时间倒流：从最晚被移除的边开始依次合并连通分量
    for i := len(edges) - 1; i >= 0; i-- {
        u := edges[i][0]
        v := edges[i][1]
        t := edges[i][2]

        if uf.union(u, v) {
            cnt--
            // 连通分量数首次小于 k 时，当前边的时间即为必须移除的最小时间
            if cnt < k {
                return t
            }
        }
    }
    return 0
}
