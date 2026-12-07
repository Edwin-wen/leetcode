// clang-format off
// ============================================================================
// 3069. 将元素分配到两个数组中 I - 方法一：模拟
//
// 【算法思路】
// 1. 初始化两个数组 arr1 = [nums[0]] 和 arr2 = [nums[1]]。
// 2. 从下标 2 开始遍历 nums，每次比较 arr1 与 arr2 的最后一个元素：若 arr1 末项更大则追加到 arr1，否则追加到 arr2。
// 3. 遍历结束后将 arr2 拼接到 arr1 末尾并返回。
//
// 【图示推演】
// 以 nums = [5, 4, 3, 8] 为例：
// 初始：arr1 = [5], arr2 = [4]
// x = 3：5 > 4 -> 追加到 arr1 -> arr1 = [5, 3], arr2 = [4]
// x = 8：3 < 4 -> 追加到 arr2 -> arr1 = [5, 3], arr2 = [4, 8]
// 拼接 arr1 + arr2 = [5, 3, 4, 8]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)，用于存储 arr1 和 arr2。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> resultArray(vector<int>& nums) {
        int n = nums.size();
        // 前两个元素分别放入 arr1 和 arr2
        vector<int> arr1 = {nums[0]};
        vector<int> arr2 = {nums[1]};
        for (int k = 2; k < n; ++k) {
            // 比较两数组末尾元素，较大者追加当前元素
            if (arr1.back() > arr2.back()) {
                arr1.push_back(nums[k]);
            } else {
                arr2.push_back(nums[k]);
            }
        }
        // 将 arr2 拼接到 arr1 末尾
        arr1.insert(arr1.end(), arr2.begin(), arr2.end());
        return arr1;
    }
};