// clang-format off
// ============================================================================
// 831. 隐藏个人信息 - 方法一：分类模拟
// 【算法思路】
// 输入保证是合法的电子邮箱或电话号码，通过是否包含 '@'（或首字符是否为字母）即可区分两类情况。
// 1）电子邮箱：全部转为小写，保留首字母，中间固定替换为 5 个星号 「*****」，再拼接上 '@' 前一个字母及之后的完整域名。
// 2）电话号码：过滤掉所有非数字分隔符，仅保留纯数字串；末尾 4 位固定拼接为 「***-***-XXXX」，若总位数超过 10（即存在 cnt = len - 10 位国家代码），则在最前面加上 「+」 + cnt 个 「*」 + 「-」。
// 【图示推演】
// 示例 1（邮箱）: s = 「LeetCode@LeetCode.com」
//   转小写 -> 「leetcode@leetcode.com」，'@' 在下标 8 -> 「l」 + 「*****」 + 「e@leetcode.com」
// 示例 2（电话）: s = 「86-(10)12345678」
//   提取数字 -> 「861012345678」 (长 12，国家码 cnt=2) -> 「+**-***-***-5678」。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，只需线性扫描与拼接。
// 空间复杂度：O(n)，用于存储提取出的纯数字串及结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String maskPII(String s) {
        // 首字符为字母说明是电子邮箱，转小写后按规则掩码名字中间部分
        if (Character.isLetter(s.charAt(0))) {
            s = s.toLowerCase();
            int i = s.indexOf('@');
            return s.substring(0, 1) + "*****" + s.substring(i - 1);
        }
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            // 电话号码分支：仅保留所有数字字符
            if (Character.isDigit(c)) {
                sb.append(c);
            }
        }
        s = sb.toString();
        int cnt = s.length() - 10;
        String suf = "***-***-" + s.substring(s.length() - 4);
        // 根据国家代码位数 cnt 拼接对应的掩码前缀
        return cnt == 0 ? suf
                        : "+"
                + "*".repeat(cnt) + "-" + suf;
    }
}