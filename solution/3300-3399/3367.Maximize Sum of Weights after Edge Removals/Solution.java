// clang-format off
// ============================================================================
// 3367. 移除边之后的权重最大和 - 方法一：树形 DP + 贪心
// 【算法思路】
// 无向树删边后要求每个节点度数不超过 k，等价于对每个子树维护两种状态：a 表示父边不保留（当前节点最多连 k 条孩子边）时的最大权和，b 表示父边已保留（当前节点最多再连 k-1 条孩子边）时的最大权和。
// 先累加所有孩子不连父边的最优值 s = sum(a)，若连上某条边 (u, v, w) 则净增量为 d = w + b - a；仅保留 d > 0 的增量并降序排序，分别取前 k 个与前 k-1 个累加即可。
// 【图示推演】
// 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
// 树结构: 0 ──(4)── 1
//         └──(2)── 2 ──(12)── 3
//                  └──(6)─── 4
// 节点 2: 孩子增量 [12, 6]，k=2 -> a=18(选2条), b=12(选1条)
// 节点 0: 基准 s=0+18=18，孩子增量: 边(0,1)->4, 边(0,2)->2+12-18=-4(舍弃)
// 最终节点 0: a=18+4=22, b=18+4=22 -> 返回 max(22, 22) = 22
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点的正增量列表排序总计不超过 O(n log n)。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]>[] g;
    private int k;

    public long maximizeSumOfWeights(int[][] edges, int k) {
        this.k = k;
        int n = edges.length + 1;
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        var ans = dfs(0, -1);
        return Math.max(ans[0], ans[1]);
    }

    // 后序 DFS 返回数组 [不连父边最大权和, 连父边最大权和]
    private long[] dfs(int u, int fa) {
        long s = 0;
        List<Long> t = new ArrayList<>();
        for (var e : g[u]) {
            int v = e[0], w = e[1];
            if (v == fa) {
                continue;
            }
            var res = dfs(v, u);
            s += res[0];
            // 计算保留当前孩子边的净增量，正值加入候选列表
            long d = w + res[1] - res[0];
            if (d > 0) {
                t.add(d);
            }
        }
        // 按增量降序排序，贪心选取前 k-1 条与第 k 条
        t.sort(Comparator.reverseOrder());
        for (int i = 0; i < Math.min(t.size(), k - 1); ++i) {
            s += t.get(i);
        }
        return new long[] {s + (t.size() >= k ? t.get(k - 1) : 0), s};
    }
}
