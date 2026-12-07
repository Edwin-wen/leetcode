// clang-format off
// ============================================================================
// 2300. 咒语和药水的成功对数 - 方法一：排序 + 二分查找
//
// 【题目描述】
// 给你两个正整数数组 spells 和 potions ，长度分别为 n 和 m ，其中 spells[i] 表示第 i 个咒语的能量强度，potions[j] 表示第 j 瓶药水的能量强度。
//
// 同时给你一个整数 success 。一个咒语和药水的能量强度 相乘 如果 大于等于 success ，那么它们视为一对 成功 的组合。
//
// 请你返回一个长度为 n 的整数数组 pairs，其中 pairs[i] 是能跟第 i 个咒语成功组合的 药水 数目。
//
// 示例 1：
//
// 输入：spells = [5,1,3], potions = [1,2,3,4,5], success = 7
// 输出：[4,0,3]
// 解释：
// - 第 0 个咒语：5 * [1,2,3,4,5] = [5,10,15,20,25] 。总共 4 个成功组合。
// - 第 1 个咒语：1 * [1,2,3,4,5] = [1,2,3,4,5] 。总共 0 个成功组合。
// - 第 2 个咒语：3 * [1,2,3,4,5] = [3,6,9,12,15] 。总共 3 个成功组合。
// 所以返回 [4,0,3] 。
//
// 示例 2：
//
// 输入：spells = [3,1,2], potions = [8,5,8], success = 16
// 输出：[2,0,2]
// 解释：
// - 第 0 个咒语：3 * [8,5,8] = [24,15,24] 。总共 2 个成功组合。
// - 第 1 个咒语：1 * [8,5,8] = [8,5,8] 。总共 0 个成功组合。
// - 第 2 个咒语：2 * [8,5,8] = [16,10,16] 。总共 2 个成功组合。
// 所以返回 [2,0,2] 。
//
// 提示：
//
// - n == spells.length
//
// - m == potions.length
//
// - 1 <= n, m <= 10^5
//
// - 1 <= spells[i], potions[i] <= 10^5
//
// - 1 <= success <= 10^10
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
public:
    vector<int> successfulPairs(vector<int>& spells, vector<int>& potions, long long success) {
        // 对药水强度升序排序，便于后续二分查找
        ranges::sort(potions);
        const int m = potions.size();
        vector<int> ans;
        ans.reserve(spells.size());

        for (int v : spells) {
            // 二分查找首个强度大于等于 success / v 的药水位置
            auto it = ranges::lower_bound(potions, static_cast<double>(success) / v);
            ans.push_back(m - static_cast<int>(it - potions.begin()));
        }
        return ans;
    }
};
