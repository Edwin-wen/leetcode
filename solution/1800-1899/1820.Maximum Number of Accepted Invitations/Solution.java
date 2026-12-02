// clang-format off
// ============================================================================
// 1820. 最多邀请的个数 - 方法一：匈牙利算法（二分图最大匹配）
//
// 【算法思路】
// 男孩集合与女孩集合构成二分图，grid[i][j] == 1 表示男孩 i 与女孩 j 之间存在无向边，问题即求二分图最大匹配。
// 使用匈牙利算法：维护 match[j] 表示女孩 j 当前匹配的男孩编号（初始为 -1）。
// 依次为每个男孩 i 清空本轮访问标记 vis 并执行 DFS 寻找增广路：尝试每个可邀请且未访问的女孩 j，
// 若女孩 j 尚未匹配，或其原配 match[j] 能腾出位置找到新匹配，则将 match[j] 更新为 i 并返回成功。
//
// 【图示推演】
// 示例: grid = [[1,1,1], [1,0,1], [0,0,1]]
//   男孩 0 -> 匹配女孩 0 (match=[0,-1,-1])
//   男孩 1 -> 女孩 0 已被占，男孩 0 改配女孩 1 -> 男孩 1 配女孩 0 (match=[1,0,-1])
//   男孩 2 -> 匹配女孩 2 (match=[1,0,2])
// 最大匹配数为 3。
//
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n)) 最坏（网格边数 E <= mn，共 m 次增广搜索）。
// 空间复杂度：O(n)，存储 match 与 vis 数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[][] grid;
    private boolean[] vis;
    private int[] match;
    private int n;

    public int maximumInvitations(int[][] grid) {
        int m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        vis = new boolean[n];
        match = new int[n];
        Arrays.fill(match, -1);
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            // 每轮增广搜索前重置女孩访问标记
            Arrays.fill(vis, false);
            // 为男孩 i 寻找增广路并累加最大匹配数
            if (find(i)) {
                ++ans;
            }
        }
        return ans;
    }

    private boolean find(int i) {
        for (int j = 0; j < n; ++j) {
            if (grid[i][j] == 1 && !vis[j]) {
                vis[j] = true;
                // 若女孩 j 未匹配或其原配能找到新对象，则增广成功
                if (match[j] == -1 || find(match[j])) {
                    match[j] = i;
                    return true;
                }
            }
        }
        return false;
    }
}