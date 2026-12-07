// ============================================================================
// 3897. 连接二进制片段得到的最大值 - 方法一：排序 + 贪心
// 【算法思路】
// 为使拼接后的二进制串数值最大，需令高位尽可能多地出现 1。将每个片段 (cnt1, cnt0) 分为三组：全 1 片段（cnt0 == 0）最先且按 cnt1 降序；既有 1 又有 0 的片段次之，按 cnt1 降序、cnt0 升序；全 0 片段（cnt1 == 0）垫后。
// 无需实际构造字符串：设总位数为 b，预处理 2^0..2^(b-1) mod (10^9 + 7)，按排序后的片段顺序从高位向低位推进，遇到 1 累加对应 2 的幂权值，遇到 0 直接跳过 cnt0 位。
// 【图示推演】
// 以 nums1 = [1, 2], nums0 = [1, 0] 为例：
//   片段 (1,1) 属第 1 组「10」，片段 (2,0) 属第 0 组「11」，总位数 b = 4
//   排序后顺序：[(2,0), (1,1)] -> 对应二进制串 「1110」
//   按位累加权值：2^3 + 2^2 + 2^1 = 8 + 4 + 2 = 14
// 【复杂度分析】
// 时间复杂度：O(n log n + m)，其中 m 为总位数；空间复杂度：O(n + m)。
// ============================================================================

function maxValue(nums1: number[], nums0: number[]): number {
    const MOD = 1_000_000_007;
    const pairs: [number, number][] = [];
    let b = 0;

    for (let i = 0; i < nums1.length; ++i) {
        pairs.push([nums1[i], nums0[i]]);
        b += nums1[i] + nums0[i];
    }

    const group = ([x, y]: [number, number]): number => {
        // 按全 1、混合、全 0 分三组贪心排序以最大化拼接字典序
        if (y === 0) {
            return 0;
        }
        if (x > 0) {
            return 1;
        }
        return 2;
    };

    pairs.sort((a, c) => {
        const g1 = group(a);
        const g2 = group(c);
        if (g1 !== g2) {
            return g1 - g2;
        }
        if (g1 === 0) {
            return c[0] - a[0];
        }
        if (g1 === 1) {
            if (a[0] !== c[0]) {
                return c[0] - a[0];
            }
            return a[1] - c[1];
        }
        return a[1] - c[1];
    });

    const p = Array<number>(b).fill(1);
    for (let i = 1; i < b; ++i) {
        // 预处理 2 的各次幂对 MOD 取模的结果
        p[i] = (p[i - 1] * 2) % MOD;
    }

    let ans = 0;
    --b;
    for (let [cnt1, cnt0] of pairs) {
        while (cnt1 > 0) {
            // 从最高位起依次累加每个 1 的位权并跳过后续 cnt0 个 0
            ans = (ans + p[b]) % MOD;
            --b;
            --cnt1;
        }
        b -= cnt0;
    }
    return ans;
}
