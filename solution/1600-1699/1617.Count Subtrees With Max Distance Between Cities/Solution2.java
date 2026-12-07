// clang-format off
// ============================================================================
// 1617. 统计子树中城市之间最大距离 - 方法二：二进制枚举 + BFS 求直径
// 【题目描述】
// 给你 n 个城市，编号为从 1 到 n 。同时给你一个大小为 n-1 的数组 edges ，其中 edges[i] = [u_i, v_i] 表示城市 u_i 和 v_i_ 之间有一条双向边。题目保证任意城市之间只有唯一的一条路径。换句话说，所有城市形成了一棵 树 。
//
// 一棵 子树 是城市的一个子集，且子集中任意城市之间可以通过子集中的其他城市和边到达。两个子树被认为不一样的条件是至少有一个城市在其中一棵子树中存在，但在另一棵子树中不存在。
//
// 对于 d 从 1 到 n-1 ，请你找到城市间 最大距离 恰好为 d 的所有子树数目。
//
// 请你返回一个大小为 n-1 的数组，其中第 d 个元素（下标从 1 开始）是城市间 最大距离 恰好等于 d 的子树数目。
//
// 请注意，两个城市间距离定义为它们之间需要经过的边的数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[1,2],[2,3],[2,4]]
// 输出：[3,4,0]
// 解释：
// 子树 {1,2}, {2,3} 和 {2,4} 最大距离都是 1 。
// 子树 {1,2,3}, {1,2,4}, {2,3,4} 和 {1,2,3,4} 最大距离都为 2 。
// 不存在城市间最大距离为 3 的子树。
//
// 示例 2：
//
// 输入：n = 2, edges = [[1,2]]
// 输出：[1]
//
// 示例 3：
//
// 输入：n = 3, edges = [[1,2],[2,3]]
// 输出：[2,1]
//
// 提示：
//
// - 2
//
// - edges.length == n-1
//
// - edges[i].length == 2
//
// - 1
//
// - 题目保证 (u_i, v_i) 所表示的边互不相同。
//
// 【算法思路】
// 与方法一相同，利用二进制掩码 mask 枚举所有至少包含 2 个节点的城市子集。
// 将求连通性与树直径的两次搜索改为队列实现的按层 BFS：首次 BFS 清除访问过的节点位并记录最后出队的最远节点 nxt；若 msk 归零说明子集连通，再从 nxt 做第二次 BFS，扩展层数即为子树直径 mx，将 ans[mx - 1] 加 1。
// 【图示推演】
// 以 mask = 1111(2)（节点 {0, 1, 2, 3}，中心为 1）为例：
// 第 1 次 BFS 从 cur=3 出发：层 0={3} -> 层 1={1} -> 层 2={0, 2}，msk=0（连通），nxt=2
// 第 2 次 BFS 从 nxt=2 出发：层 0={2} -> 层 1={1} -> 层 2={0, 3}，层数 mx = 2
// 更新 ans[2 - 1] += 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，枚举 2^n 个子集，每个子集最多执行两次 O(n) 的 BFS。
// 空间复杂度：O(n)，存储邻接表与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int msk;
    private int nxt;

    public int[] countSubgraphsForEachDiameter(int n, int[][] edges) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0] - 1, v = e[1] - 1;
            g[u].add(v);
            g[v].add(u);
        }
        int[] ans = new int[n - 1];
        for (int mask = 1; mask < 1 << n; ++mask) {
            // 跳过单节点掩码
            if ((mask & (mask - 1)) == 0) {
                continue;
            }
            msk = mask;
            int cur = 31 - Integer.numberOfLeadingZeros(msk);
            bfs(cur);
            // 子集连通后从最远点 nxt 执行第二次 BFS 求直径
            if (msk == 0) {
                msk = mask;
                int mx = bfs(nxt);
                ++ans[mx - 1];
            }
        }
        return ans;
    }

    private int bfs(int u) {
        int d = -1;
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(u);
        msk ^= 1 << u;
        while (!q.isEmpty()) {
            ++d;
            for (int k = q.size(); k > 0; --k) {
                u = q.poll();
                nxt = u;
                for (int v : g[u]) {
                    if ((msk >> v & 1) == 1) {
                        // 清除已入队邻接点 v 的掩码位
                        msk ^= 1 << v;
                        q.offer(v);
                    }
                }
            }
        }
        return d;
    }
}