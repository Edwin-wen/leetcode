// clang-format off
// ============================================================================
// 18. 四数之和 - 方法一：排序 + 双指针
//
// 【算法思路】
// 先对数组升序排序，使相等元素相邻以便去重，并为内层双指针提供单调性；若数组长度不足 4 则直接返回空列表。
// 使用两层循环分别枚举四元组的前两个元素 nums[i] 与 nums[j]（i < j），并在每一层跳过与前一个相同的元素避免重复组合。
// 固定前两个数后，用左右指针 k = j + 1 与 l = n - 1 在剩余有序区间中夹逼：计算四数之和 x（部分强类型语言需用 64 位整数防溢出），小于 target 右移 k，大于 target 左移 l，相等则记录四元组并对 k、l 进行相邻去重。
//
// 【图示推演】
// 示例：nums = [1, 0, -1, 0, -2, 2], target = 0 -> 排序后 [-2, -1, 0, 0, 1, 2]
// i=0(-2), j=1(-1): k=2(0), l=5(2) -> sum=-1 < 0 -> k=3(0) -> sum=-1 < 0 -> k=4(1) -> sum=0 收集 [-2,-1,1,2]
// i=0(-2), j=2(0):  k=3(0), l=5(2) -> sum=0 收集 [-2,0,0,2]
// i=1(-1), j=2(0):  k=3(0), l=4(1) -> sum=0 收集 [-1,0,0,1]
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，排序耗时 O(n log n)，两层枚举加双指针夹逼耗时 O(n^3)，n 为数组长度。
// - 空间复杂度：O(log n)，排序所需的额外栈空间（不计返回值）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> fourSum(vector<int>& nums, int target) {
        int n = nums.size();
        vector<vector<int>> ans;
        if (n < 4) {
            return ans;
        }
        // 先升序排序以支持双指针单调搜索和相邻去重
        sort(nums.begin(), nums.end());
        for (int i = 0; i < n - 3; ++i) {
            // 外层去重：跳过重复的第一个数
            if (i && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < n - 2; ++j) {
                // 次层去重：跳过重复的第二个数
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int k = j + 1, l = n - 1;
                while (k < l) {
                    // 强转为 long long 防止四个 10^9 量级的整数相加溢出 32 位
                    long long x = (long long) nums[i] + nums[j] + nums[k] + nums[l];
                    if (x < target) {
                        ++k;
                    } else if (x > target) {
                        --l;
                    } else {
                        ans.push_back({nums[i], nums[j], nums[k++], nums[l--]});
                        // 收集四元组后跳过左右指针处的重复数字
                        while (k < l && nums[k] == nums[k - 1]) {
                            ++k;
                        }
                        while (k < l && nums[l] == nums[l + 1]) {
                            --l;
                        }
                    }
                }
            }
        }
        return ans;
    }
};