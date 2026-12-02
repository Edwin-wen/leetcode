// clang-format off
// ============================================================================
// 1334. 阈值距离内邻居最少的城市 - 方法二：Floyd 算法
// 【算法思路】
// 使用 Floyd-Warshall 全源最短路算法，初始化邻接矩阵 g 并令 g[k][k] = 0，依次枚举中转点 k、起点 i、终点 j 进行松弛：g[i][j] = min(g[i][j], g[i][k] + g[k][j])。
// 求出任意两点间最短距离后，从编号 n-1 倒序向 0 统计每行不超过 distanceThreshold 的城市数，严格更小时更新答案。
// 【图示推演】
// 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
// Floyd 松弛后最短路矩阵:
// row 0: [0, 3, 4, 5] -> <=4 的个数为 3
// row 1: [3, 0, 1, 2] -> <=4 的个数为 4
// row 2: [4, 1, 0, 1] -> <=4 的个数为 4
// row 3: [5, 2, 1, 0] -> <=4 的个数为 3 -> 倒序遍历保留编号更大的 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^3)，三重循环完成全源最短路松弛。
// 空间复杂度：O(n^2)，存储全源最短距离矩阵 g。
// ============================================================================
// clang-format on

class Solution {
public:
    int findTheCity(int n, vector<vector<int>>& edges, int distanceThreshold) {
        int g[n][n];
        memset(g, 0x3f, sizeof(g));
        for (auto& e : edges) {
            int f = e[0], t = e[1], w = e[2];
            g[f][t] = g[t][f] = w;
        }
        // Floyd 三重循环：枚举中转点 k 松弛任意两点间距离
        for (int k = 0; k < n; ++k) {
            g[k][k] = 0;
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    // 状态转移：取直达与经由 k 中转的较小距离
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
        int ans = n, cnt = n + 1;
        // 倒序统计各城市阈值内可达数，严格更小时更新
        for (int i = n - 1; ~i; --i) {
            int t = count_if(g[i], g[i] + n, [&](int x) { return x <= distanceThreshold; });
            if (t < cnt) {
                cnt = t;
                ans = i;
            }
        }
        return ans;
    }
};