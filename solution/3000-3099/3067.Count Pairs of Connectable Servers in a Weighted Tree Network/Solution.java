// clang-format off
// ============================================================================
// 3067. 在带权树网络中统计可连接服务器对数目 - 方法一：枚举 + DFS
//
// 【题目描述】
// 给你一棵无根带权树，树中总共有 n 个节点，分别表示 n 个服务器，服务器从 0 到 n - 1 编号。同时给你一个数组 edges ，其中 edges[i] = [a_i, b_i, weight_i] 表示节点 a_i 和 b_i 之间有一条双向边，边的权值为 weight_i 。再给你一个整数 signalSpeed 。
//
// 如果两台服务器 a 和 b 是通过服务器 c 可连接的，则：
//
// - a < b ，a != c 且 b != c 。
//
// - 从 c 到 a 的距离是可以被 signalSpeed 整除的。
//
// - 从 c 到 b 的距离是可以被 signalSpeed 整除的。
//
// - 从 c 到 b 的路径与从 c 到 a 的路径没有任何公共边。
//
// 请你返回一个长度为 n 的整数数组 count ，其中 count[i] 表示通过服务器 i 可连接 的服务器对的 数目 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [[0,1,1],[1,2,5],[2,3,13],[3,4,9],[4,5,2]], signalSpeed = 1
// 输出：[0,4,6,6,4,0]
// 解释：由于 signalSpeed 等于 1 ，count[c] 等于所有从 c 开始且没有公共边的路径对数目。
// 在输入图中，count[c] 等于服务器 c 左边服务器数目乘以右边服务器数目。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [[0,6,3],[6,5,3],[0,3,1],[3,2,7],[3,1,6],[3,4,2]], signalSpeed = 3
// 输出：[2,0,0,0,0,0,2]
// 解释：通过服务器 0 ，有 2 个可连接服务器对(4, 5) 和 (4, 6) 。
// 通过服务器 6 ，有 2 个可连接服务器对 (4, 5) 和 (0, 5) 。
// 所有服务器对都必须通过服务器 0 或 6 才可连接，所以其他服务器对应的可连接服务器对数目都为 0 。
//
// 提示：
//
// - 2 <= n <= 1000
//
// - edges.length == n - 1
//
// - edges[i].length == 3
//
// - 0 <= a_i, b_i < n
//
// - edges[i] = [a_i, b_i, weight_i]
//
// - 1 <= weight_i <= 10^6
//
// - 1 <= signalSpeed <= 10^6
//
// - 输入保证 edges 构成一棵合法的树。
//
// 【算法思路】
// 固定中转服务器 a 为根后，两条路径没有公共边等价于两个端点分别位于 a 的不同子树中。
// 先建无向带权邻接表 g，再枚举每个节点 a 作为中转点：
// 对 a 的每个邻居 b，用 DFS 统计 b 所在子树中到 a 的距离能被 signalSpeed 整除的节点数 t。
// 记此前已处理子树中合法节点总数为 s，则当前子树与之前子树的配对数为 s * t，
// 累加到 ans[a] 后更新 s += t。
//
// 【图示推演】
// 设中转点 a 有三个分支，各分支内距离整除 signalSpeed 的节点数分别为 2, 3, 1：
//   分支 1 (t=2): ans[a] += 0 * 2 = 0, s = 2
//   分支 2 (t=3): ans[a] += 2 * 3 = 6, s = 5
//   分支 3 (t=1): ans[a] += 5 * 1 = 5, s = 6
// 合计 ans[a] = 11（即 2*3 + 2*1 + 3*1）。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为节点数，枚举 n 个中转点，每次遍历整棵树 O(n)。
// 空间复杂度：O(n)，邻接表与递归栈所需空间。
// ============================================================================
// clang-format on

class Solution {
    private int signalSpeed;
    private List<int[]>[] g;

    public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
        int n = edges.length + 1;
        g = new List[n];
        this.signalSpeed = signalSpeed;
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1], w = e[2];
            g[a].add(new int[] {b, w});
            g[b].add(new int[] {a, w});
        }
        int[] ans = new int[n];
        for (int a = 0; a < n; ++a) {
            int s = 0;
            for (var e : g[a]) {
                int b = e[0], w = e[1];
                int t = dfs(b, a, w);
                // 当前分支的 t 个合法节点与此前分支累计的 s 个节点两两配对
                ans[a] += s * t;
                s += t;
            }
        }
        return ans;
    }

    private int dfs(int a, int fa, int ws) {
        // 若当前节点到中转点距离能被 signalSpeed 整除则计数为 1
        int cnt = ws % signalSpeed == 0 ? 1 : 0;
        for (var e : g[a]) {
            int b = e[0], w = e[1];
            // 向子节点递归遍历，避免回走父节点
            if (b != fa) {
                cnt += dfs(b, a, ws + w);
            }
        }
        return cnt;
    }
}
