// clang-format off
// ============================================================================
// 3823. 反转一个字符串里的字母后反转特殊字符 - 方法一：模拟
// 【算法思路】
// 字母与特殊字符各自在原先占据的下标集合内独立反转，互不干扰位置布局。
// 第一遍扫描字符串，将字母与特殊字符分别压入两个栈（或列表）a 和 b；第二遍按原字符串顺序遍历，若当前位置原本是字母则从 a 尾部弹出字符填回，否则从 b 尾部弹出字符填回，利用后进先出特性同步完成两类字符的逆序。
// 【图示推演】
// 以 s = 「)ebc#da@f(」 为例：
//   1. 分类入栈: 字母栈 a = [e, b, c, d, a, f], 特殊字符栈 b = [), #, @, (]
//   2. 按原占位弹栈回填:
//      原位: )  e  b  c  #  d  a  @  f  (
//      结果: (  f  a  d  @  c  b  #  e  )
// 【复杂度分析】
// 时间复杂度：O(n)，两次线性遍历字符串。
// 空间复杂度：O(n)，用于分别存储字母与特殊字符的两个栈。
// ============================================================================
// clang-format on

class Solution {
    public String reverseByType(String s) {
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        char[] t = s.toCharArray();
        for (char c : t) {
            // 第一遍扫描将字母与特殊字符分别追加到 a、b
            if (Character.isLetter(c)) {
                a.append(c);
            } else {
                b.append(c);
            }
        }
        int j = a.length(), k = b.length();
        for (int i = 0; i < t.length; ++i) {
            if (Character.isLetter(t[i])) {
                // 原位为字母时从 a 尾部倒序取出回填
                t[i] = a.charAt(--j);
            } else {
                // 原位为特殊字符时从 b 尾部倒序取出回填
                t[i] = b.charAt(--k);
            }
        }
        return new String(t);
    }
}
