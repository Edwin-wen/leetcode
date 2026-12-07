// clang-format off
// ============================================================================
// 1857. 有向图中最大颜色值 - 方法一：拓扑排序（Kahn 算法）+ 动态规划
//
// 【题目描述】
// 给你一个 有向图 ，它含有 n 个节点和 m 条边。节点编号从 0 到 n - 1 。
//
// 给你一个字符串 colors ，其中 colors[i] 是小写英文字母，表示图中第 i 个节点的 颜色 （下标从 0 开始）。同时给你一个二维数组 edges ，其中 edges[j] = [a_j, b_j] 表示从节点 a_j 到节点 b_j_ 有一条 有向边 。
//
// 图中一条有效 路径 是一个点序列 x_1 -> x_2 -> x_3 -> ... -> x_k ，对于所有 1 <= i < k ，从 x_i 到 x_i+1 在图中有一条有向边。路径的 颜色值 是路径中 出现次数最多 颜色的节点数目。
//
// 请你返回给定图中有效路径里面的 最大颜色值 。如果图中含有环，请返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：colors = "abaca", edges = [[0,1],[0,2],[2,3],[3,4]]
// 输出：3
// 解释：路径 0 -> 2 -> 3 -> 4 含有 3 个颜色为 "a" 的节点（上图中的红色节点）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：colors = "a", edges = [[0,0]]
// 输出：-1
// 解释：从 0 到 0 有一个环。
//
// 提示：
//
// - n == colors.length
//
// - m == edges.length
//
// - 1 <= n <= 10^5
//
// - 0 <= m <= 10^5
//
// - colors 只含有小写英文字母。
//
// - 0 <= a_j, b_j < n
//
// 【算法思路】
// 1. 建图并统计每个节点的入度 indeg；将所有入度为 0 的节点入队，并初始化 dp[i][colors[i] - 'a'] = 1。
// 2. 定义 dp[i][k] 表示以节点 i 为终点的所有有向路径中，颜色 k 出现的最大次数。拓扑排序每次出队节点 i，遍历其出边 i -> j：
//    - 状态转移：dp[j][k] = max(dp[j][k], dp[i][k] + (colors[j] == k))，同时更新全局最大值 ans；
//    - 将 indeg[j] 减 1，若归零则将 j 入队。
// 3. 记录出队节点总数 cnt；若 cnt < n 说明图中存在环，返回 -1，否则返回 ans。
//
// 【图示推演】
// 以 colors = 「abaca」, edges = [[0,1],[0,2],[2,3],[3,4]] 为例：
//   入度为 0 的起点：0('a') -> dp[0]['a']=1
//   0->1('b'): dp[1]['a']=1, dp[1]['b']=1
//   0->2('a'): dp[2]['a']=2 -> 2->3('c'): dp[3]['a']=2, dp[3]['c']=1 -> 3->4('a'): dp[4]['a']=3
//   cnt == 5 == n（无环），返回最大颜色值 3
//
// 【复杂度分析】
// - 时间复杂度：O((n + m) * |Σ|)，其中 |Σ| = 26 为颜色种数，每条边进行 26 次状态转移。
// - 空间复杂度：O(m + n * |Σ|)，邻接表与二维 DP 数组。
// ============================================================================
// clang-format on

class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[n];
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            // 建图并统计各节点入度
            g[a].add(b);
            ++indeg[b];
        }
        Deque<Integer> q = new ArrayDeque<>();
        int[][] dp = new int[n][26];
        for (int i = 0; i < n; ++i) {
            // 入度为 0 的起点入队，初始化自身颜色计数为 1
            if (indeg[i] == 0) {
                q.offer(i);
                int c = colors.charAt(i) - 'a';
                ++dp[i][c];
            }
        }
        int cnt = 0;
        int ans = 1;
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            ++cnt;
            for (int j : g[i]) {
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
                int c = colors.charAt(j) - 'a';
                for (int k = 0; k < 26; ++k) {
                    // 沿出边转移 26 种颜色的最大计数并更新答案
                    dp[j][k] = Math.max(dp[j][k], dp[i][k] + (c == k ? 1 : 0));
                    ans = Math.max(ans, dp[j][k]);
                }
            }
        }
        // 根据拓扑排序访问节点数判断是否存在环
        return cnt == n ? ans : -1;
    }
}