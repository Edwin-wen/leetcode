// clang-format off
// ============================================================================
// 305. 岛屿数量 II - 方法一：并查集动态维护连通分量
//
// 【算法思路】
// 网格初始全为水，随着 addLand 操作逐步将坐标 (i, j) 变成陆地，需要实时返回当前岛屿连通块数量 cnt。
// 使用并查集（带路径压缩与按集合大小合并）维护所有陆地格子（将二维坐标 (i, j) 映射为一维编号 i * n + j）。
// 每次操作处理坐标 (i, j)：
// 1. 若 grid[i][j] 已是陆地，则重复添加不改变连通结构，直接记录当前 cnt；
// 2. 否则标记 grid[i][j] = 1，新陆地自成一岛令 cnt++，随后检查上下左右四个邻居：若邻格在界内且也是陆地，尝试用并查集合并两者；每成功合并两个原本不同的连通块，岛屿数 cnt--。
//
// 【图示推演】
// 示例：m = 3, n = 3, positions = [[0,0], [0,1], [1,2], [2,1]]
// add(0,0): cnt=1, 无陆地邻居 -> ans=[1]
// add(0,1): cnt=2, 邻格(0,0)是陆地且合并成功 -> cnt=1 -> ans=[1, 1]
// add(1,2): cnt=2, 四邻无陆地 -> ans=[1, 1, 2]
// add(2,1): cnt=3, 四邻无陆地 -> ans=[1, 1, 2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(k * α(mn))，k 为 positions 长度，每次最多触发 4 次并查集操作，α 为反阿克曼函数。
// - 空间复杂度：O(mn)，网格标记数组与并查集父指针、大小数组均需 O(mn) 空间。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        // 递归路径压缩查找所属连通块代表元
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    // 合并两节点所属岛屿，若原本不连通则返回 true
    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        int[][] grid = new int[m][n];
        UnionFind uf = new UnionFind(m * n);
        int[] dirs = {-1, 0, 1, 0, -1};
        int cnt = 0;
        List<Integer> ans = new ArrayList<>();
        for (var p : positions) {
            int i = p[0], j = p[1];
            // 若当前位置已经变为陆地，直接输出现有岛屿数
            if (grid[i][j] == 1) {
                ans.add(cnt);
                continue;
            }
            grid[i][j] = 1;
            ++cnt;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                // 枚举四邻已有陆地，尝试通过并查集合并并相应减少计数
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1
                    && uf.union(i * n + j, x * n + y)) {
                    --cnt;
                }
            }
            ans.add(cnt);
        }
        return ans;
    }
}