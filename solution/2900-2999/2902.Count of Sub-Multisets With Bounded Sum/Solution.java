// clang-format off
// ============================================================================
// 2902. 和带限制的子多重集合的数目 - 方法一：多重背包 + 同余前缀和优化
//
// 【题目描述】
// 给你一个下标从 0 开始的非负整数数组 nums 和两个整数 l 和 r 。
//
// 请你返回 nums 中子多重集合的和在闭区间 [l, r] 之间的 子多重集合的数目 。
//
// 由于答案可能很大，请你将答案对 10^9 + 7 取余后返回。
//
// 子多重集合 指的是从数组中选出一些元素构成的 无序 集合，每个元素 x 出现的次数可以是 0, 1, ..., occ[x] 次，其中 occ[x] 是元素 x 在数组中的出现次数。
//
// 注意：
//
// - 如果两个子多重集合中的元素排序后一模一样，那么它们两个是相同的 子多重集合 。
//
// - 空 集合的和是 0 。
//
// 示例 1：
//
// 输入：nums = [1,2,2,3], l = 6, r = 6
// 输出：1
// 解释：唯一和为 6 的子集合是 {1, 2, 3} 。
//
// 示例 2：
//
// 输入：nums = [2,1,4,2,7], l = 1, r = 5
// 输出：7
// 解释：和在闭区间 [1, 5] 之间的子多重集合为 {1} ，{2} ，{4} ，{2, 2} ，{1, 2} ，{1, 4} 和 {1, 2, 2} 。
//
// 示例 3：
//
// 输入：nums = [1,2,1,3,5,2], l = 3, r = 5
// 输出：9
// 解释：和在闭区间 [3, 5] 之间的子多重集合为 {3} ，{5} ，{1, 2} ，{1, 3} ，{2, 2} ，{2, 3} ，{1, 1, 2} ，{1, 1, 3} 和 {1, 2, 2} 。
//
// 提示：
//
// - 1 <= nums.length <= 2 * 10^4
//
// - 0 <= nums[i] <= 2 * 10^4
//
// - nums 的和不超过 2 * 10^4 。
//
// - 0 <= l <= r <= 2 * 10^4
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