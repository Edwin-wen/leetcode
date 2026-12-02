// clang-format off
// ============================================================================
// 2099. 找到和最大的长度为 K 的子序列 - 方法一：下标排序
//
// 【算法思路】
// 1. 和最大的长度为 k 的子序列必然由数组中最大的 k 个元素组成，且必须保持它们在原数组中的相对顺序。
// 2. 构造下标数组 idx = [0, 1, ..., n - 1]，先按对应元素值 nums[i] 升序排序，取出末尾的 k 个下标（对应最大的 k 个元素）。
// 3. 再将这 k 个下标按原下标大小升序排序，最后依次映射回 nums[i] 即得保持相对顺序的最大和子序列。
//
// 【图示推演】
// nums = [2, 1, 3, 3], k = 2
//   idx = [0, 1, 2, 3]
//   按 nums[i] 排序: idx = [1(值1), 0(值2), 2(值3), 3(值3)]
//   取后 k=2 个下标: [2, 3] -> 按原下标升序: [2, 3]
//   映射回元素值: [nums[2], nums[3]] = [3, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，对长度为 n 的下标数组排序，其中 n 为 nums 长度。
// 空间复杂度：O(n)，用于存储下标数组 idx。
// ============================================================================
// clang-format on

#include <ranges>

class Solution {
public:
    vector<int> maxSubsequence(vector<int>& nums, int k) {
        int n = nums.size();
        vector<int> idx(n);
        ranges::iota(idx, 0);
        // 按对应元素值升序排列下标，使最大 k 个元素的下标位于末尾
        ranges::sort(idx, [&](int i, int j) { return nums[i] < nums[j]; });
        // 对末尾 k 个下标按原位置升序排序，恢复相对顺序
        ranges::sort(idx | views::drop(n - k));
        vector<int> ans(k);
        for (int i = n - k; i < n; ++i) {
            // 按恢复后的下标顺序取出元素构成子序列
            ans[i - (n - k)] = nums[idx[i]];
        }
        return ans;
    }
};