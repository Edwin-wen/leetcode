// clang-format off
// ============================================================================
// 163. 缺失的区间 - 方法一：模拟
//
// 【算法思路】
// 数组 nums 严格有序且元素均位于 [lower, upper] 内，所有缺失数字自然被 nums 中的元素分割成三类空隙：
// 1. 特判：若 nums 为空，则整个闭区间 [lower, upper] 均缺失；
// 2. 左端空隙：若 nums[0] > lower，则 [lower, nums[0] - 1] 缺失；
// 3. 中间与右端空隙：对相邻元素 nums[i-1], nums[i]，若差值 > 1，则 [nums[i-1] + 1, nums[i] - 1] 缺失；若 nums[n-1] < upper，则 [nums[n-1] + 1, upper] 缺失。
//
// 【图示推演】
// nums = [0, 1, 3, 50, 75], lower = 0, upper = 99
//   左端: nums[0]=0 == lower -> 无缺失
//   中间: (0,1)差1; (1,3)->[2,2]; (3,50)->[4,49]; (50,75)->[51,74]
//   右端: nums[4]=75 < upper=99 -> 补齐 [76,99]
//   结果: [[2,2], [4,49], [51,74], [76,99]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，顺序扫描一遍数组即可完成，其中 n 为 nums 长度。
// 空间复杂度：O(1)（不计返回结果所占空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> findMissingRanges(vector<int>& nums, int lower, int upper) {
        int n = nums.size();
        // 空数组特判：整个目标闭区间 [lower, upper] 全部缺失
        if (n == 0) {
            return {{lower, upper}};
        }
        vector<vector<int>> ans;
        // 检查下界 lower 到首元素 nums[0] 之间是否存在前置缺失区间
        if (nums[0] > lower) {
            ans.push_back({lower, nums[0] - 1});
        }
        for (int i = 1; i < nums.size(); ++i) {
            // 仅当相邻两数差值大于 1 时，两者之间才存在未被覆盖的整数
            if (nums[i] - nums[i - 1] > 1) {
                ans.push_back({nums[i - 1] + 1, nums[i] - 1});
            }
        }
        // 检查尾元素 nums[n-1] 到上界 upper 之间是否存在后置缺失区间
        if (nums[n - 1] < upper) {
            ans.push_back({nums[n - 1] + 1, upper});
        }
        return ans;
    }
};