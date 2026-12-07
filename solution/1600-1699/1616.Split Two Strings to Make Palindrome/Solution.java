// clang-format off
// ============================================================================
// 1616. 分割两个字符串得到回文串 - 方法一：双指针
// 【题目描述】
// 给你两个字符串 a 和 b ，它们长度相同。请你选择一个下标，将两个字符串都在 相同的下标 分割开。由 a 可以得到两个字符串： a_prefix 和 a_suffix ，满足 a = a_prefix + a_suffix_ ，同理，由 b 可以得到两个字符串 b_prefix 和 b_suffix ，满足 b = b_prefix + b_suffix 。请你判断 a_prefix + b_suffix 或者 b_prefix + a_suffix 能否构成回文串。
//
// 当你将一个字符串 s 分割成 s_prefix 和 s_suffix 时， s_suffix 或者 s_prefix 可以为空。比方说， s = "abc" 那么 "" + "abc" ， "a" + "bc" ， "ab" + "c" 和 "abc" + "" 都是合法分割。
//
// 如果 能构成回文字符串 ，那么请返回 true，否则返回 false 。
//
// 注意， x + y 表示连接字符串 x 和 y 。
//
// 示例 1：
//
// 输入：a = "x", b = "y"
// 输出：true
// 解释：如果 a 或者 b 是回文串，那么答案一定为 true ，因为你可以如下分割：
// a_prefix = "", a_suffix = "x"
// b_prefix = "", b_suffix = "y"
// 那么 a_prefix + b_suffix = "" + "y" = "y" 是回文串。
//
// 示例 2：
//
// 输入：a = "xbdef", b = "xecab"
// 输出：false
//
// 示例 3：
//
// 输入：a = "ulacfd", b = "jizalu"
// 输出：true
// 解释：在下标为 3 处分割：
// a_prefix = "ula", a_suffix = "cfd"
// b_prefix = "jiz", b_suffix = "alu"
// 那么 a_prefix + b_suffix = "ula" + "alu" = "ulaalu" 是回文串。
//
// 提示：
//
// - 1 <= a.length, b.length <= 10^5
//
// - a.length == b.length
//
// - a 和 b 都只包含小写英文字母
//
// 【算法思路】
// 要判断 aprefix + bsuffix 能否构成回文串，贪心地用双指针 i = 0（指向 a 头部）和 j = n - 1（指向 b 尾部）向中间匹配，只要 a[i] == b[j] 就同时收缩。
// 当匹配停止时：若 i >= j 说明已完全配对成功；否则剩余中间段 [i, j] 必须完全来自 a 或完全来自 b 且自身为回文串，即检查 a[i..j] 或 b[i..j] 是否回文。对称地再对 (b, a) 执行同样检查。
// 【图示推演】
// 以 a = 「ulacfd」, b = 「jizalu」 为例（n = 6）：
// check1(a, b)：i=0,j=5 a[0]='u'==b[5]='u'；i=1,j=4 'l'=='l'；i=2,j=3 'a'=='a'
// 收缩至 i=3, j=2（i >= j），说明 aprefix(「ula」) + bsuffix(「alu」) 已成回文
// 直接返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，双指针与回文校验均为线性扫描。
// 空间复杂度：O(1)，仅使用常数级指针变量（Python 切片版本为 O(n)）。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkPalindromeFormation(String a, String b) {
        // 对称检验两种前后缀拼接方式
        return check1(a, b) || check1(b, a);
    }

    private boolean check1(String a, String b) {
        int i = 0;
        int j = b.length() - 1;
        // 双指针从两端向内匹配 a 的前缀与 b 的后缀
        while (i < j && a.charAt(i) == b.charAt(j)) {
            i++;
            j--;
        }
        // 若停止时 i < j，检查中间段 a[i..j] 或 b[i..j] 是否回文
        return i >= j || check2(a, i, j) || check2(b, i, j);
    }

    private boolean check2(String a, int i, int j) {
        while (i < j && a.charAt(i) == a.charAt(j)) {
            i++;
            j--;
        }
        return i >= j;
    }
}