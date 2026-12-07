// clang-format off
// ============================================================================
// 1192. 查找集群内的关键连接 - 方法一：Tarjan 算法求桥
// 【题目描述】
// 力扣数据中心有 n 台服务器，分别按从 0 到 n-1 的方式进行了编号。它们之间以 服务器到服务器 的形式相互连接组成了一个内部集群，连接是无向的。用 connections 表示集群网络，connections[i] = [a, b] 表示服务器 a 和 b 之间形成连接。任何服务器都可以直接或者间接地通过网络到达任何其他服务器。
//
// 关键连接 是在该集群中的重要连接，假如我们将它移除，便会导致某些服务器无法访问其他服务器。
//
// 请你以任意顺序返回该集群内的所有 关键连接 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
// 输出：[[1,3]]
// 解释：[[3,1]] 也是正确的。
//
// 示例 2:
//
// 输入：n = 2, connections = [[0,1]]
// 输出：[[0,1]]
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - n - 1 <= connections.length <= 10^5
//
// - 0 <= a_i, b_i <= n - 1
//
// - a_i != b_i
//
// - 不存在重复的连接
//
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