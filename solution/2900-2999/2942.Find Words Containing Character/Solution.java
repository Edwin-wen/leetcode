// clang-format off
// ============================================================================
// 2942. 查找包含给定字符的单词 - 方法一：线性遍历
//
// 【算法思路】
// 按顺序遍历字符串数组 words 中的每个单词 words[i]，检查字符 x 是否出现在该单词中。
// 若包含字符 x，则将下标 i 加入结果数组，遍历结束后返回结果数组即可。
//
// 【图示推演】
// 以 words = [「abc」, 「bcd」, 「aaaa」, 「cbc」], x = 'a' 为例：
//   i=0 (「abc」):  包含 'a' -> 加入 0
//   i=1 (「bcd」):  不含 'a' -> 跳过
//   i=2 (「aaaa」): 包含 'a' -> 加入 2
//   i=3 (「cbc」):  不含 'a' -> 跳过，最终返回 [0, 2]
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有单词的总字符数。
// 空间复杂度：O(1)，除返回结果外仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < words.length; ++i) {
            // 检查当前单词是否包含目标字符 x
            if (words[i].indexOf(x) != -1) {
                // 若包含则将当前单词下标加入答案
                ans.add(i);
            }
        }
        return ans;
    }
}