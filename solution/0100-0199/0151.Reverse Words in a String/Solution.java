// clang-format off
// ============================================================================
// 151. 反转字符串中的单词 - 方法一：双指针提取单词
//
// 【算法思路】
// 利用双指针跳过前导、中间及尾随的多余空格，提取出每个独立单词：
// 1. 外层指针 i 跳过连续空格，定位到下一个单词的起点；
// 2. 内层指针 j 从 i 出发向后扫描至空格或串尾，截取单词 s[i..j) 放入单词列表；
// 3. 将所有提取出的单词列表整体反转，再用单个空格拼接为最终字符串。
//
// 【图示推演】
// 以 s = 「  hello   world  」 为例：
// 1) i 跳过前导空格停在 'h'，j 扫至 'o' 后 -> 提取 「hello」
// 2) i 跳过中间空格停在 'w'，j 扫至 'd' 后 -> 提取 「world」
// 3) words = [「hello」, 「world」] -> 反转后用单空格拼接 => 「world hello」
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针顺序扫描字符串及反转拼接均为线性时间。
// 空间复杂度：O(n)，保存提取出的单词列表与结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String reverseWords(String s) {
        List<String> words = new ArrayList<>();
        int n = s.length();
        for (int i = 0; i < n;) {
            // 指针 i 跳过所有连续空格
            while (i < n && s.charAt(i) == ' ') {
                ++i;
            }
            if (i < n) {
                StringBuilder t = new StringBuilder();
                int j = i;
                // 指针 j 扫描至下一空格或串尾，拼接完整单词
                while (j < n && s.charAt(j) != ' ') {
                    t.append(s.charAt(j++));
                }
                words.add(t.toString());
                i = j;
            }
        }
        // 反转单词列表并以单空格串联返回
        Collections.reverse(words);
        return String.join(" ", words);
    }
}