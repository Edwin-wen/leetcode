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
    static final int MOD = 1_000_000_007;
    public int countSubMultisets(List<Integer> nums, int l, int r) {
        Map<Integer, Integer> count = new HashMap<>();
        int total = 0;
        for (int num : nums) {
            total += num;
            if (num <= r) {
                count.merge(num, 1, Integer::sum);
            }
        }
        if (total < l) {
            return 0;
        }
        r = Math.min(r, total);
        int[] dp = new int[r + 1];
        // 元素 0 有 cnt[0] + 1 种选法，直接初始化为 dp[0]
        dp[0] = count.getOrDefault(0, 0) + 1;
        count.remove(Integer.valueOf(0));
        int sum = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int num = e.getKey();
            int c = e.getValue();
            sum = Math.min(sum + c * num, r);
            // prefix part
            // dp[i] = dp[i] + dp[i - num] + ... + dp[i - c*num] + dp[i-(c+1)*num] + ... + dp[i %
            // num]
            // 以步长 num 正序累加同余前缀和
            for (int i = num; i <= sum; i++) {
                dp[i] = (dp[i] + dp[i - num]) % MOD;
            }
            int temp = (c + 1) * num;
            // correction part
            // subtract dp[i - (freq + 1) * num] to the end part.
            // leves dp[i] = dp[i] + dp[i-num] +...+ dp[i - c*num];
            // 倒序减去超出 c 次选取的非法方案数
            for (int i = sum; i >= temp; i--) {
                dp[i] = (dp[i] - dp[i - temp] + MOD) % MOD;
            }
        }
        int ans = 0;
        for (int i = l; i <= r; i++) {
            ans += dp[i];
            ans %= MOD;
        }
        return ans;
    }
}