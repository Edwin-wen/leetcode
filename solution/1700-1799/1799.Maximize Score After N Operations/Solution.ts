// ============================================================================
// 1799. N 次操作后的最大分数和 - 方法一：状态压缩 + 动态规划
//
// 【算法思路】
// 数组长度 m = 2n <= 14，可用 m 位二进制掩码 k 表示已使用的元素集合。
// 先预处理任意两元素的最大公约数 g[i][j]。定义 f[k] 为使用掩码 k 中元素能获得的最大分数和。
// 从小到大枚举状态 k，仅当 k 中 1 的个数 cnt 为偶数时合法，此时刚完成第 cnt/2 次操作：
// 枚举 k 中任意两个置位 i、j，从去除 i、j 后的子状态转移：f[k] = max(f[k], f[k ^ (1<<i) ^ (1<<j)] + cnt/2 * g[i][j])。
//
// 【图示推演】
// 示例: nums = [3, 4, 6, 8], m = 4
// 预处理 gcd: g[0][2]=gcd(3,6)=3, g[1][3]=gcd(4,8)=4
// 状态 k=0b0101 (选 3,6, cnt=2): f[0b0101] = f[0] + 1*3 = 3
// 状态 k=0b1111 (再选 4,8, cnt=4): f[0b1111] = max(..., f[0b0101] + 2*4) = 3 + 8 = 11
// 最终返回 f[(1<<m)-1] = 11。
//
// 【复杂度分析】
// 时间复杂度：O(2^m * m^2)，枚举 2^m 个状态及 O(m^2) 对元素。
// 空间复杂度：O(2^m)，用于存储状压 DP 数组 f。
// ============================================================================

function maxScore(nums: number[]): number {
    const m = nums.length;
    const f: number[] = new Array(1 << m).fill(0);
    const g: number[][] = new Array(m).fill(0).map(() => new Array(m).fill(0));
    for (let i = 0; i < m; ++i) {
        for (let j = i + 1; j < m; ++j) {
            // 预处理任意两数的最大公约数
            g[i][j] = gcd(nums[i], nums[j]);
        }
    }
    for (let k = 0; k < 1 << m; ++k) {
        // 统计当前状态已选元素个数，仅偶数个元素合法
        const cnt = bitCount(k);
        if (cnt % 2 === 0) {
            for (let i = 0; i < m; ++i) {
                if ((k >> i) & 1) {
                    for (let j = i + 1; j < m; ++j) {
                        if ((k >> j) & 1) {
                            // 枚举最后一次配对 (i, j)，计算转移得分并更新最大值
                            const t = f[k ^ (1 << i) ^ (1 << j)] + ~~(cnt / 2) * g[i][j];
                            f[k] = Math.max(f[k], t);
                        }
                    }
                }
            }
        }
    }
    return f[(1 << m) - 1];
}

function gcd(a: number, b: number): number {
    return b ? gcd(b, a % b) : a;
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
