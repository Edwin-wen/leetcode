// ============================================================================
// 2992. 自整除排列的数量 - 方法二：状态压缩 + 动态规划
// 【算法思路】
// 将记忆化搜索改为自底向上的状压 DP：令 f[mask] 表示已使用数字集合为 mask（第 j-1 位对应数字 j）时，构成前 popcount(mask) 个位置的合法排列数。
// 初始化 f[0] = 1；从小到大枚举 mask，令 i = popcount(mask) 为当前最后填入的位置，枚举 mask 中包含的每个数字 j，若 gcd(i, j) == 1，则由 f[mask ^ (1 << (j - 1))] 累加转移而来。
// 【图示推演】
// 以 n = 2 为例（位 0 对应数字 1，位 1 对应数字 2）：
//   f[00] = 1
//   mask = 01 (i=1, 仅含数字 1): gcd(1,1)=1 -> f[01] += f[00] = 1
//   mask = 10 (i=1, 仅含数字 2): gcd(1,2)=1 -> f[10] += f[00] = 1
//   mask = 11 (i=2, 含 1 和 2): j=1 时 gcd(2,1)=1 -> f[11] += f[10] = 1；j=2 时 gcd(2,2)=2!=1 跳过
// 最终答案 f[11] = 1（对应排列 [2, 1]）。
// 【复杂度分析】
// 时间复杂度 O(n * 2^n)，枚举 2^n 个状态及 n 个末位数字；空间复杂度 O(2^n)。
// ============================================================================

function selfDivisiblePermutationCount(n: number): number {
    const f: number[] = Array(1 << n).fill(0);
    f[0] = 1;
    for (let mask = 0; mask < 1 << n; ++mask) {
        // i 表示当前已选数字个数，即最后一个填入的位置编号
        const i = bitCount(mask);
        for (let j = 1; j <= n; ++j) {
            // 枚举最后一个填入的数字 j，需在 mask 中且与位置 i 互质
            if ((mask >> (j - 1)) & 1 && gcd(i, j) === 1) {
                // 从去掉数字 j 后的子状态累加转移方案数
                f[mask] += f[mask ^ (1 << (j - 1))];
            }
        }
    }
    return f.at(-1)!;
}

function gcd(a: number, b: number): number {
    while (b !== 0) {
        const t = a % b;
        a = b;
        b = t;
    }
    return a;
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
