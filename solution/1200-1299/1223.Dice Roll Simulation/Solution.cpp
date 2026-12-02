// clang-format off
// ============================================================================
// 1223. 掷骰子模拟 - 方法一：记忆化搜索
// 【算法思路】
// 1. 定义 dfs(i, j, x) 表示已掷 i 次、上一次点数为 j 且已连续出现 x 次时，完成剩余 n - i 次投掷的合法方案数，初始调用 dfs(0, 0, 0)。
// 2. 递归边界 i >= n 返回 1；否则枚举本次点数 k in [1..6]：若 k != j 则重置连续次数为 1（转移到 dfs(i+1, k, 1)），若 k == j 且 x < rollMax[j-1] 则转移到 dfs(i+1, j, x+1)，结果记忆化并模 10^9 + 7。
// 【图示推演】
// n = 2, rollMax = [1, 1, 2, 2, 2, 3]
// dfs(0,0,0) -> 第 1 次可掷 1..6 共 6 种，进入 dfs(1, k, 1)
// dfs(1,1,1): k=1 受 rollMax[0]=1 限制不可续掷，仅 k=2..6 合法 -> 返回 5
// 同理 k=2 返回 5，k=3..6 各返回 6 -> 总计 5 + 5 + 6*4 = 34
// 【复杂度分析】
// 时间复杂度：O(n * 6^2 * M)，M <= 15 为最大连续限制；空间复杂度：O(n * 6 * M)。
// ============================================================================
// clang-format on

class Solution {
public:
    int dieSimulator(int n, vector<int>& rollMax) {
        int f[n][7][16];
        memset(f, 0, sizeof f);
        const int mod = 1e9 + 7;
        function<int(int, int, int)> dfs = [&](int i, int j, int x) -> int {
            if (i >= n) {
                return 1;
            }
            // 命中记忆化缓存直接返回
            if (f[i][j][x]) {
                return f[i][j][x];
            }
            long ans = 0;
            for (int k = 1; k <= 6; ++k) {
                if (k != j) {
                    // 换掷不同点数 k，连续次数重置为 1
                    ans += dfs(i + 1, k, 1);
                } else if (x < rollMax[j - 1]) {
                    // 续掷相同点数 j，需满足尚未达到 rollMax[j-1] 上限
                    ans += dfs(i + 1, j, x + 1);
                }
            }
            ans %= mod;
            return f[i][j][x] = ans;
        };
        return dfs(0, 0, 0);
    }
};
