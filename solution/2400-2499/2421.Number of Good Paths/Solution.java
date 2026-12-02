// clang-format off
// ============================================================================
// 2421. 好路径的数目 - 方法一：按点权排序 + 并查集
// 【算法思路】
// 好路径要求两端点值相同，且路径上所有节点值均不超过两端点值。将所有节点按点权 vals[i] 从小到大排序，逐个将节点激活并合并到并查集中。
// 处理节点 a（点权 v）时，仅考虑点权 <= v 的相邻节点 b：若 a 与 b 尚未连通，则两个连通块中所有点权恰为 v 的节点两两之间都会形成一条新的好路径，贡献 size[pa][v] * size[pb][v]，随后合并连通块并累加该点权计数。初始答案计入 n 条单点路径。
// 【图示推演】
// 以 vals = [1, 3, 2, 1, 3], edges = [[0,1],[0,2],[2,3],[2,4]] 为例：
//   初始单点路径 ans = 5；按点权升序处理：0(1), 3(1), 2(2), 1(3), 4(3)
//   处理 2(2): 合并邻接点 0(1), 3(1)，连通块 {0,2,3} 中值为 2 的只有节点 2，贡献 0
//   处理 1(3): 合并邻接点 0(1)，连通块 {0,1,2,3} 中值为 3 的有 {1}
//   处理 4(3): 合并邻接点 2(2)，两侧值为 3 的个数为 1 * 1 = 1 -> ans = 5 + 1 = 6
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，并查集合并每条边仅触发常数次。
// 空间复杂度：O(n)，用于存储邻接表、并查集及各连通块的点权计数。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public int numberOfGoodPaths(int[] vals, int[][] edges) {
        int n = vals.length;
        p = new int[n];
        int[][] arr = new int[n][2];
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        Map<Integer, Map<Integer, Integer>> size = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            arr[i] = new int[] {vals[i], i};
            size.computeIfAbsent(i, k -> new HashMap<>()).put(vals[i], 1);
        }
        // 将所有节点按点权升序排序
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        int ans = n;
        for (var e : arr) {
            int v = e[0], a = e[1];
            for (int b : g[a]) {
                // 忽略点权大于当前值 v 的相邻节点
                if (vals[b] > v) {
                    continue;
                }
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    // 合并不同连通块时，累加两端值为 v 的节点数之积
                    ans += size.get(pa).getOrDefault(v, 0) * size.get(pb).getOrDefault(v, 0);
                    p[pa] = pb;
                    size.get(pb).put(
                        v, size.get(pb).getOrDefault(v, 0) + size.get(pa).getOrDefault(v, 0));
                }
            }
        }
        return ans;
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}