// clang-format off
// ============================================================================
// 1720. 解码异或后的数组 - 方法一：位运算（异或自反性）
//
// 【算法思路】
// 已知编码规则 encoded[i] = arr[i] ^ arr[i + 1]，利用异或的自反性（a ^ a = 0, a ^ 0 = a），两边同时异或 arr[i] 可得 arr[i + 1] = arr[i] ^ encoded[i]。
// 从已知首元素 arr[0] = first 出发，顺次与 encoded 中的每个元素异或，即可线性还原出完整的原数组 arr。
//
// 【图示推演】
// 例：encoded = [1, 2, 3], first = 1
//   ans[0] = 1
//   ans[1] = ans[0] ^ encoded[0] = 1 ^ 1 = 0
//   ans[2] = ans[1] ^ encoded[1] = 0 ^ 2 = 2
//   ans[3] = ans[2] ^ encoded[2] = 2 ^ 3 = 1  -> 返回 [1, 0, 2, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为原数组长度，遍历 encoded 一次即可。
// - 空间复杂度：O(1)，不计返回结果数组，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] decode(int[] encoded, int first) {
        int n = encoded.length;
        int[] ans = new int[n + 1];
        // 填入原数组首元素 first
        ans[0] = first;
        for (int i = 0; i < n; ++i) {
            // 利用 arr[i+1] = arr[i] ^ encoded[i] 顺次还原
            ans[i + 1] = ans[i] ^ encoded[i];
        }
        return ans;
    }
}