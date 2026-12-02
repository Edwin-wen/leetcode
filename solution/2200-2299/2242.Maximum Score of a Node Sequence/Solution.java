// clang-format off
// ============================================================================
// 2242. 节点序列的最大得分 - 方法一：枚举中间边 + 保留前三大邻居
// 【算法思路】
// 长度为 4 的合法路径形如 c - a - b - d，其中 (a, b) 为中间边，c 是 a 的邻居，d 是 b 的邻居，且四点互不相同。
// 枚举每条边 (a, b) 作为中间边时，为避免 c 与 b 或 d 冲突，每个节点至多只需要保留分数最高的 3 个邻居即可保证存在最优无冲突组合。
// 预处理每个节点的前三大邻居后，遍历所有边 (a, b) 并枚举 c in g[a]、d in g[b]，验证四点互异后更新最大得分和。
// 【图示推演】
// 路径结构：c —— a —— b —— d
//   g[a] 仅保留得分前 3 的邻居，g[b] 仅保留得分前 3 的邻居
//   枚举每条边 (a, b)，组合数至多 3 * 3 = 9 种：
//     若 c != b 且 c != d 且 a != d，则更新 ans = max(ans, scores[a]+scores[b]+scores[c]+scores[d])。
// 【复杂度分析】
// 时间复杂度：O(n + m log m)（使用 nlargest 为 O(n + m)），其中 n 为点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储图的邻接表。
// ============================================================================
// clang-format on

class Solution {
    public int maximumScore(int[] scores, int[][] edges) {
        int n = scores.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        for (int i = 0; i < n; ++i) {
            // 按节点分数降序排列每个节点的邻居，仅保留前 3 个候选
            g[i].sort((a, b) -> scores[b] - scores[a]);
            g[i] = g[i].subList(0, Math.min(3, g[i].size()));
        }
        int ans = -1;
        for (int[] e : edges) {
            // 枚举每条无向边 (a, b) 作为长度 4 路径的中间边
            int a = e[0], b = e[1];
            for (int c : g[a]) {
                for (int d : g[b]) {
                    // 确保四个节点 a, b, c, d 互不相同后更新最大得分
                    if (c != b && c != d && a != d) {
                        int t = scores[a] + scores[b] + scores[c] + scores[d];
                        ans = Math.max(ans, t);
                    }
                }
            }
        }
        return ans;
    }
}