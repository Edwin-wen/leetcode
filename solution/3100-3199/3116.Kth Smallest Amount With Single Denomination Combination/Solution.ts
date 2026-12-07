// ============================================================================
// 3116. 单面值组合的第 K 小金额 - 方法一：二分查找 + 容斥原理
// 【算法思路】
// 能制造的金额集合是各面值正整数倍的并集，且「不超过 mx 的合法金额个数」随 mx 单调不减，因此可二分查找最小的 mx 使其个数 >= k。
// 统计不超过 mx 的合法金额个数时，由于 coins.length <= 15，利用二进制掩码枚举所有非空子集并应用容斥原理。
// 对每个非空子集求其最小公倍数 v（若中途 v > mx 可提前剪枝退出），子集大小为奇数则累加 floor(mx / v)，为偶数则减去 floor(mx / v)。
// 【图示推演】
// 示例：coins = [5, 2], k = 7
// 测试 mx = 12：子集 {5} -> 12╱5=2；子集 {2} -> 12╱2=6；子集 {5,2} lcm=10 -> -12╱10=-1
// 容斥合计 cnt = 2 + 6 - 1 = 7 >= k（满足，收缩右边界 r = 12）
// 测试 mx = 11：cnt = 11╱5 + 11╱2 - 11╱10 = 2 + 5 - 1 = 6 < k（不满足，l = 12）
// 二分收敛于 l = r = 12，返回 12。
// 【复杂度分析】
// 时间复杂度：O(n * 2^n * log(k * M))，其中 n 为硬币种数，M 为最大面额。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

function findKthSmallest(coins: number[], k: number): number {
    let [l, r] = [1n, BigInt(1e11)];
    const n = coins.length;
    const check = (mx: bigint): boolean => {
        let cnt = 0n;
        // 二进制枚举所有非空硬币子集，应用容斥原理
        for (let i = 1; i < 1 << n; ++i) {
            let v = 1n;
            for (let j = 0; j < n; ++j) {
                if ((i >> j) & 1) {
                    // 累求当前子集面额的最小公倍数，超过 mx 提前剪枝
                    v = lcm(v, BigInt(coins[j]));
                    if (v > mx) {
                        break;
                    }
                }
            }
            const m = bitCount(i);
            // 容斥符号：奇数个面额加，偶数个面额减
            if (m & 1) {
                cnt += mx / v;
            } else {
                cnt -= mx / v;
            }
        }
        return cnt >= BigInt(k);
    };
    // 二分查找满足合法金额数 >= k 的最小上界
    while (l < r) {
        const mid = (l + r) >> 1n;
        if (check(mid)) {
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

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
