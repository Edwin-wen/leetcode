// clang-format off
// ============================================================================
// 125. 验证回文串 - 方法一：双指针
//
// 【算法思路】
// 回文验证要求忽略非字母数字字符，且不区分字母大小写，原地验证无需先拷贝清洗后的新字符串。
// 使用左右指针 i、j 分别从字符串首尾出发向中间逼近：遇到非字母或非数字字符时直接跳过（移动对应指针）。
// 当两端均停留在有效字符上时，将二者统一转为小写比较：若不相等则直接返回 false，相等则双指针同时内移直至相遇。
//
// 【图示推演】
// 示例：s = 「A man, a plan, a canal: Panama」
// i=0('A'), j=29('a') -> 均有效且小写相等 'a'=='a' -> i++, j--
// i=1(' ') 非字母数字  -> 跳过 i++ 到 i=2('m')
// j=28('m')            -> 小写相等 'm'=='m' -> 继续向中间推进
// 全程无不等字符直到 i >= j -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，双指针共最多遍历每个字符一次，n 为字符串长度。
// - 空间复杂度：O(1)，仅使用两个索引指针。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPalindrome(String s) {
        // 双指针指向字符串首尾位置
        int i = 0, j = s.length() - 1;
        while (i < j) {
            // 若左或右字符非字母数字则移动对应指针跳过
            if (!Character.isLetterOrDigit(s.charAt(i))) {
                ++i;
            } else if (!Character.isLetterOrDigit(s.charAt(j))) {
                --j;
            // 忽略大小写比较左右合法字符是否对称相等
            } else if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            } else {
                ++i;
                --j;
            }
        }
        return true;
    }
}