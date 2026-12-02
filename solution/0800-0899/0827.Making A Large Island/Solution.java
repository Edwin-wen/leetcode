// clang-format off
// ============================================================================
// 827. 最大人工岛 - 方法一：DFS 岛屿编号 + 枚举填海
// 【算法思路】
// 先遍历整个网格，用 DFS 给每座岛屿分配唯一编号 root（从 1 开始），在二维数组 p[i][j] 中记录每个陆地格子所属的岛屿编号，同时在 cnt[root] 中统计该岛屿的面积，并用最大单岛面积初始化答案 ans（处理全为 1 的情况）。
// 再遍历网格中每个值为 0 的水域格子，收集其上下左右四个相邻格子所属的岛屿编号放入哈希集合 s 去重（避免同一座岛屿被重复累加）。
// 将集合中所有相邻不同岛屿的面积相加再加 1（当前 0 变为 1），更新全局最大面积 ans。
// 【图示推演】
// 以 grid = [[1, 0], [0, 1]] 为例：
//   1. DFS 编号: (0,0) 属岛 1 (cnt[1]=1)，(1,1) 属岛 2 (cnt[2]=1)，初始 ans=1
//   2. 枚举 (0,1)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 1 + cnt[1] + cnt[2] = 3
//   3. 枚举 (1,0)=0: 四邻所属岛屿集合 s = {1, 2} -> 面积 = 3
//   最终返回 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个格子在 DFS 和枚举阶段各访问常数次。
// 空间复杂度：O(n^2)，用于岛屿编号矩阵 p、面积数组 cnt 和 DFS 递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int root;
    private int[] cnt;
    private int[][] p;
    private int[][] grid;
    private final int[] dirs = {-1, 0, 1, 0, -1};

    public int largestIsland(int[][] grid) {
        n = grid.length;
        p = new int[n][n];
        this.grid = grid;
        cnt = new int[n * n + 1];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1 && p[i][j] == 0) {
                    ++root;
                    // 对每座未访问的岛屿编号并计算其面积，更新 ans
                    ans = Math.max(ans, dfs(i, j));
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    Set<Integer> s = new HashSet<>();
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k];
                        int y = j + dirs[k + 1];
                        if (x >= 0 && x < n && y >= 0 && y < n) {
                            // 收集四邻所属岛屿编号到 HashSet 去重
                            s.add(p[x][y]);
                        }
                    }
                    int t = 1;
                    for (int x : s) {
                        t += cnt[x];
                    }
                    ans = Math.max(ans, t);
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j) {
        // DFS 染色标记岛屿编号并统计连通块大小
        p[i][j] = root;
        ++cnt[root];
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k];
            int y = j + dirs[k + 1];
            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 1 && p[x][y] == 0) {
                dfs(x, y);
            }
        }
        return cnt[root];
    }
}