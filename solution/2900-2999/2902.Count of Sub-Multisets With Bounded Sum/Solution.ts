// ============================================================================
// 2902. 和带限制的子多重集合的数目 - 方法一：多重背包 + 同余前缀和优化
//
// 【算法思路】
// 数组总和不超过 2 * 10^4，不同数值个数至多 O(sqrt(S))，适合按数值频次做多重背包计数 DP。
// 定义 dp[i] 为和恰好为 i 的子多重集合方案数。对于每个正整数 num（出现 freq 次），先以步长 num 正序累加得到同余前缀和（等价于不限次数），再倒序减去超出 freq 次的部分 dp[i - (freq + 1) * num]。
// 元素 0 不改变集合和，可选 0..zeros 个，共 zeros + 1 种选择，最后将区间 [l, r] 的方案总和乘以 (zeros + 1) 并对 10^9 + 7 取模。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 3], l = 6, r = 6
// 频次：1->1, 2->2, 3->1；初始 dp = [1, 0, 0, 0, 0, 0, 0]
// 加入 1(x1): dp = [1, 1, 0, 0, 0, 0, 0]
// 加入 2(x2): 步长 2 前缀和后扣除 >=6 项 -> dp = [1, 1, 1, 1, 1, 1, 0]
// 加入 3(x1): 步长 3 前缀和后扣除 >=6 项 -> dp[6] = 1（对应 {1, 2, 3}）
//
// 【复杂度分析】
// - 时间复杂度：O(r * sqrt(S))，不同非零元素种类不超过 sqrt(2S)，每种元素 O(r) 转移。
// - 空间复杂度：O(r)，一维 DP 数组存储各和的方案数。
// ============================================================================

function countSubMultisets(nums: number[], l: number, r: number): number {
    const cnt: number[] = Array(20001).fill(0);
    const memo: number[] = Array(20001).fill(0);
    const mod: number = 1000000007;
    for (const n of nums) {
        cnt[n]++;
    }
    memo.fill(1, 0, cnt[1] + 1);
    let total: number = cnt[1];
    for (let n = 2; n <= r; ++n) {
        if (!cnt[n]) {
            continue;
        }
        const top: number = (cnt[n] + 1) * n;
        total += n * cnt[n];
        // 以步长 n 正序累加同余前缀和
        for (let i = n, ii = Math.min(total, r); i <= ii; ++i) {
            memo[i] = (memo[i] + memo[i - n]) % mod;
        }
        // 倒序扣除选取超过 cnt[n] 次的方案数
        for (let i = Math.min(total, r); i >= top; --i) {
            memo[i] = (mod + memo[i] - memo[i - top]) % mod;
        }
    }
    let result: number = 0;
    for (let i = l; i <= r; i++) {
        result = (result + memo[i]) % mod;
    }
    // 乘以 0 的可选方式 (cnt[0] + 1) 并取模
    return (result * (cnt[0] + 1)) % mod;
}
