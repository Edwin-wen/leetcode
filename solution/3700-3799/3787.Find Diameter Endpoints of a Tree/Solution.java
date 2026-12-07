// clang-format off
// ============================================================================
// 3787. 查找树的直径端点 - 方法一：BFS
// 【题目描述】
// 给定一棵编号从 0 到 n - 1 的有 n 个节点 无向树。它通过一个长度为 n - 1 的二维整数数组 edges 给出，其中 edges[i] = [a_i, b_i] 表示树中的 a_i 和 b_i 节点之间有一条边。
//
// 如果一个节点是树的任何 直径路径 的 端点，则称其为 特殊 节点。
//
// 返回一个长度为 n 的二进制字符串 s，其中如果节点 i 是特殊的，则 s[i] = '1'，否则 s[i] = '0'。
//
// 一棵树的 直径路径 是任意两个节点之间的 最长 简单路径。一棵树可能有多个直径路径。
//
// 路径的 端点 是该路径上的 第一个 或 最后一个 节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1],[1,2]]
//
// 输出："101"
//
// 解释：
//
// - 这棵树的直径包含 2 个节点。
//
// - 唯一的直径路径是从节点 0 到节点 2 的路径。
//
// - 这条路径的端点是节点 0 和 2，因此它们是特殊的。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[1,2],[2,3],[3,4],[3,5],[1,6]]
//
// 输出："1000111"
//
// 解释：
//
// 这棵树的直径由 4 条边组成。有 4 条直径路径：
//
// - 从节点 0 到节点 4 的路径
//
// - 从节点 0 到节点 5 的路径
//
// - 从节点 6 到节点 4 的路径
//
// - 从节点 6 到节点 5 的路径
//
// 特殊节点是节点 0, 4, 5, 6，因为它们至少在一个直径路径中是端点。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 2, edges = [[0,1]]
//
// 输出："11"
//
// 解释：
//
// - 这棵树的直径由 1 条边组成。
//
// - 唯一的直径路径是从节点 0 到节点 1 的路径
//
// - 这条路径的端点是节点 0 和节点 1，因此它们是特殊的。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i < n
//
// - 输入保证 edges 表示一棵合法的树。
//
// 【算法思路】
// 利用树的直径性质：从任意节点（如节点 0）出发 BFS 找到最远节点 a，则 a 必为某条直径的一个端点；再从 a 出发 BFS 找到最远节点 b 及距离数组 dist1，则 a 到 b 为一条直径，直径长度 d = dist1[b]。
// 最后从 b 出发做第三次 BFS 得到距离数组 dist2。
// 任意节点 i 是某条直径的端点，当且仅当它到 a 或到 b 的距离等于直径长度 d（即 dist1[i] == d 或 dist2[i] == d）。
// 【图示推演】
// 以 n = 7, edges = [[0,1],[1,2],[2,3],[3,4],[3,5],[1,6]] 为例：
// 第 1 次 BFS(0) -> 最远点 a = 4（或 5）
// 第 2 次 BFS(4) -> 最远点 b = 0（或 6），直径 d = 4，dist1[0]=dist1[6]=4
// 第 3 次 BFS(0) -> dist2[4]=dist2[5]=4
// 满足 dist1[i]==4 或 dist2[i]==4 的节点为 {0, 4, 5, 6} -> 「1000111」
// 【复杂度分析】
// 时间复杂度：O(n)，建图和三次 BFS 均只遍历每个节点和每条边常数次。
// 空间复杂度：O(n)，用于存储邻接表、队列和距离数组。
// ============================================================================
// clang-format on

class Solution {
    public String findSpecialNodes(int n, int[][] edges) {
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }

        record BFSResult(int far, int[] dist) {
        }

        // BFS 求解从 start 出发的最远节点及全图最短距离
        IntFunction<BFSResult> bfs = (int start) -> {
            int[] dist = new int[n];
            Arrays.fill(dist, -1);
            dist[start] = 0;
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(start);
            int far = start;
            while (!q.isEmpty()) {
                int u = q.poll();
                if (dist[u] > dist[far]) {
                    far = u;
                }
                for (int v : g[u]) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        q.add(v);
                    }
                }
            }
            return new BFSResult(far, dist);
        };

        // 三次 BFS 求出直径两端点 a、b 以及 dist1、dist2
        int a = bfs.apply(0).far();
        BFSResult r1 = bfs.apply(a);
        int b = r1.far();
        int[] dist1 = r1.dist();
        int[] dist2 = bfs.apply(b).dist();
        int d = dist1[b];

        char[] ans = new char[n];
        Arrays.fill(ans, '0');
        for (int i = 0; i < n; i++) {
            // 判断节点 i 是否能作为某条直径的端点
            if (dist1[i] == d || dist2[i] == d) {
                ans[i] = '1';
            }
        }
        return new String(ans);
    }
}
