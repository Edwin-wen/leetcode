// clang-format off
// ============================================================================
// 2616. 最小化数对的最大差值 - 方法一：二分查找 + 贪心
// 【算法思路】
// 最大差值上限 diff 具有单调性：若上限为 diff 时能选出至少 p 对，则更大的上限也一定可行，因此对答案进行二分查找。
// 先将 nums 升序排序，使差值最小的配对必然优先出现在相邻元素之间。
// 检验给定上限 diff 时从左到右贪心匹配：若 nums[i + 1] - nums[i] <= diff，则立刻配对（cnt++ 并跳过这两个下标 i += 2），否则只跳过 i（i += 1），最后判断 cnt >= p。
// 【图示推演】
// nums = [10, 1, 2, 7, 1, 3], p = 2 -> 排序后 [1, 1, 2, 3, 7, 10]：
//   检验 diff = 0: (1,1) 配对 -> cnt = 1 < 2 (不可行)
//   检验 diff = 1: (1,1) 配对跳过 -> (2,3) 配对跳过 -> cnt = 2 >= 2 (可行)
//   二分收敛于最小可行差值 1
// 【复杂度分析】
// 时间复杂度：O(n log n + n log M)，其中 M = max(nums) - min(nums)。
// 空间复杂度：O(log n)，排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimizeMax(vector<int>& nums, int p) {
        // 升序排序，使最优配对优先在相邻元素间产生
        sort(nums.begin(), nums.end());
        int n = nums.size();
        int l = 0, r = nums[n - 1] - nums[0] + 1;
        auto check = [&](int diff) -> bool {
            int cnt = 0;
            for (int i = 0; i < n - 1; ++i) {
                // 贪心匹配：相邻差不超过 diff 则立即配对并跳过两个元素
                if (nums[i + 1] - nums[i] <= diff) {
                    ++cnt;
                    ++i;
                }
            }
            return cnt >= p;
        };
        while (l < r) {
            // 二分枚举最小可行的最大差值
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};