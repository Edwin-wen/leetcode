// ============================================================================
// 1283. 使结果不超过阈值的最小除数 - 方法一：二分查找答案
// 【算法思路】
// 除数 v 越大，每个元素向上取整后的商之和 sum(ceil(nums[i] / v)) 单调不增，具备二段单调性。
// 因此在区间 [1, max(nums)] 上二分查找最小的合法除数：每次取中点 mid，计算向上取整商之和 s = sum((x + mid - 1) / mid)。
// 若 s <= threshold，说明 mid 满足条件且可能存在更小的除数，令 r = mid；否则除数过小，令 l = mid + 1。
// 【图示推演】
// 示例 1：nums = [1, 2, 5, 9], threshold = 6，初始 l = 1, r = 9
//   mid = 5 -> ceil(1/5)+ceil(2/5)+ceil(5/5)+ceil(9/5) = 1+1+1+2 = 5 <= 6 -> r = 5
//   mid = 3 -> 1+1+2+3 = 7 > 6 -> l = 4
//   mid = 4 -> 1+1+2+3 = 7 > 6 -> l = 5
//   此时 l == r == 5，返回 5
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M = max(nums)；空间复杂度：O(1)。
// ============================================================================

public class Solution {
    public int SmallestDivisor(int[] nums, int threshold) {
        int l = 1;
        // 二分上界取数组最大值
        int r = nums.Max();
        while (l < r) {
            int mid = (l + r) >> 1;
            int s = 0;
            foreach (int x in nums) {
                // 计算 ceil(x / mid) 并累加
                s += (x + mid - 1) / mid;
            }
            // 满足阈值条件则收缩右边界，否则增大左边界
            if (s <= threshold) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
