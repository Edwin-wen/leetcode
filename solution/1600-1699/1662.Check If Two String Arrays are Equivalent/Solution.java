// clang-format off
// ============================================================================
// 1662. 检查两个字符串数组是否相等 - 方法一：字符串拼接
//
// 【算法思路】
// 直接将 word1 和 word2 中的所有字符串按顺序拼接成两个完整字符串，
// 然后比较拼接后的两个字符串是否完全相等。
//
// 【图示推演】
// 示例：word1 = [「ab」, 「c」], word2 = [「a」, 「bc」]
//   拼接 word1 -> 「abc」
//   拼接 word2 -> 「abc」
//   两者相等 -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(m)，其中 m 为两数组中所有字符的总长度。
// 空间复杂度：O(m)，拼接后的新字符串占用空间。
// ============================================================================
// clang-format on

class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        // 使用 String.join 拼接两数组并比较结果字符串
        return String.join("", word1).equals(String.join("", word2));
    }
}