// clang-format off
// ============================================================================
// 2123. 使矩阵中的 1 互不相邻的最小操作数 - 方法一：匈牙利算法
// 【题目描述】
// 给你一个 下标从 0 开始 的矩阵 grid。每次操作，你可以把 grid 中的 一个 1 变成 0 。
//
// 如果一个矩阵中，没有 1 与其它的 1 四连通（也就是说所有 1 在上下左右四个方向上不能与其他 1 相邻），那么该矩阵就是 完全独立 的。
//
// 请返回让 grid 成为 完全独立 的矩阵的 最小操作数。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: grid = [[1,1,0],[0,1,1],[1,1,1]]
// 输出: 3
// 解释: 可以进行三次操作（把 grid[0][1], grid[1][2] 和 grid[2][1] 变成 0）。
// 操作后的矩阵中的所有的 1 与其它 1 均不相邻，因此矩阵是完全独立的。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: grid = [[0,0,0],[0,0,0],[0,0,0]]
// 输出: 0
// 解释: 矩阵中没有 1，此时矩阵也是完全独立的，因此无需操作，返回 0。
//
// 示例 3:
//
// [图示见题面]
//
// 输入: grid = [[0,1],[1,0]]
// 输出: 0
// 解释: 矩阵中的所有的 1 与其它 1 均不相邻，已经是完全独立的，因此无需操作，返回 0。
//
// 提示:
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 300
//
// - grid[i][j] 是 0 或者 1.
//
// 【算法思路】
// 将矩阵中所有值为 1 的格子视为顶点，四连通相邻的 1 之间连边；按坐标和 (i + j) 的奇偶性可将顶点划分为左右两部，构成二分图。
// 消除所有相邻的 1 等价于求二分图的最小点覆盖，由 König 定理知最小点覆盖数等于最大匹配数；使用匈牙利算法对左侧（奇偶和为 1）的每个 1 寻找增广路，最大匹配数即为最少操作数。
// 【图示推演】
// 以 grid = [[1,1,0],[0,1,1],[1,1,1]] 为例，按 (i+j)%2 划分二分图：
//   左部 (奇数格 1): (0,1)=1, (1,2)=5, (2,1)=7
//   右部 (偶数格 1): (0,0)=0, (1,1)=4, (2,0)=6, (2,2)=8
//   匈牙利算法增广匹配: 1-0, 5-4, 7-6 -> 最大匹配数 = 3，最少操作 3 次
// 【复杂度分析】
// 时间复杂度：O(V * E)，空间复杂度：O(V + E)，其中 V 为矩阵中 1 的个数，E 为相邻 1 对的边数。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, List<Integer>> g = new HashMap<>();
    private Set<Integer> vis = new HashSet<>();
    private int[] match;

    public int minimumOperations(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 仅从 (i + j) 为奇数的 1 出发向相邻的 1 连边，构建二分图
                if ((i + j) % 2 == 1 && grid[i][j] == 1) {
                    int x = i * n + j;
                    if (i < m - 1 && grid[i + 1][j] == 1) {
                        g.computeIfAbsent(x, z -> new ArrayList<>()).add(x + n);
                    }
                    if (i > 0 && grid[i - 1][j] == 1) {
                        g.computeIfAbsent(x, z -> new ArrayList<>()).add(x - n);
                    }
                    if (j < n - 1 && grid[i][j + 1] == 1) {
                        g.computeIfAbsent(x, z -> new ArrayList<>()).add(x + 1);
                    }
                    if (j > 0 && grid[i][j - 1] == 1) {
                        g.computeIfAbsent(x, z -> new ArrayList<>()).add(x - 1);
                    }
                }
            }
        }
        match = new int[m * n];
        Arrays.fill(match, -1);
        int ans = 0;
        for (int i : g.keySet()) {
            // 依次为每个左部点寻找增广路，每轮清空访问标记
            ans += find(i);
            vis.clear();
        }
        return ans;
    }

    private int find(int i) {
        for (int j : g.get(i)) {
            if (vis.add(j)) {
                // 若右部点 j 未匹配或其原匹配点能找到新增广路，则更新匹配
                if (match[j] == -1 || find(match[j]) == 1) {
                    match[j] = i;
                    return 1;
                }
            }
        }
        return 0;
    }
}