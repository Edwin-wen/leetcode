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

function minimumTime(power: number[]): number {
    const n = power.length;
    const f: number[] = Array(1 << n).fill(-1);
    const dfs = (mask: number): number => {
        if (mask === 0) {
            return 0;
        }
        if (f[mask] !== -1) {
            return f[mask];
        }
        f[mask] = Infinity;
        // 根据存活数量反推已击败数量，得到当前法力增速 gain
        const gain = 1 + (n - bitCount(mask));
        for (let i = 0; i < n; ++i) {
            if ((mask >> i) & 1) {
                // 枚举存活怪物 i，累加击败所需天数并递归求最小值
                f[mask] = Math.min(f[mask], dfs(mask ^ (1 << i)) + Math.ceil(power[i] / gain));
            }
        }
        return f[mask];
    };
    // 从所有怪物存活的状态 (1 << n) - 1 开始搜索
    return dfs((1 << n) - 1);
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
