// clang-format off
// ============================================================================
// 3244. 新增道路查询后的最短距离 II - 方法一：贪心 + 记录跳转位置
// 【算法思路】
// 由于任意两条新道路不会交叉覆盖，每条有效的捷径 u -> v 都会直接跳过中间所有城市，因此用 nxt[i] 记录城市 i 当前的下一跳（初始 nxt[i] = i + 1），用 cnt 维护当前最短路长度（初始 n - 1）。
// 当查询 [u, v] 满足 0 < nxt[u] < v 时，说明 u 未被覆盖且新边能缩短路径：沿 nxt 指针遍历 [nxt[u], v) 区间内的所有旧节点，将其 nxt 置为 0 表示被吞并并递减 cnt，最后令 nxt[u] = v。
// 【图示推演】
// 示例: n = 5, 初始 nxt = [1, 2, 3, 4], cnt = 4
// 查询 [2, 4]: nxt[2]=3 < 4 -> 吞并 i=3 (nxt[3]=0, cnt=3), 令 nxt[2]=4 -> 输出 3
// 查询 [0, 2]: nxt[0]=1 < 2 -> 吞并 i=1 (nxt[1]=0, cnt=2), 令 nxt[0]=2 -> 输出 2
// 查询 [0, 4]: nxt[0]=2 < 4 -> 吞并 i=2 (nxt[2]=0, cnt=1), 令 nxt[0]=4 -> 输出 1
// 【复杂度分析】
// 时间复杂度 O(n + q)，空间复杂度 O(n)，每个城市至多被吞并一次。
// ============================================================================
// clang-format on

class Solution {
    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        int[] nxt = new int[n - 1];
        for (int i = 1; i < n; ++i) {
            // 初始化每个城市的下一跳为相邻的下一个城市
            nxt[i - 1] = i;
        }
        int m = queries.length;
        int cnt = n - 1;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int u = queries[i][0], v = queries[i][1];
            // 仅当 u 未被覆盖且新终点 v 更远时，合并中间节点
            if (nxt[u] > 0 && nxt[u] < v) {
                int j = nxt[u];
                while (j < v) {
                    --cnt;
                    int t = nxt[j];
                    // 将区间内被跳过的节点标记为 0 并递减最短路长度
                    nxt[j] = 0;
                    j = t;
                }
                nxt[u] = v;
            }
            ans[i] = cnt;
        }
        return ans;
    }
}
