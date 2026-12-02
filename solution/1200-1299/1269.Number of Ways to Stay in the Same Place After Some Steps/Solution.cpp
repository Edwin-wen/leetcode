// clang-format off
// ============================================================================
// 1269. 停在原地的方案数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示当前位于下标 i、还剩余 j 步操作时，最终恰好停在下标 0 的方案数，答案为 dfs(0, steps)。
// 虽然 arrLen 可达 10^6，但 steps <= 500，若当前位置 i > j 则即使每步向左也无法回到原点，直接剪枝返回 0；同样越界（i < 0 或 i >= arrLen 或 j < 0）返回 0。
// 当 i == 0 && j == 0 时找到一种合法方案返回 1；否则枚举本步偏移量 k in {-1, 0, 1}（左移、不动、右移），累加 dfs(i + k, j - 1) 并对 10^9 + 7 取模，使用二维数组 f 记忆化。
//
// 【图示推演】
// steps = 3, arrLen = 2:
// dfs(0, 3) = dfs(0, 2) + dfs(1, 2) (左移越界为 0)
// dfs(0, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2
// dfs(1, 2) = dfs(0, 1) + dfs(1, 1) = 1 + 1 = 2 (位置 2 越界) -> 总计 2 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(steps^2)，有效状态数不超过 steps * steps，每个状态转移 O(1)。
// 空间复杂度：O(steps^2)，用于记忆化表 f 与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int numWays(int steps, int arrLen) {
        int f[steps][steps + 1];
        memset(f, -1, sizeof f);
        const int mod = 1e9 + 7;
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            // 越界或剩余步数 j 不足以走回原点（i > j）时直接剪枝返回 0
            if (i > j || i >= arrLen || i < 0 || j < 0) {
                return 0;
            }
            // 步数耗尽且恰好停在原点 0，计为 1 种有效方案
            if (i == 0 && j == 0) {
                return 1;
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }
            int ans = 0;
            for (int k = -1; k <= 1; ++k) {
                // 枚举左移(-1)、不动(0)、右移(+1)三种操作并累加取模
                ans = (ans + dfs(i + k, j - 1)) % mod;
            }
            return f[i][j] = ans;
        };
        return dfs(0, steps);
    }
};