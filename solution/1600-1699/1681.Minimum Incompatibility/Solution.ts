// ============================================================================
// 1681. 最小不兼容性 - 方法一：预处理 + 状态压缩 + 动态规划
//
// 【算法思路】
// 每个子集大小固定为 m = n / k，n <= 16 适合状态压缩 DP。
// 先预处理所有恰好包含 m 个元素且元素互不相同的子集掩码 i，记录其不兼容性 g[i] = max - min。
// 设 f[i] 表示已划分元素集合为 i 时的最小不兼容性和；枚举未选且值互不重复的候选集合 mask，遍历其子集 j 若 g[j] 有效则转移 f[i | j] = min(f[i | j], f[i] + g[j])。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 4], k = 2 (m = 2) 为例：
//   合法子集 g：0011(1,2)->1, 1001(1,4)->3, 0110(2,1)->1, 1100(1,4)->3, 1010(2,4)->2
//   f[0000] = 0 -> 枚举子集转移得 f[0011]=1, f[1001]=3 等
//   由 f[0011]=1 加上补集 1100(g=3) -> f[1111] = min(..., 1+3) = 4
//
// 【复杂度分析】
// 时间复杂度：O(3^n)，枚举状态及其补集的子集总计 O(3^n)。
// 空间复杂度：O(2^n)，状态数组 f 与预处理数组 g 均为 2^n。
// ============================================================================

function minimumIncompatibility(nums: number[], k: number): number {
    const n = nums.length;
    const m = Math.floor(n / k);
    const g: number[] = Array(1 << n).fill(-1);
    for (let i = 1; i < 1 << n; ++i) {
        // 仅预处理大小为 m 且无重复值的子集
        if (bitCount(i) !== m) {
            continue;
        }
        const s: Set<number> = new Set();
        let [mi, mx] = [20, 0];
        for (let j = 0; j < n; ++j) {
            if ((i >> j) & 1) {
                if (s.has(nums[j])) {
                    break;
                }
                s.add(nums[j]);
                mi = Math.min(mi, nums[j]);
                mx = Math.max(mx, nums[j]);
            }
        }
        if (s.size === m) {
            // 保存合法子集的不兼容性
            g[i] = mx - mi;
        }
    }
    const inf = 1e9;
    const f: number[] = Array(1 << n).fill(inf);
    f[0] = 0;
    for (let i = 0; i < 1 << n; ++i) {
        if (f[i] === inf) {
            continue;
        }
        const s: Set<number> = new Set();
        let mask = 0;
        for (let j = 0; j < n; ++j) {
            // 构造未选且数值互异的候选掩码 mask
            if (((i >> j) & 1) === 0 && !s.has(nums[j])) {
                s.add(nums[j]);
                mask |= 1 << j;
            }
        }
        if (s.size < m) {
            continue;
        }
        // 枚举 mask 的子集 j 进行状态转移
        for (let j = mask; j; j = (j - 1) & mask) {
            if (g[j] !== -1) {
                f[i | j] = Math.min(f[i | j], f[i] + g[j]);
            }
        }
    }
    return f[(1 << n) - 1] === inf ? -1 : f[(1 << n) - 1];
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
