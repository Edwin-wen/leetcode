// clang-format off
// ============================================================================
// 3024. 三角形类型 - 方法一：排序 + 分类讨论
// 【算法思路】
// 将三条边升序排序后满足 a <= b <= c，此时三角形不等式简化为仅需检查最短两边之和 a + b > c。
// 若 a + b <= c 则无法构成三角形返回 none；否则依次判断：a == c 为等边 equilateral，a == b 或 b == c 为等腰 isosceles，其余为不等边 scalene。
// 【图示推演】
// 排序后 (a, b, c) 判定流程：
//   [3, 3, 3] -> 3+3>3 且 3==3 -> equilateral
//   [3, 4, 5] -> 3+4>5 且三边互异 -> scalene
//   [1, 2, 3] -> 1+2<=3 -> none
// 【复杂度分析】
// 时间复杂度 O(1)，仅对 3 个数排序并做常数次比较；空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    string triangleType(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        // 排序后若最短两边之和不大于最长边，则无法构成三角形
        if (nums[0] + nums[1] <= nums[2]) {
            return "none";
        }
        // 最小边等于最大边说明三边全等（等边三角形）
        if (nums[0] == nums[2]) {
            return "equilateral";
        }
        // 存在相邻两边相等则为等腰三角形
        if (nums[0] == nums[1] || nums[1] == nums[2]) {
            return "isosceles";
        }
        return "scalene";
    }
};