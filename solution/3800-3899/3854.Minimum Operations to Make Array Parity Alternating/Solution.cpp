// clang-format off
// ============================================================================
// 3854. 使数组奇偶交替的最少操作 - 方法一：贪心
// 【算法思路】
// 奇偶交替只有两种目标模式 k ∈ {0, 1}（偶数下标为偶或为奇），用 ((x - i) & 1) != k 判断下标 i 是否错位，每个错位元素只需 ±1 一次。
// 为使最终极差 max - min 最小，错位元素若等于原数组最小值 mn 则贪心 +1，若等于原数组最大值 mx 则贪心 -1，其余元素无论 +1 或 -1 都不超出 [mn, mx]；分别计算两种模式的 [操作次数, 极差] 取字典序较小者。
// 【图示推演】
// 以 nums = [-2, -3, 1, 4] 为例，mn = -3, mx = 4：
//   模式 k=0（偶位偶、奇位奇）：
//     i=0(-2,偶) 匹配；i=1(-3,奇) 匹配；i=2(1,奇) 错位 cnt=1；i=3(4,偶) 错位且为 mx -> 减 1 得 3, cnt=2
//     a = -3, b = 3 ==> 返回 [2, 6]
//   模式 k=1（偶位奇、奇位偶）：cnt = 2，极差更大，故取 [2, 6]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> makeParityAlternating(vector<int>& nums) {
        if (nums.size() == 1) {
            return {0, 0};
        }

        // 预处理原数组的全局最小值 mn 与最大值 mx
        auto [mnIt, mxIt] = minmax_element(nums.begin(), nums.end());
        int mn = *mnIt;
        int mx = *mxIt;

        auto f = [&](int k) {
            int cnt = 0;
            int a = INT_MAX;
            int b = INT_MIN;

            for (int i = 0; i < nums.size(); i++) {
                int x = nums[i];
                // 判断当前元素奇偶性是否偏离目标交替模式 k
                if (((x - i) & 1) != k) {
                    cnt++;
                    // 等于全局最小值时必须 +1 以压缩极差
                    if (x == mn) {
                        ++x;
                    // 等于全局最大值时必须 -1 以压缩极差
                    } else if (x == mx) {
                        --x;
                    }
                }
                a = min(a, x);
                b = max(b, x);
            }
            // 长度 >= 2 的奇偶交替数组极差至少为 1
            return vector<int>{cnt, max(1, b - a)};
        };

        vector<int> r0 = f(0);
        vector<int> r1 = f(1);

        return r0 < r1 ? r0 : r1;
    }
};
