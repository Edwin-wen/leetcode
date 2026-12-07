// ============================================================================
// 2812. 找出最安全路径 - 方法一：多源 BFS + 排序 + 并查集
//
// 【算法思路】
// 若起点 (0, 0) 或终点 (n - 1, n - 1) 存在小偷，安全系数直接为 0。
// 将所有小偷所在单元格作为起点执行多源 BFS，计算出每个单元格 (i, j) 到最近小偷的曼哈顿距离 dist[i][j]。
// 将所有单元格按 dist 从大到小排序，依次遍历并把当前格与四周 dist >= d 的相邻格在并查集中合并；首次使起点与终点连通时的 d 即为最大安全系数。
//
// 【图示推演】
// grid = [[0,0,1],[0,0,0],[0,0,0]]
// 多源 BFS 得到 dist 矩阵:
//   [2, 1, 0]
//   [3, 2, 1]
//   [4, 3, 2]
// 按 dist 降序合并: 4 -> 3 -> 2 时，路径 (0,0)-(1,0)-(2,0)-(2,1)-(2,2) 连通
// 起点与终点首次连通时 d = 2，返回 2
//
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)，其中 n 为网格边长。
// ============================================================================

public class Solution {
    public int MaximumSafenessFactor(IList<IList<int>> grid) {
        int n = grid.Count;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) {
            return 0;
        }

        int inf = 1 << 30;
        int[,] dist = new int[n, n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i, j] = inf;
            }
        }

        Queue<(int x, int y)> q = new Queue<(int x, int y)>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dist[i, j] = 0;
                    // 将所有小偷位置作为多源 BFS 起点入队
                    q.Enqueue((i, j));
                }
            }
        }

        int[] dirs = new int[] { -1, 0, 1, 0, -1 };

        while (q.Count > 0) {
            var (i, j) = q.Dequeue();

            for (int k = 0; k < 4; k++) {
                int x = i + dirs[k];
                int y = j + dirs[k + 1];

                if (x >= 0 && x < n && y >= 0 && y < n && dist[x, y] == inf) {
                    // 松弛并记录相邻格子到最近小偷的曼哈顿距离
                    dist[x, y] = dist[i, j] + 1;
                    q.Enqueue((x, y));
                }
            }
        }

        List<(int d, int i, int j)> t = new List<(int d, int i, int j)>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                t.Add((dist[i, j], i, j));
            }
        }

        t.Sort((a, b) => b.d.CompareTo(a.d));

        UnionFind uf = new UnionFind(n * n);

        foreach (var (d, i, j) in t) {
            for (int k = 0; k < 4; k++) {
                int x = i + dirs[k];
                int y = j + dirs[k + 1];

                // 按距离降序激活格子，与安全距离不小于 d 的邻居合并
                if (x >= 0 && x < n && y >= 0 && y < n && dist[x, y] >= d) {
                    uf.Union(i * n + j, x * n + y);
                }
            }

            // 起点与终点首次连通时，当前 d 即为最大安全系数
            if (uf.Find(0) == uf.Find(n * n - 1)) {
                return d;
            }
        }

        return 0;
    }
}

public class UnionFind {
    public int[] p;

    public UnionFind(int n) {
        p = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = i;
        }
    }

    public int Find(int x) {
        if (p[x] != x) {
            p[x] = Find(p[x]);
        }
        return p[x];
    }

    public bool Union(int a, int b) {
        int pa = Find(a);
        int pb = Find(b);
        if (pa == pb) {
            return false;
        }
        p[pa] = pb;
        return true;
    }
}