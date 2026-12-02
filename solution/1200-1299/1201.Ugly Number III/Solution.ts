// ============================================================================
// 1201. 丑数 III - 方法一：二分查找 + 容斥原理
// 【算法思路】
// 1. 记 f(x) 为 [1, x] 内能被 a、b 或 c 整除的正整数个数，由容斥原理可得 f(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(b,c) - x/lcm(a,c) + x/lcm(a,b,c)。
// 2. f(x) 随 x 单调不减，第 n 个丑数即为满足 f(x) >= n 的最小正整数 x；在 [1, 2*10^9] 上二分查找即可。
// 【图示推演】
// n = 3, a = 2, b = 3, c = 5 -> lcm: ab=6, bc=15, ac=10, abc=30
// 检验 x = 4: f(4) = 4/2 + 4/3 + 4/5 - 0 - 0 - 0 + 0 = 2 + 1 + 0 = 3 >= 3
// 检验 x = 3: f(3) = 1 + 1 + 0 = 2 < 3 -> 最小满足条件的 x = 4
// 【复杂度分析】
// 时间复杂度：O(log U + log(max(a,b,c)))，U = 2 * 10^9 为二分上界；空间复杂度：O(1)。
// ============================================================================

function nthUglyNumber(n: number, a: number, b: number, c: number): number {
    // 使用 BigInt 计算最小公倍数，避免 JS Number 精度溢出
    const ab = lcm(BigInt(a), BigInt(b));
    const bc = lcm(BigInt(b), BigInt(c));
    const ac = lcm(BigInt(a), BigInt(c));
    const abc = lcm(BigInt(a), bc);
    let l = 1n;
    let r = BigInt(2e9);
    while (l < r) {
        const mid = (l + r) >> 1n;
        // 容斥原理计算 [1, mid] 内的丑数个数
        const count =
            mid / BigInt(a) +
            mid / BigInt(b) +
            mid / BigInt(c) -
            mid / ab -
            mid / bc -
            mid / ac +
            mid / abc;
        // 根据计数与 n 的大小关系二分收缩区间
        if (count >= BigInt(n)) {
            r = mid;
        } else {
            l = mid + 1n;
        }
    }
    return Number(l);
}

function gcd(a: bigint, b: bigint): bigint {
    return b === 0n ? a : gcd(b, a % b);
}

function lcm(a: bigint, b: bigint): bigint {
    return (a * b) / gcd(a, b);
}
