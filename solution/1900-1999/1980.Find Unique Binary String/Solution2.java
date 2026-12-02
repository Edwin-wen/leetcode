// clang-format off
// ============================================================================
// 1980. 找出不同的二进制字符串 - 方法二：康托对角线构造
//
// 【算法思路】
// 1. 运用康托尔对角线论证思想：构造长度为 n 的答案串 ans，令第 i 位 ans[i] 取 nums[i][i] 的相反字符（'0' 变 '1'，'1' 变 '0'）。
// 2. 这样构造出的 ans 与每一个 nums[i] 至少在第 i 位上不同，因此必然不在 nums 中。
//
// 【图示推演】
// 示例：nums = [「111」, 「011」, 「001」]
//   i=0: nums[0][0]='1' -> ans[0]='0'
//   i=1: nums[1][1]='1' -> ans[1]='0'
//   i=2: nums[2][2]='1' -> ans[2]='0' => 返回 「000」
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需读取 n 个对角线字符。
// 空间复杂度：O(1)（不计构造返回字符串所需空间）。
// ============================================================================
// clang-format on

class Solution {
    public String findDifferentBinaryString(String[] nums) {
        int n = nums.length;
        char[] ans = new char[n];
        // 康托对角线法：逐位取反 nums[i].charAt(i)
        for (int i = 0; i < n; i++) {
            // 保证 ans 与 nums[i] 至少在第 i 位不同
            ans[i] = nums[i].charAt(i) == '0' ? '1' : '0';
        }
        return new String(ans);
    }
}
