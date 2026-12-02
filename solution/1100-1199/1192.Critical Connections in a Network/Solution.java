// clang-format off
// ============================================================================
// 1192. 查找集群内的关键连接 - 方法一：Tarjan 算法求桥
// 【算法思路】
// 1. 关键连接即无向连通图中的「桥」：移除该边后图不再连通。构建邻接表后执行一次 Tarjan DFS，记录每个节点的访问时间戳 dfn[u] 与其子树能回溯到的最小时间戳 low[u]。
// 2. 遍历邻居 b 时跳过父节点 fa；若 b 未访问则递归并用 low[b] 更新 low[a]，若 low[b] > dfn[a] 说明 b 子树无法绕过边 (a, b) 回到 a 或更早祖先，故 (a, b) 为桥；若 b 已访问则用 dfn[b] 更新 low[a]。
// 【图示推演】
// n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
// DFS 0->1->2: dfn=[1,2,3,_], 2 通过返祖边连回 0 -> low[2]=1, low[1]=1
// 从 1 递归 3: dfn[3]=4, low[3]=4
// 回溯至 1: low[3]=4 > dfn[1]=2 -> 边 [1, 3] 为桥
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为节点数，m 为边数；空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
    private int now;
    private List<Integer>[] g;
    private List<List<Integer>> ans = new ArrayList<>();
    private int[] dfn;
    private int[] low;

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        dfn = new int[n];
        low = new int[n];
        for (var e : connections) {
            int a = e.get(0), b = e.get(1);
            g[a].add(b);
            g[b].add(a);
        }
        tarjan(0, -1);
        return ans;
    }

    private void tarjan(int a, int fa) {
        // 分配时间戳并初始化 dfn[a] 与 low[a]
        dfn[a] = low[a] = ++now;
        for (int b : g[a]) {
            if (b == fa) {
                continue;
            }
            if (dfn[b] == 0) {
                tarjan(b, a);
                low[a] = Math.min(low[a], low[b]);
                // 判定树边 (a, b) 是否为桥
                if (low[b] > dfn[a]) {
                    ans.add(List.of(a, b));
                }
            } else {
                // 遇到已访问的非父节点，用 dfn[b] 更新 low[a]
                low[a] = Math.min(low[a], dfn[b]);
            }
        }
    }
}