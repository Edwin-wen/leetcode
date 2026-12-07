// clang-format off
// ============================================================================
// 3320. 统计能获胜的出招序列数 - 方法一：记忆化搜索
//
// 【算法思路】
// 将 'F'、'W'、'E' 分别映射为 0、1、2，定义 calc(x, y) 表示 Alice 出 x、Bob 出 y 时 (Alice得分 - Bob得分) 的增量（+1/0/-1）。
// 设计记忆化搜索 dfs(i, j, k)：表示当前进行到第 i 回合、此前 Alice 与 Bob 的分差为 j（非 Python 语言中平移 +n 保证下标非负）、且 Bob 上一回合召唤的生物为 k 时，能使 Bob 最终严格获胜（总分差 < 0）的方案数。
// 剪枝：若剩余回合数 n - i <= 当前分差，则即便 Bob 后续全胜也无法反超，直接返回 0；每回合枚举与 k 不同的生物 l 进行状态转移并取模 10^9 + 7。
//
// 【图示推演】
// 以 s = 「FFF」 为例（F=0, W=1, E=2，W 克 F 得 -1，E 负 F 得 +1）：
//   初始 dfs(0, 分差=0, 上次=无)
//   ├─ 回合0选 W(分差-1) -> 回合1选 F(分差-1) -> 回合2选 W(分差-2<0) ✓ 「WFW」
//   ├─ 回合0选 W(分差-1) -> 回合1选 E(分差0)  -> 回合2选 W(分差-1<0) ✓ 「WEW」
//   └─ 回合0选 F(分差0)  -> 回合1选 W(分差-1) -> 回合2选 F(分差-1<0) ✓ 「FWF」
//   共 3 种获胜序列。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数为 n * (2n + 1) * 4，每个状态枚举常数次转移。
// 空间复杂度：O(n^2)，记忆化表存储全部状态结果。
// ============================================================================
// clang-format on

class Solution {
public:
    int countWinningSequences(string s) {
        int n = s.size();
        int d[26]{};
        d['W' - 'A'] = 1;
        d['E' - 'A'] = 2;
        // 分差范围为 [-n, n]，平移 +n 后用 span = 2n+1 展平三维记忆化数组
        int span = n + n + 1;
        vector<int> f(1LL * n * span * 4, -1);
        auto at = [&](int i, int j, int k) -> int& { return f[(1LL * i * span + j) * 4 + k]; };
        auto calc = [](int x, int y) -> int {
            if (x == y) {
                return 0;
            }
            if (x < y) {
                return x == 0 && y == 2 ? 1 : -1;
            }
            return x == 2 && y == 0 ? -1 : 1;
        };
        const int mod = 1e9 + 7;
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> int {
            // 剪枝：剩余回合数不足以反超 Alice 时直接返回 0
            if (n - i <= j - n) {
                return 0;
            }
            if (i >= n) {
                // 全部回合结束，分差严格小于 0 表示 Bob 获胜
                return j - n < 0 ? 1 : 0;
            }
            if (at(i, j, k) != -1) {
                return at(i, j, k);
            }
            int ans = 0;
            for (int l = 0; l < 3; ++l) {
                if (l == k) {
                    continue;
                }
                // 枚举本回合与上次不同的生物 l，更新分差并累加方案数
                ans = (ans + dfs(i + 1, j + calc(d[s[i] - 'A'], l), l)) % mod;
            }
            return at(i, j, k) = ans;
        };
        return dfs(0, n, 3);
    }
};
