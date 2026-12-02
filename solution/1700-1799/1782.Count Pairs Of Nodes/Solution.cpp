// clang-format off
// ============================================================================
// 1782. 统计点对的数目 - 方法一：哈希表 + 排序 + 二分查找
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