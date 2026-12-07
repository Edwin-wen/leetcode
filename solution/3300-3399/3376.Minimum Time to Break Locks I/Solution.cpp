// clang-format off
// ============================================================================
// 3376. 破解锁的最少时间 I - 方法一：状态压缩 + 记忆化搜索
// 【算法思路】
// 锁的数量 n <= 8，可用长度为 n 的二进制掩码 i 表示已打开的锁集合。当前能量增长因子 x 仅取决于已开锁数量 cnt = popcount(i)，即 x = 1 + cnt * K。
// 定义 dfs(i) 为在已开锁集合为 i 时打开剩余所有锁的最少时间：枚举每一把未开的锁 j，打开它需要 ceil(strength[j] / x) 分钟，转移为 min(dfs(i | (1 << j)) + (strength[j] + x - 1) / x)，全开时返回 0。
// 【图示推演】
// 示例: strength = [3, 4, 1], K = 1
// 状态 000 (x=1) -> 选锁 2(需1): 耗时 ceil(1/1)=1 -> 状态 100 (x=2)
// 状态 100 (x=2) -> 选锁 1(需4): 耗时 ceil(4/2)=2 -> 状态 110 (x=3)
// 状态 110 (x=3) -> 选锁 0(需3): 耗时 ceil(3/3)=1 -> 状态 111 (终止)
// 总最少时间 = 1 + 2 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，共 2^n 个状态，每个状态枚举 n 个转移。空间复杂度：O(2^n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findMinimumTime(vector<int>& strength, int K) {
        int n = strength.size();
        int f[1 << n];
        memset(f, -1, sizeof(f));
        int k = K;
        auto dfs = [&](this auto&& dfs, int i) -> int {
            // 所有锁均已打开时返回 0
            if (i == (1 << n) - 1) {
                return 0;
            }
            if (f[i] != -1) {
                return f[i];
            }
            int cnt = __builtin_popcount(i);
            // 当前能量增长因子 x = 1 + 已开锁数 * K
            int x = 1 + k * cnt;
            f[i] = INT_MAX;
            for (int j = 0; j < n; ++j) {
                if (i >> j & 1 ^ 1) {
                    // 枚举未开的锁 j，累加向上取整耗时并记忆化转移
                    f[i] = min(f[i], dfs(i | 1 << j) + (strength[j] + x - 1) / x);
                }
            }
            return f[i];
        };
        return dfs(0);
    }
};
