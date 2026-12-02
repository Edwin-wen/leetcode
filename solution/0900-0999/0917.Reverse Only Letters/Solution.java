// clang-format off
// ============================================================================
// 917. 仅仅反转字母 - 方法一：双指针
//
// 【算法思路】
// 1. 使用相向双指针 i = 0 和 j = n - 1 分别从字符串两端向中间扫描。
// 2. 左指针 i 跳过所有非英文字母，右指针 j 跳过所有非英文字母。
// 3. 若此时仍有 i < j，则交换两指针指向的字母并同时向中间收缩，直至双指针相遇。
//
// 【图示推演】
// 以 s = 「a-bC-dEf」 为例：
//   i=0('a'), j=7('f') -> 交换得 「f-bC-dEa」, i=1, j=6
//   i=1('-') 跳过至 i=2('b'), j=6('E') -> 交换得 「f-EC-dba」, i=3, j=5
//   i=3('C'), j=5('d') -> 交换得 「f-Ed-Cba」, i=4, j=4 结束。
//
// 【复杂度分析】
// - 时间复杂度：O(n)，双指针各最多遍历字符串一次。
// - 空间复杂度：O(n)（字符串不可变语言需转为字符数组；C++ 原地修改为 O(1)）。
// ============================================================================
// clang-format on

class Solution {
    public String reverseOnlyLetters(String s) {
        char[] cs = s.toCharArray();
        int i = 0, j = cs.length - 1;
        while (i < j) {
            // 左指针跳过非英文字母
            while (i < j && !Character.isLetter(cs[i])) {
                ++i;
            }
            // 右指针跳过非英文字母
            while (i < j && !Character.isLetter(cs[j])) {
                --j;
            }
            if (i < j) {
                // 交换两侧字母并收缩双指针
                char t = cs[i];
                cs[i] = cs[j];
                cs[j] = t;
                ++i;
                --j;
            }
        }
        return new String(cs);
    }
}