// clang-format off
// ============================================================================
// 323. 无向图中连通分量的数目 - 方法三：BFS
//
// 【题目描述】
// 你有一个包含 n 个节点，下标从 0 到 n - 1 的图。给定一个整数 n 和一个数组 edges ，其中 edges[i] = [a_i, b_i] 表示图中 a_i 和 b_i 之间有一条边。
//
// 返回 图中已连接分量的数目 。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0, 1], [1, 2], [3, 4]]
// 输出: 2
//
// 示例 2:
//
// [图示见题面]
//
// 输入: n = 5, edges = [[0,1], [1,2], [2,3], [3,4]]
// 输出: 1
//
// 提示：
//
// - 1 <= n <= 2000
//
// - 1 <= edges.length <= 5000
//
// - edges[i] = [a_i, b_i]
//
// - 0 <= a_i <= b_i < n
//
// - a_i != b_i
//
// - edges 中不会出现重复的边
//
// 【算法思路】
// 与方法一类似，先根据边集构建无向邻接表 g，再用广度优先搜索替代递归 DFS。
// 枚举每个节点 i，若尚未访问，则答案加 1 并将 i 入队；在队列非空时不断出队并将未访问的邻居节点标记后入队，直至将该连通分量遍历完毕。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   i=0 未访问: ans=1, 队列 [0] -> 弹出 0 入队 1 -> 弹出 1 入队 2 -> 弹出 2
//   i=1, 2 已访问: 跳过
//   i=3 未访问: ans=2, 队列 [3] -> 弹出 3 入队 4 -> 弹出 4
//   遍历结束返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个点与每条边各被处理一次。
// 空间复杂度：O(n + m)，邻接表与队列共占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int countComponents(int n, int[][] edges) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 构建无向图的邻接表
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int ans = 0;
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; ++i) {
            // 已访问节点无需再次搜索
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            // 新连通块计数加 1，并启动 BFS 队列
            ++ans;
            Deque<Integer> q = new ArrayDeque<>();
            q.offer(i);
            while (!q.isEmpty()) {
                int a = q.poll();
                for (int b : g[a]) {
                    // 邻居未访问时先标记再入队，防止重复入队
                    if (!vis[b]) {
                        vis[b] = true;
                        q.offer(b);
                    }
                }
            }
        }
        return ans;
    }
}