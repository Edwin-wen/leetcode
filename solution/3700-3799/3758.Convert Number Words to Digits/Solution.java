// clang-format off
// ============================================================================
// 3758. 将数字词转换为数字 - 方法一：枚举
//
// 【算法思路】
// 将 0~9 对应的英文数字词存入数组 d，从左到右扫描字符串 s 的每个位置 i。
// 在位置 i 处依次枚举 10 个数字词 d[j]（长度为 m），检查 s[i..i+m-1] 是否等于 d[j]。
// 若匹配成功，则将数字 j 加入结果，并将指针向后跳过整个单词（因外层循环自增 1，故执行 i += m - 1），然后跳出内层枚举；否则外层循环自动跳过 1 个字符。
//
// 【图示推演】
// 以 s = 「ninexsix」 为例：
// i=0: 匹配 d[9]=「nine」(m=4) -> 结果=「9」, i 跳至 0+4=4
// i=4: 字符 'x' 无任何数字词匹配 -> 跳过 1 个字符, i 移至 5
// i=5: 匹配 d[6]=「six」(m=3)  -> 结果=「96」, i 跳至 5+3=8 (结束)
// 最终返回 「96」。
//
// 【复杂度分析】
// 时间复杂度：O(n * |d| * L)，其中 n 为 s 长度，|d| = 10，L <= 5 为单词最大长度，整体线性 O(n)。
// 空间复杂度：O(|d|)，不计返回值仅需常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public String convertNumber(String s) {
        // 建立数字 0~9 到对应英文单词的映射表
        String[] d
            = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < d.length; ++j) {
                String t = d[j];
                int m = t.length();
                // 检查从位置 i 开始的长度为 m 的子串是否匹配单词 t
                if (i + m <= n && s.substring(i, i + m).equals(t)) {
                    ans.append(j);
                    // 跳过已匹配的单词（配合外层 ++i 总共前进 m 位）
                    i += m - 1;
                    break;
                }
            }
        }
        return ans.toString();
    }
}
