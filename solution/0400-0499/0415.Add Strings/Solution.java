// clang-format off
// ============================================================================
// 415. 字符串相加 - 方法一：双指针模拟竖式加法
//
// 【题目描述】
// 给定两个字符串形式的非负整数 num1 和num2 ，计算它们的和并同样以字符串形式返回。
//
// 你不能使用任何內建的用于处理大整数的库（比如 BigInteger）， 也不能直接将输入的字符串转换为整数形式。
//
// 示例 1：
//
// 输入：num1 = "11", num2 = "123"
// 输出："134"
//
// 示例 2：
//
// 输入：num1 = "456", num2 = "77"
// 输出："533"
//
// 示例 3：
//
// 输入：num1 = "0", num2 = "0"
// 输出："0"
//
// 提示：
//
// - 1 <= num1.length, num2.length <= 10^4
//
// - num1 和num2 都只包含数字 0-9
//
// - num1 和num2 都不包含任何前导零
//
// 【算法思路】
// 使用双指针 i、j 分别指向 num1 和 num2 的最末位（最低位），并用变量 c 记录进位。
// 每轮取对应位数字（指针越界则视作 0）与进位 c 相加，将和的个位 (c % 10) 追加到结果尾部，十位 (c / 10) 作为新的进位，直到两串均走完且进位归零。
// 由于结果是按从低位到高位的顺序收集的，最后整体反转即得答案（部分语言文件额外附带了大数减法 subStrings）。
//
// 【图示推演】
// 以 num1 = 「456」, num2 = 「77」为例：
//   i=2(6), j=1(7), c=0 -> sum=13 -> 写「3」, c=1
//   i=1(5), j=0(7), c=1 -> sum=13 -> 写「3」, c=1
//   i=0(4), j=-1(0), c=1 -> sum=5 -> 写「5」, c=0
//   倒序缓冲 [3, 3, 5] 反转后得到「533」
//
// 【复杂度分析】
// 时间复杂度：O(max(m, n))，m 和 n 分别为两字符串长度。
// 空间复杂度：O(1) 辅助空间（或 O(max(m, n)) 用于存放返回字符串缓冲）。
//
// 【语言实现说明】
// 除 addStrings 外，文件额外实现了支持大小比较与借位处理的高精度减法 subStrings。
// ============================================================================
// clang-format on

class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1, j = num2.length() - 1;
        StringBuilder ans = new StringBuilder();
        // 从末尾向前逐位相加，越界位按 0 处理直至进位清零
        for (int c = 0; i >= 0 || j >= 0 || c > 0; --i, --j) {
            int a = i < 0 ? 0 : num1.charAt(i) - '0';
            int b = j < 0 ? 0 : num2.charAt(j) - '0';
            c += a + b;
            ans.append(c % 10);
            c /= 10;
        }
        // 反转 StringBuilder 得到正序结果
        return ans.reverse().toString();
    }

    public String subStrings(String num1, String num2) {
        int m = num1.length(), n = num2.length();
        // subStrings：若 num1 数值小于 num2，记录负号并交换确保大减小
        boolean neg = m < n || (m == n && num1.compareTo(num2) < 0);
        if (neg) {
            String t = num1;
            num1 = num2;
            num2 = t;
        }
        int i = num1.length() - 1, j = num2.length() - 1;
        StringBuilder ans = new StringBuilder();
        for (int c = 0; i >= 0; --i, --j) {
            c = (num1.charAt(i) - '0') - c - (j < 0 ? 0 : num2.charAt(j) - '0');
            ans.append((c + 10) % 10);
            c = c < 0 ? 1 : 0;
        }
        // 剥离减法结果高位多余的零，至少保留一位数字
        while (ans.length() > 1 && ans.charAt(ans.length() - 1) == '0') {
            ans.deleteCharAt(ans.length() - 1);
        }
        if (neg) {
            ans.append('-');
        }
        return ans.reverse().toString();
    }
}