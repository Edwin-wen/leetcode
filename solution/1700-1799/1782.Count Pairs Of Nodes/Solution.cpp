// clang-format off
// ============================================================================
// 1782. 统计点对的数目 - 方法一：哈希表 + 排序 + 二分查找
//
// 【题目描述】
// 给你一个无向图，无向图由整数 n ，表示图中节点的数目，和 edges 组成，其中 edges[i] = [u_i, v_i] 表示 u_i 和 v_i_ 之间有一条无向边。同时给你一个代表查询的整数数组 queries 。
//
// 第 j 个查询的答案是满足如下条件的点对 (a, b) 的数目：
//
// - a < b
//
// - cnt 是与 a 或者 b 相连的边的数目，且 cnt 严格大于 queries[j] 。
//
// 请你返回一个数组 answers ，其中 answers.length == queries.length 且 answers[j] 是第 j 个查询的答案。
//
// 请注意，图中可能会有 多重边 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
// 输出：[6,5]
// 解释：每个点对中，与至少一个点相连的边的数目如上图所示。
// answers[0] = 6。所有的点对(a, b)中边数和都大于2，故有6个；
// answers[1] = 5。所有的点对(a, b)中除了(3,4)边数等于3，其它点对边数和都大于3，故有5个。
//
// 示例 2：
//
// 输入：n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
// 输出：[10,10,9,8,6]
//
// 提示：
//
// - 2 <= n <= 2 * 10^4
//
// - 1 <= edges.length <= 10^5
//
// - 1 <= u_i, v_i <= n
//
// - u_i != v_i
//
// - 1 <= queries.length <= 20
//
// - 0 <= queries[j] < edges.length
//
// 【算法思路】
// 与点对 (a, b) 相连的边数等于 deg[a] + deg[b] - shared(a, b)，其中 shared(a, b) 是连接 a 与 b 的重边数量。
// 先忽略重边扣减：将各点度数排序得到数组 s，对每个查询 t 枚举 j，在 s[j+1..] 中二分查找首个 > t - s[j] 的位置 k，累加 n - k。
// 再遍历哈希表 g 中实际存在边的点对 (a, b)（重边数 v）：若 cnt[a] + cnt[b] > t 但扣除重边后 <= t，说明该点对被多算了 1 次，将答案减 1。
//
// 【图示推演】
// 以 n=4, edges=[[1,2],[2,4],[1,3],[2,3],[2,1]], query t=3 为例：
//   度数 cnt = [3, 4, 2, 1]，排序 s = [1, 2, 3, 4]
//   不扣重边时满足 s[j]+s[k] > 3 的点对有 5 对 (除 (1,2) 外全部)
//   检查有边点对：如 (0,1) 重边 v=2，3+4=7>3 且 7-2=5>3，仍满足
//   最终 query=3 的答案为 5
//
// 【复杂度分析】
// 时间复杂度：O(q * (n log n + m))，其中 n 为点数，m 为边数，q 为查询次数。
// 空间复杂度：O(n + m)，用于存储度数数组和边频次哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countPairs(int n, vector<vector<int>>& edges, vector<int>& queries) {
        vector<int> cnt(n);
        unordered_map<int, int> g;
        for (auto& e : edges) {
            int a = e[0] - 1, b = e[1] - 1;
            ++cnt[a];
            ++cnt[b];
            // 将无序点对 (min(a,b), max(a,b)) 编码为整数键并统计重边数
            int k = min(a, b) * n + max(a, b);
            ++g[k];
        }
        vector<int> s = cnt;
        sort(s.begin(), s.end());
        vector<int> ans(queries.size());
        for (int i = 0; i < queries.size(); ++i) {
            int t = queries[i];
            for (int j = 0; j < n; ++j) {
                int x = s[j];
                // 在有序度数数组中二分查找满足 s[j] + s[k] > t 的点对数量
                int k = upper_bound(s.begin() + j + 1, s.end(), t - x) - s.begin();
                ans[i] += n - k;
            }
            for (auto& [k, v] : g) {
                int a = k / n, b = k % n;
                // 修正重边影响：若不扣重边 > t 而扣除重边后 <= t，则答案减 1
                if (cnt[a] + cnt[b] > t && cnt[a] + cnt[b] - v <= t) {
                    --ans[i];
                }
            }
        }
        return ans;
    }
};