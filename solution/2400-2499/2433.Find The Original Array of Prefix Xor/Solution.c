// clang-format off
// ============================================================================
// 2433. 找出前缀异或的原始数组 - 方法一：位运算
//
// 【题目描述】
// 给你一个长度为 n 的 整数 数组 pref 。找出并返回满足下述条件且长度为 n 的数组 arr ：
//
// - pref[i] = arr[0] ^ arr[1] ^ ... ^ arr[i].
//
// 注意 ^ 表示 按位异或（bitwise-xor）运算。
//
// 可以证明答案是 唯一 的。
//
// 示例 1：
//
// 输入：pref = [5,2,0,3,1]
// 输出：[5,7,2,3,2]
// 解释：从数组 [5,7,2,3,2] 可以得到如下结果：
// - pref[0] = 5
// - pref[1] = 5 ^ 7 = 2
// - pref[2] = 5 ^ 7 ^ 2 = 0
// - pref[3] = 5 ^ 7 ^ 2 ^ 3 = 3
// - pref[4] = 5 ^ 7 ^ 2 ^ 3 ^ 2 = 1
//
// 示例 2：
//
// 输入：pref = [13]
// 输出：[13]
// 解释：pref[0] = arr[0] = 13
//
// 提示：
//
// - 1 <= pref.length <= 10^5
//
// - 0 <= pref[i] <= 10^6
//
// 【算法思路】
// 由题意 pref[i] = arr[0] ^ arr[1] ^ ... ^ arr[i]，且 pref[i-1] = arr[0] ^ ... ^ arr[i-1]。
// 利用异或的自反性（x ^ x = 0），将两式异或即可消去前 i-1 项，得到 arr[i] = pref[i-1] ^ pref[i]（其中 arr[0] = pref[0]）。
//
// 【图示推演】
// 示例：pref = [5, 2, 0, 3, 1]
// arr[0] = pref[0] = 5
// arr[1] = pref[0] ^ pref[1] = 5 ^ 2 = 7
// arr[2] = pref[1] ^ pref[2] = 2 ^ 0 = 2
// arr[3] = pref[2] ^ pref[3] = 0 ^ 3 = 3
// arr[4] = pref[3] ^ pref[4] = 3 ^ 1 = 2 -> 返回 [5, 7, 2, 3, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组 pref 的长度，一次遍历即可还原。
// - 空间复杂度：O(1)（不计返回值数组占用空间）。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* findArray(int* pref, int prefSize, int* returnSize) {
    int* res = (int*) malloc(sizeof(int) * prefSize);
    // 首项 arr[0] 即为 pref[0]
    res[0] = pref[0];
    for (int i = 1; i < prefSize; i++) {
        // 利用异或逆运算还原 arr[i] = pref[i-1] ^ pref[i]
        res[i] = pref[i - 1] ^ pref[i];
    }
    *returnSize = prefSize;
    return res;
}