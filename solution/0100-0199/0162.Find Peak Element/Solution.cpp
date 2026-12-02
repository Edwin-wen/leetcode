// clang-format off
// ============================================================================
// 162. 寻找峰值 - 方法一：二分查找
//
// 【算法思路】
// 由于相邻元素互不相等且两端外侧视为 -∞，沿上升方向走必然能在边界前遇到一个严格局部最大值。
// 在区间 [left, right] 上取中点 mid，比较 nums[mid] 与 nums[mid + 1]：
// 若 nums[mid] > nums[mid + 1]，说明 mid 处于下坡或本身已是峰值，左侧 [left, mid] 必含峰值，令 right = mid；
// 否则 nums[mid] < nums[mid + 1]，说明 mid 处于上坡，右侧 [mid + 1, right] 必含峰值，令 left = mid + 1。
// 循环维持不变式「区间 [left, right] 内至少存在一个峰值」，最终 left == right 即为峰值下标。
//
// 【图示推演】
// nums = [1, 2, 1, 3, 5, 6, 4]  (n = 7, 下标 0..6)
//   初始: left=0, right=6 -> mid=3: nums[3]=3 < nums[4]=5 (上坡) -> left=4
//   下轮: left=4, right=6 -> mid=5: nums[5]=6 > nums[6]=4 (下坡) -> right=5
//   下轮: left=4, right=5 -> mid=4: nums[4]=5 < nums[5]=6 (上坡) -> left=5
//   结束: left == right == 5 -> 返回峰值下标 5 (nums[5]=6)
//
// 【复杂度分析】
// 时间复杂度：O(log n)，每次比较将候选区间缩小一半。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int findPeakElement(vector<int>& nums) {
        int left = 0, right = nums.size() - 1;
        // 保持区间 [left, right] 内必有峰值的循环不变式，left == right 时收敛
        while (left < right) {
            int mid = left + right >> 1;
            // mid > mid+1 说明右侧下坡，mid 本身可能是峰值，保留在左半区间
            if (nums[mid] > nums[mid + 1]) {
                right = mid;
            } else {
                // mid < mid+1 说明右侧上坡，mid 必不是峰值且右侧必达峰值，丢弃 mid
                left = mid + 1;
            }
        }
        return left;
    }
};