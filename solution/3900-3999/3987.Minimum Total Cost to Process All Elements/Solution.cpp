// clang-format off
// ============================================================================
// 3987. 处理所有元素的成本 - 方法一：模拟
// 【算法思路】
// 第 i 次补充资源的成本为 i，若累计补充 cnt 次，总成本为等差数列之和 cnt * (cnt + 1) / 2，单调递增，因此最小化总成本等价于最小化操作次数 cnt。
// 从左到右模拟处理每个元素 x，维护当前剩余资源 cur（初始为 k）：若 cur < x，则至少需要补充 m = ceil((x - cur) / k) 次资源，更新 cur += m * k 与 cnt += m，再扣除 cur -= x。最后计算三角形数并对 10^9 + 7 取模。
// 【图示推演】
// 示例：nums = [1, 2, 3, 4], k = 4，初始 cur = 4, cnt = 0
//   x=1: cur=4 >= 1 -> cur = 3
//   x=2: cur=3 >= 2 -> cur = 1
//   x=3: diff = 3-1 = 2 > 0 -> m = ceil(2/4) = 1, cur = 1+4-3 = 2, cnt = 1
//   x=4: diff = 4-2 = 2 > 0 -> m = ceil(2/4) = 1, cur = 2+4-4 = 2, cnt = 2
// 总成本 = 2 * 3 / 2 = 3。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组 nums 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(vector<int>& nums, int k) {
        const int MOD = 1'000'000'007;
        long long cnt = 0;
        long long cur = k;

        for (int x : nums) {
            // 计算处理当前元素 x 尚缺少的资源量 diff
            long long diff = (long long) x - cur;
            if (diff > 0) {
                // 向上取整求最少补充次数 m = ceil(diff / k)
                long long m = (diff + k - 1LL) / k;
                cur += m * k;
                cnt += m;
            }
            // 扣除处理当前元素消耗的资源 x
            cur -= x;
        }

        cnt %= MOD;
        // 用等差数列求和公式 cnt*(cnt+1)/2 计算总成本并取模
        return (cnt + 1) * cnt / 2 % MOD;
    }
};