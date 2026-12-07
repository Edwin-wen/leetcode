// clang-format off
// ============================================================================
// 1734. 解码异或后的排列 - 方法一：位运算（异或全集消元）
//
// 【题目描述】
// 给你一个整数数组 perm ，它是前 n 个正整数的排列，且 n 是个 奇数 。
//
// 它被加密成另一个长度为 n - 1 的整数数组 encoded ，满足 encoded[i] = perm[i] XOR perm[i + 1] 。比方说，如果 perm = [1,3,2] ，那么 encoded = [2,1] 。
//
// 给你 encoded 数组，请你返回原始数组 perm 。题目保证答案存在且唯一。
//
// 示例 1：
//
// 输入：encoded = [3,1]
// 输出：[1,2,3]
// 解释：如果 perm = [1,2,3] ，那么 encoded = [1 XOR 2,2 XOR 3] = [3,1]
//
// 示例 2：
//
// 输入：encoded = [6,5,4,6]
// 输出：[2,4,1,5,3]
//
// 提示：
//
// - 3 <= n < 10^5
//
// - n 是奇数。
//
// - encoded.length == n - 1
//
// 【算法思路】
// perm 是 1..n 的排列且 n 为奇数，因此全排列所有元素的异或和 b = 1 ^ 2 ^ ... ^ n 可直接算出。
// 由于 encoded[i] = perm[i] ^ perm[i+1]，将所有偶数下标的编码值异或：a = encoded[0] ^ encoded[2] ^ ... ^ encoded[n-3]，恰好等于 perm[0] ^ perm[1] ^ ... ^ perm[n-2]（除末元素外的所有元素异或和）。
// 因此末元素 perm[n-1] = a ^ b；随后从后向前利用 perm[i] = encoded[i] ^ perm[i+1] 线性还原整个排列。
//
// 【图示推演】
// 例：encoded = [3, 1], n = 3
//   全集异或 b = 1 ^ 2 ^ 3 = 0
//   偶数下标异或 a = encoded[0] = 3 (= perm[0] ^ perm[1])
//   末元素 perm[2] = a ^ b = 3 ^ 0 = 3
//   逆序还原：perm[1] = encoded[1] ^ perm[2] = 1 ^ 3 = 2
//             perm[0] = encoded[0] ^ perm[1] = 3 ^ 2 = 1 -> 返回 [1, 2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为排列长度，共需常数次线性遍历。
// - 空间复杂度：O(1)，不计返回数组，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> decode(vector<int>& encoded) {
        int n = encoded.size() + 1;
        int a = 0, b = 0;
        for (int i = 0; i < n - 1; i += 2) {
            // 求偶数下标 encoded 的异或和，等价于除末元素外的排列异或和
            a ^= encoded[i];
        }
        for (int i = 1; i <= n; ++i) {
            // 求 1..n 完整排列的异或和
            b ^= i;
        }
        vector<int> perm(n);
        // 两式异或消去前 n-1 项，得到末元素 perm[n-1]
        perm[n - 1] = a ^ b;
        for (int i = n - 2; ~i; --i) {
            // 从后向前利用 perm[i] = encoded[i] ^ perm[i+1] 逐项还原
            perm[i] = encoded[i] ^ perm[i + 1];
        }
        return perm;
    }
};