// clang-format off
// ============================================================================
// 2683. 相邻值的按位异或 - 方法一：位运算（全员异或和）
//
// 【题目描述】
// 下标从 0 开始、长度为 n 的数组 derived 是由同样长度为 n 的原始 二进制数组 original 通过计算相邻值的 按位异或（⊕）派生而来。
//
// 特别地，对于范围 [0, n - 1] 内的每个下标 i ：
//
// - 如果 i = n - 1 ，那么 derived[i] = original[i] ⊕ original[0]
//
// - 否则 derived[i] = original[i] ⊕ original[i + 1]
//
// 给你一个数组 derived ，请判断是否存在一个能够派生得到 derived 的 有效原始二进制数组 original 。
//
// 如果存在满足要求的原始二进制数组，返回 true ；否则，返回 false 。
//
// - 二进制数组是仅由 0 和 1 组成的数组。
//
// 示例 1：
//
// 输入：derived = [1,1,0]
// 输出：true
// 解释：能够派生得到 [1,1,0] 的有效原始二进制数组是 [0,1,0] ：
// derived[0] = original[0] ⊕ original[1] = 0 ⊕ 1 = 1
// derived[1] = original[1] ⊕ original[2] = 1 ⊕ 0 = 1
// derived[2] = original[2] ⊕ original[0] = 0 ⊕ 0 = 0
//
// 示例 2：
//
// 输入：derived = [1,1]
// 输出：true
// 解释：能够派生得到 [1,1] 的有效原始二进制数组是 [0,1] ：
// derived[0] = original[0] ⊕ original[1] = 1
// derived[1] = original[1] ⊕ original[0] = 1
//
// 示例 3：
//
// 输入：derived = [1,0]
// 输出：false
// 解释：不存在能够派生得到 [1,0] 的有效原始二进制数组。
//
// 提示：
//
// - n == derived.length
//
// - 1 <= n <= 10^5
//
// - derived 中的值不是 0 就是 1 。
//
// 【算法思路】
// 由题意 derived[i] = original[i] ^ original[(i+1) % n]，将 derived 中所有元素依次按位异或，原数组 original 的每个元素恰好出现两次而两两抵消，结果必为 0。
// 反之，只要 derived 的全体异或和为 0，任意固定 original[0] = 0 并依次递推 original[i+1] = original[i] ^ derived[i]，最后一项必自然满足环形约束；因此全体异或和等于 0 是充要条件。
//
// 【图示推演】
// 示例 1：derived = [1, 1, 0]
//   1 ^ 1 ^ 0 = 0 -> 满足充要条件，返回 true（如 original = [0, 1, 0]）
// 示例 2：derived = [1, 0]
//   1 ^ 0 = 1 != 0 -> 无法闭合首尾异或约束，返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n)，遍历数组计算一次异或和。
// - 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool doesValidArrayExist(vector<int>& derived) {
        int s = 0;
        for (int x : derived) {
            // 累加所有派生元素的按位异或和
            s ^= x;
        }
        // 全体异或和为 0 是存在有效原始数组的充要条件
        return s == 0;
    }
};