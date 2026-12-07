// clang-format off
// ============================================================================
// 3807. 修复边以遍历图的最小成本 - 方法一：二分查找 + BFS
// 【算法思路】
// 预算 money 越大，可修复的边越多，从 0 到 n - 1 的最短边数越容易不超过 k，可行性具备单调性。
// 最小可行成本必然等于某条边的修复权值，因此先将 edges 按边权升序排序，再对边下标进行二分查找。
// 对每个二分中点 mid，用前 mid + 1 条边建图并执行按层 BFS，判断 0 到 n - 1 的最少边数是否不超过 k。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,10],[1,2,10],[0,2,100]], k = 1
// 按权值排序：edges[0]=(0,1,10), edges[1]=(1,2,10), edges[2]=(0,2,100)
// 二分过程 [l=0, r=2]：
//   mid=1 (cost=10): 仅含边 0-1-2，0->2 最短路 2 > k=1 -> 不可行，l = 2
//   结束 l=r=2，验证 check(2) (cost=100): 含边 0-2，0->2 最短路 1 <= 1 -> 可行
// 返回 edges[2][2] = 100
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，空间复杂度：O(m + n)，其中 n 为节点数，m 为边数。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private int[][] edges;
    private int k;

    public int minCost(int n, int[][] edges, int k) {
        this.n = n;
        this.edges = edges;
        this.k = k;
        // 将边按修复成本从小到大排序
        Arrays.sort(edges, (a, b) -> a[2] - b[2]);
        int l = 0, r = edges.length - 1;
        while (l < r) {
            // 在边下标范围内二分寻找最小可行成本
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 对二分结果做最终校验，不可达时返回 -1
        return check(l) ? edges[l][2] : -1;
    }

    private boolean check(int idx) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        // 将前 idx + 1 条边加入邻接表进行可行性验证
        for (int i = 0; i <= idx; ++i) {
            int u = edges[i][0], v = edges[i][1];
            g[u].add(v);
            g[v].add(u);
        }
        List<Integer> q = new ArrayList<>();
        q.add(0);
        int dist = 0;
        boolean[] vis = new boolean[n];
        vis[0] = true;
        while (!q.isEmpty()) {
            List<Integer> nq = new ArrayList<>();
            for (int u : q) {
                if (u == n - 1) {
                    // BFS 首次扩展到终点 n - 1 时返回当前层数是否不超过 k
                    return dist <= k;
                }
                for (int v : g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        nq.add(v);
                    }
                }
            }
            q = nq;
            ++dist;
        }
        return false;
    }
}
