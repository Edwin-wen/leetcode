// clang-format off
// ============================================================================
// 1931. 用三种不同颜色为网格涂色 - 方法一：状态压缩 + 动态规划
//
// 【算法思路】
// 网格行数 m <= 5，每一列的涂色方案可用 m 位三进制数（0..3^m - 1）表示。
// 先筛选出列内相邻行颜色均不同的合法状态集合 valid，再预处理合法相邻列状态转移表 d（两列对应行颜色均不同）。
// 设 f[i] 为当前列处于状态 i 的涂色方案数，初始首列所有合法状态为 1，按列滚动转移 n - 1 轮，最终求和取模。
//
// 【图示推演】
// 以 m = 1, n = 2 为例（3^1 = 3 种状态：0=红, 1=绿, 2=蓝）：
//   合法单列状态 valid = {0, 1, 2}，转移表 d[0]={1,2}, d[1]={0,2}, d[2]={0,1}
//   第 1 列：f = [1, 1, 1]
//   第 2 列：g[0]=f[1]+f[2]=2, g[1]=2, g[2]=2 → 总方案数 = 2 + 2 + 2 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n * S^2 + m * 3^m)，其中 S <= 3 * 2^(m-1) 为合法单列状态数（m=5 时 S=48）。
// 空间复杂度：O(S^2 + 3^m)，用于存储转移表 d 与滚动 DP 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int colorTheGrid(int m, int n) {
        auto f1 = [&](int x) {
            int last = -1;
            for (int i = 0; i < m; ++i) {
                // 检查三进制状态 x 中同一列相邻两格是否同色
                if (x % 3 == last) {
                    return false;
                }
                last = x % 3;
                x /= 3;
            }
            return true;
        };
        auto f2 = [&](int x, int y) {
            for (int i = 0; i < m; ++i) {
                // 检查相邻两列状态 x 和 y 在同一行上是否同色
                if (x % 3 == y % 3) {
                    return false;
                }
                x /= 3;
                y /= 3;
            }
            return true;
        };

        const int mod = 1e9 + 7;
        int mx = pow(3, m);
        unordered_set<int> valid;
        vector<int> f(mx);
        for (int i = 0; i < mx; ++i) {
            // 筛出所有列内合法的状态并初始化第 1 列方案数为 1
            if (f1(i)) {
                valid.insert(i);
                f[i] = 1;
            }
        }
        unordered_map<int, vector<int>> d;
        for (int i : valid) {
            for (int j : valid) {
                if (f2(i, j)) {
                    d[i].push_back(j);
                }
            }
        }
        for (int k = 1; k < n; ++k) {
            vector<int> g(mx);
            for (int i : valid) {
                for (int j : d[i]) {
                    // 滚动数组按列转移：由上一列所有兼容前驱状态累加得到当前列方案数
                    g[i] = (g[i] + f[j]) % mod;
                }
            }
            f = move(g);
        }
        int ans = 0;
        for (int x : f) {
            ans = (ans + x) % mod;
        }
        return ans;
    }
};