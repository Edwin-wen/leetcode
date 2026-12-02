// clang-format off
// ============================================================================
// 1910. 删除一个字符串中所有出现的给定子字符串 - 方法一：循环查找替换
//
// 【算法思路】
// 由于删除最左侧的 part 后，其左右残留字符拼接起来可能产生新的 part，因此不能只扫描一遍。
// 在循环中反复查找 s 中最左侧出现的 part 并将其删除（替换为空串），直到 s 中不再包含 part 为止。
//
// 【图示推演】
// 示例: s = 「daabcbaabcbc」, part = 「abc」
// 第 1 轮删除最左 「abc」 -> 「dabaabcbc」
// 第 2 轮删除最左 「abc」 -> 「dababc」
// 第 3 轮删除最左 「abc」 -> 「dab」 (不含 「abc」，结束)
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 / m * m) = O(n^2)，其中 n、m 分别为 s 与 part 的长度。
// - 空间复杂度：O(n)，字符串替换产生的新串空间。
// ============================================================================
// clang-format on

class Solution {
    public String removeOccurrences(String s, String part) {
        // 循环检测 s 中是否包含 part
        while (s.contains(part)) {
            // 每次替换掉最左侧的一次出现
            s = s.replaceFirst(part, "");
        }
        return s;
    }
}