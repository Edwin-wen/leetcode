// clang-format off
// ============================================================================
// 1042. 不邻接植花 - 方法一：枚举
//
// 【算法思路】
// 每个花园最多只有 3 条相邻路径，而可选的花共有 4 种，因此按任意顺序逐个给花园染色时，其邻居最多占用 3 种颜色，必然至少剩余 1 种可用颜色，无需回溯。
// 先根据 paths 构建无向邻接表 g，随后依次遍历每个花园 x，标记其所有相邻花园已使用的颜色，从 1~4 中选取第一个未使用的颜色填入 ans[x] 即可。
//
// 【图示推演】
// 示例：n = 3, paths = [[1,2],[2,3],[3,1]]（下标转 0-based）
// 花园 0：邻居无色 -> 选颜色 1
// 花园 1：邻居 {0:1} -> 选颜色 2
// 花园 2：邻居 {0:1, 1:2} -> 选颜色 3 => 返回 [1, 2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，其中 n 为花园数，m 为路径数，建图与着色均为线性时间。
// - 空间复杂度：O(n + m)，用于存储无向图的邻接表。
// ============================================================================
// clang-format on

class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var p : paths) {
            int x = p[0] - 1, y = p[1] - 1;
            // 构建 0-based 无向邻接表
            g[x].add(y);
            g[y].add(x);
        }
        int[] ans = new int[n];
        boolean[] used = new boolean[5];
        for (int x = 0; x < n; ++x) {
            Arrays.fill(used, false);
            for (int y : g[x]) {
                // 标记与当前花园相邻的所有花园已使用的颜色
                used[ans[y]] = true;
            }
            for (int c = 1; c < 5; ++c) {
                if (!used[c]) {
                    // 度数不超过 3，必能在 1~4 中找到未使用的颜色
                    ans[x] = c;
                    break;
                }
            }
        }
        return ans;
    }
}