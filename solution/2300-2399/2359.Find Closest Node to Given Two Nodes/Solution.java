// clang-format off
// ============================================================================
// 2359. 找到离给定两个节点最近的节点 - 方法一：BFS + 枚举公共点
//
// 【题目描述】
// 给你一个 n 个节点的 有向图 ，节点编号为 0 到 n - 1 ，每个节点 至多 有一条出边。
//
// 有向图用大小为 n 下标从 0 开始的数组 edges 表示，表示节点 i 有一条有向边指向 edges[i] 。如果节点 i 没有出边，那么 edges[i] == -1 。
//
// 同时给你两个节点 node1 和 node2 。
//
// 请你返回一个从 node1 和 node2 都能到达节点的编号，使节点 node1 和节点 node2 到这个节点的距离 较大值最小化。如果有多个答案，请返回 最小 的节点编号。如果答案不存在，返回 -1 。
//
// 注意 edges 可能包含环。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [2,2,3,-1], node1 = 0, node2 = 1
// 输出：2
// 解释：从节点 0 到节点 2 的距离为 1 ，从节点 1 到节点 2 的距离为 1 。
// 两个距离的较大值为 1 。我们无法得到一个比 1 更小的较大值，所以我们返回节点 2 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [1,2,-1], node1 = 0, node2 = 2
// 输出：2
// 解释：节点 0 到节点 2 的距离为 2 ，节点 2 到它自己的距离为 0 。
// 两个距离的较大值为 2 。我们无法得到一个比 2 更小的较大值，所以我们返回节点 2 。
//
// 提示：
//
// - n == edges.length
//
// - 2 <= n <= 10^5
//
// - -1 <= edges[i] < n
//
// - edges[i] != i
//
// - 0 <= node1, node2 < n
//
// 【算法思路】
// 有向图中每个节点至多一条出边（边权均为 1），分别从 node1 和 node2 出发做一次 BFS，求出到达图中每个节点的最短距离数组 d1 和 d2（不可达记为无穷大）。
// 随后按编号从小到大枚举每个节点 i，计算 max(d1[i], d2[i])，仅在严格小于当前最优距离 d 时更新答案，从而自然保证并列时返回最小节点编号。
//
// 【图示推演】
// 示例：edges = [2, 2, 3, -1], node1 = 0, node2 = 1
// 1. 从 0 出发 BFS：d1 = [0, inf, 1, 2]
// 2. 从 1 出发 BFS：d2 = [inf, 0, 1, 2]
// 3. 枚举 i=0..3 的 max(d1[i], d2[i])：[inf, inf, 1, 2] -> 最小值在 i=2 处取得
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图、两次 BFS 与一次线性扫描均为 O(n)。
// 空间复杂度：O(n)，用于存储邻接表、队列和两个距离数组。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private List<Integer>[] g;

    public int closestMeetingNode(int[] edges, int node1, int node2) {
        n = edges.length;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            if (edges[i] != -1) {
                g[i].add(edges[i]);
            }
        }
        // 分别从 node1 和 node2 执行 BFS 获取单源最短路
        int[] d1 = f(node1);
        int[] d2 = f(node2);
        int d = 1 << 30;
        int ans = -1;
        for (int i = 0; i < n; ++i) {
            int t = Math.max(d1[i], d2[i]);
            // 最小化两距离较大值，严格小于时更新以保留最小编号
            if (t < d) {
                d = t;
                ans = i;
            }
        }
        return ans;
    }

    private int[] f(int i) {
        int[] dist = new int[n];
        Arrays.fill(dist, 1 << 30);
        dist[i] = 0;
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(i);
        while (!q.isEmpty()) {
            i = q.poll();
            for (int j : g[i]) {
                // 首次到达节点 j 时记录距离并入队
                if (dist[j] == 1 << 30) {
                    dist[j] = dist[i] + 1;
                    q.offer(j);
                }
            }
        }
        return dist;
    }
}