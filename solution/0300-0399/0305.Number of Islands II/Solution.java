// clang-format off
// ============================================================================
// 305. 岛屿数量 II - 方法一：并查集动态维护连通分量
//
// 【题目描述】
// 给你一个大小为 m x n 的二维二进制网格 grid 。网格表示一个地图，其中，0 表示水，1 表示陆地。最初，grid 中的所有单元格都是水单元格（即，所有单元格都是 0）。
//
// 可以通过执行 addLand 操作，将某个位置的水转换成陆地。给你一个数组 positions ，其中 positions[i] = [r_i, c_i] 是要执行第 i 次操作的位置 (r_i, c_i) 。
//
// 返回一个整数数组 answer ，其中 answer[i] 是将单元格 (r_i, c_i) 转换为陆地后，地图中岛屿的数量。
//
// 岛屿 的定义是被「水」包围的「陆地」，通过水平方向或者垂直方向上相邻的陆地连接而成。你可以假设地图网格的四边均被无边无际的「水」所包围。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：m = 3, n = 3, positions = [[0,0],[0,1],[1,2],[2,1]]
// 输出：[1,1,2,3]
// 解释：
// 起初，二维网格 grid 被全部注入「水」。（0 代表「水」，1 代表「陆地」）
// - 操作 #1：addLand(0, 0) 将 grid[0][0] 的水变为陆地。此时存在 1 个岛屿。
// - 操作 #2：addLand(0, 1) 将 grid[0][1] 的水变为陆地。此时存在 1 个岛屿。
// - 操作 #3：addLand(1, 2) 将 grid[1][2] 的水变为陆地。此时存在 2 个岛屿。
// - 操作 #4：addLand(2, 1) 将 grid[2][1] 的水变为陆地。此时存在 3 个岛屿。
//
// 示例 2：
//
// 输入：m = 1, n = 1, positions = [[0,0]]
// 输出：[1]
//
// 提示：
//
// - 1 <= m, n, positions.length <= 10^4
//
// - 1 <= m * n <= 10^4
//
// - positions[i].length == 2
//
// - 0 <= r_i < m
//
// - 0 <= c_i < n
//
// 进阶：你可以设计一个时间复杂度 O(k log(mn)) 的算法解决此问题吗？（其中 k == positions.length）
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