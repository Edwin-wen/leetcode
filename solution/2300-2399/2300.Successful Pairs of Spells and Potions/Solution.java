// clang-format off
// ============================================================================
// 2300. 咒语和药水的成功对数 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 将药水数组 potions 升序排序后，对于每个咒语强度 v，成功配对条件 potions[j] * v >= success 具有单调性。
// 使用二分查找定位第一瓶满足 potions[j] >= ceil(success / v)（或 potions[j] * v >= success）的药水下标 i，则下标 [i, m - 1] 共 m - i 瓶药水均能与该咒语成功配对。
//
// 【图示推演】
// 以 spells = [5, 1, 3], potions = [1, 2, 3, 4, 5], success = 7 为例：
//   v = 5: 阈值 7/5 = 1.4 -> 首个 >= 1.4 的下标为 1 (值2) -> 成功数 5 - 1 = 4
//   v = 1: 阈值 7/1 = 7.0 -> 无满足元素，下标 5 -> 成功数 5 - 5 = 0
//   v = 3: 阈值 7/3 = 2.33 -> 首个 >= 2.33 的下标为 2 (值3) -> 成功数 5 - 2 = 3
//   返回 [4, 0, 3]。
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log m)，排序 potions 耗时 O(m log m)，n 次二分查找耗时 O(n log m)。
// 空间复杂度：O(log m)，为排序所需的栈空间（不计返回值数组）。
// ============================================================================
// clang-format on

class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        // 对药水强度升序排序，便于后续二分查找
        Arrays.sort(potions);
        int n = spells.length, m = potions.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            int left = 0, right = m;
            while (left < right) {
                int mid = (left + right) >> 1;
                // 用 long 乘法防溢出，二分查找首个满足条件的药水下标
                if ((long) spells[i] * potions[mid] >= success) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            // 从 left 到末尾的 m - left 瓶药水均可成功配对
            ans[i] = m - left;
        }
        return ans;
    }
}