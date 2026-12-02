// clang-format off
// ============================================================================
// 1466. 重新规划路线 - 方法一：DFS
// 【算法思路】
// 忽略边方向后所有城市构成一棵树。要使所有城市都能到达 0，等价于从 0 出发向外遍历时，每条原方向指向外部的边都必须反转。
// 建无向邻接表：对原边 a -> b，存 (b, 1) 表示沿此方向走需反转 1 次，存 (a, 0) 表示无需反转；从 0 开始 DFS 累加边权即可。
// 【图示推演】
// n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
// 0 -> 1(权1) -> 3(权1) -> 2(权0): 累加 1 + 1 + 0 = 2
// 0 -> 4(权0) -> 5(权1):          累加 0 + 1 = 1
// 总计需要变更方向的路线数 = 2 + 1 = 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]>[] g;

    public int minReorder(int n, int[][] connections) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : connections) {
            int a = e[0], b = e[1];
            // 建图：原方向边权为 1，反方向边权为 0
            g[a].add(new int[] {b, 1});
            g[b].add(new int[] {a, 0});
        }
        return dfs(0, -1);
    }

    private int dfs(int a, int fa) {
        int ans = 0;
        for (var e : g[a]) {
            int b = e[0], c = e[1];
            // 树形 DFS 通过判断 b != fa 避免重复访问
            if (b != fa) {
                // 累加边权与递归子树的结果
                ans += c + dfs(b, a);
            }
        }
        return ans;
    }
}
