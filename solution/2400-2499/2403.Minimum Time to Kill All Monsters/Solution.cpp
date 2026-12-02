// clang-format off
// ============================================================================
// 2403. 杀死所有怪物的最短时间 - 方法一：状态压缩 + 记忆化搜索
// 【算法思路】
// 怪物数量 n <= 17，可用二进制掩码 mask 表示仍存活的怪物集合（第 i 位为 1 表示第 i 只怪物存活）。当前每天法力增速 gain = 1 + (n - popcount(mask))。
// 定义 dfs(mask) 为击败 mask 中所有存活怪物的最少天数：枚举存活怪物 i，击败它需要 ceil(power[i] / gain) 天，递归转移到 mask ^ (1 << i) 并取最小值，配合记忆化避免重复计算。
// 【图示推演】
// 以 power = [3, 1, 4] 为例，初始 mask = 111 (全存活)：
//   mask=111 (gain=1): 先杀怪物1(power=1, 需1天) -> mask=101
//   mask=101 (gain=2): 再杀怪物2(power=4, 需2天) -> mask=001
//   mask=001 (gain=3): 最后杀怪物0(power=3, 需1天) -> mask=000
//   总天数 = 1 + 2 + 1 = 4 天
// 【复杂度分析】
// 时间复杂度：O(2^n * n)，共有 2^n 个状态，每个状态枚举至多 n 只存活怪物。
// 空间复杂度：O(2^n)，用于存储记忆化数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumTime(vector<int>& power) {
        int n = power.size();
        long long f[1 << n];
        memset(f, -1, sizeof(f));
        auto dfs = [&](this auto&& dfs, int mask) -> long long {
            if (mask == 0) {
                return 0;
            }
            if (f[mask] != -1) {
                return f[mask];
            }
            f[mask] = LLONG_MAX;
            // 根据已击败怪物数计算当前每日法力增速 gain
            int gain = 1 + (n - __builtin_popcount(mask));
            for (int i = 0; i < n; ++i) {
                if (mask >> i & 1) {
                    // 枚举存活怪物 i，累加向上取整天数并转移到 mask ^ (1 << i)
                    f[mask] = min(f[mask], dfs(mask ^ (1 << i)) + (power[i] + gain - 1) / gain);
                }
            }
            return f[mask];
        };
        // 从全体怪物存活状态 (1 << n) - 1 开始记忆化搜索
        return dfs((1 << n) - 1);
    }
};
