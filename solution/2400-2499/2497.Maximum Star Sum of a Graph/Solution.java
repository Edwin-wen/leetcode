// clang-format off
// ============================================================================
// 2497. 图中最大星和 - 方法一：贪心 + 邻接表排序
// 【算法思路】
// 星图由一个中心节点和至多 k 条邻接边组成，为了最大化星和，负权或零权邻居绝对不应该选入星图。
// 建图时仅将正权邻居的值加入邻接表 g[i]，随后将每个节点的正权邻居列表按降序排序。
// 枚举每个节点 i 作为星图中心，将 vals[i] 与前 min(len(g[i]), k) 个最大正权邻居之和相加，取所有中心的最大值即为答案。
// 【图示推演】
// 示例: vals = [1, 2, 3, 4, 10, -10, -20], k = 2
// 中心 3 (vals[3]=4) 的正权邻居: [vals[1]=2, vals[4]=10] -> 降序 [10, 2]
// 取前 2 个正权邻居: 4 + 10 + 2 = 16
// 枚举所有中心节点后，最大星和为 16。
// 【复杂度分析】
// 时间复杂度：O(n + m log m)，其中 n 为节点数，m 为边数，所有邻接表排序总耗时 O(m log m)。
// 空间复杂度：O(n + m)，存储正权邻接表占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, key -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            // 只将正权邻居加入邻接表
            if (vals[b] > 0) {
                g[a].add(vals[b]);
            }
            if (vals[a] > 0) {
                g[b].add(vals[a]);
            }
        }
        for (var e : g) {
            // 按邻居节点值降序排序
            Collections.sort(e, (a, b) -> b - a);
        }
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; ++i) {
            int v = vals[i];
            // 枚举中心 i，贪心累加前 k 个最大正权邻居
            for (int j = 0; j < Math.min(g[i].size(), k); ++j) {
                v += g[i].get(j);
            }
            ans = Math.max(ans, v);
        }
        return ans;
    }
}