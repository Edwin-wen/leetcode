// clang-format off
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
// clang-format on

class Solution {
public:
    int countSubMultisets(const vector<int>& nums, int l, int r) {
        int cnt[20001] = {};
        int memo[20001] = {};
        const int mod = 1000000007;
        for (int n : nums) {
            ++cnt[n];
        }
        fill_n(memo, cnt[1] + 1, 1);
        for (int n = 2, total = cnt[1]; n <= r; ++n) {
            if (!cnt[n]) {
                continue;
            }
            int top = (cnt[n] + 1) * n;
            total += n * cnt[n];
            // 同余前缀和：以步长 n 正序累加，模拟不限次数选取 n
            for (int i = n, ii = min(total, r); i <= ii; ++i) {
                memo[i] = (memo[i] + memo[i - n]) % mod;
            }
            // 倒序扣除选取超过 cnt[n] 次的方案数，恢复多重背包限制
            for (int i = min(total, r); i >= top; --i) {
                memo[i] = (mod + memo[i] - memo[i - top]) % mod;
            }
        }
        // 累加区间 [l, r] 的方案数，并乘以 0 的可选方式 (cnt[0] + 1)
        return accumulate(memo + l, memo + r + 1, 0LL) * (cnt[0] + 1) % mod;
    }
};
