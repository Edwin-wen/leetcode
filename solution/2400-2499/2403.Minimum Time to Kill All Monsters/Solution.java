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
    private int n;
    private int[] power;
    private Long[] f;

    public long minimumTime(int[] power) {
        n = power.length;
        this.power = power;
        f = new Long[1 << n];
        // 入口状态为所有怪物均存活的 (1 << n) - 1
        return dfs((1 << n) - 1);
    }

    private long dfs(int mask) {
        if (mask == 0) {
            return 0;
        }
        if (f[mask] != null) {
            return f[mask];
        }
        f[mask] = Long.MAX_VALUE;
        // 当前每日法力获取量等于 1 加上已击败怪物数
        int gain = 1 + (n - Integer.bitCount(mask));
        for (int i = 0; i < n; ++i) {
            if ((mask >> i & 1) == 1) {
                // 枚举下一个击败的存活怪物 i，计算所需天数并转移
                f[mask] = Math.min(f[mask], dfs(mask ^ 1 << i) + (power[i] + gain - 1) / gain);
            }
        }
        return f[mask];
    }
}
