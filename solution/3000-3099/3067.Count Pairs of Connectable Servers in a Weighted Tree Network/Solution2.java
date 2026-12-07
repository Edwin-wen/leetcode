// clang-format off
// ============================================================================
// 3067. 在带权树网络中统计可连接服务器对数目 - 方法二：枚举 + 显式栈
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
// 与方法一思想相同，固定中转点 a 后分别统计各相邻分支内到 a 的距离能被 signalSpeed 整除的节点数 t，
// 并利用前缀累计 s 按 ans[a] += s * t 计算跨分支配对数。
// 为避免树退化为链时递归过深导致栈溢出（如 Python 递归深度限制），
// 改用显式栈模拟 DFS：栈中存放三元组 (当前节点, 父节点, 到 a 的累计距离)，迭代统计合法节点数。
//
// 【图示推演】
// 从邻居 b 出发，初始栈 stk = [(b, a, w)]：
//   弹出 (u, parent, ws)：若 ws % signalSpeed == 0 则 cnt += 1
//   将 u 除 parent 外的所有邻居 (v, u, ws + w_uv) 压栈
// 栈空后返回 cnt，与此前分支累计 s 相乘加入 ans[a]。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为节点数，枚举 n 个中转点，每次迭代遍历整棵树 O(n)。
// 空间复杂度：O(n)，邻接表与显式栈所需空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
        int n = edges.length + 1;
        List<int[]>[] g = new List[n];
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
                int t = count(g, e[0], a, e[1], signalSpeed);
                // 当前分支的 t 个合法节点与此前分支累计的 s 个节点两两配对
                ans[a] += s * t;
                s += t;
            }
        }
        return ans;
    }

    private int count(List<int[]>[] g, int start, int fa, int dist, int signalSpeed) {
        int cnt = 0;
        // 用显式栈保存 (当前节点, 父节点, 累计距离) 替代递归
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {start, fa, dist});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], parent = cur[1], ws = cur[2];
            // 累计距离能被 signalSpeed 整除时计数加一
            if (ws % signalSpeed == 0) {
                ++cnt;
            }
            for (var e : g[a]) {
                int b = e[0], w = e[1];
                if (b != parent) {
                    stk.push(new int[] {b, a, ws + w});
                }
            }
        }
        return cnt;
    }
}
