# ============================================================================
# 408. 有效单词缩写 - 方法一：模拟（双指针）
#
# 【算法思路】
# 使用双指针 i、j 分别遍历原单词 word（长度 m）与缩写 abbr（长度 n），并用变量 x 累积当前解析到的连续数字。
# 当 abbr[j] 为数字时，若出现前导零（abbr[j] == 「0」 且 x == 0）直接返回 false，否则更新 x = x * 10 + digit。
# 当 abbr[j] 为字母时，先将 i 跳过 x 个字符并把 x 归零，再检查是否越界或字符失配；循环结束后校验 i + x == m && j == n。
#
# 【图示推演】
# 以 word = 「internationalization」(m=20), abbr = 「i12iz4n」(n=7) 为例：
#   j=0 「i」: i+=0 -> word[0]==「i」, i=1
#   j=1..2 「12」: x = 12
#   j=3 「i」: i+=12 -> i=13, x=0 -> word[13]==「i」, i=14
#   j=4 「z」: word[14]==「z」, i=15
#   j=5 「4」: x = 4
#   j=6 「n」: i+=4 -> i=19, x=0 -> word[19]==「n」, i=20
#   结束: i + x = 20 == m 且 j = 7 == n -> true
#
# 【复杂度分析】
# 时间复杂度：O(m + n)，双指针各自单向扫描一遍字符串。
# 空间复杂度：O(1)，仅使用常数个整型变量。
# ============================================================================

class Solution:
    def validWordAbbreviation(self, word: str, abbr: str) -> bool:
        m, n = len(word), len(abbr)
        i = j = x = 0
        while i < m and j < n:
            if abbr[j].isdigit():
                # 前导零判定：数字首字符不能为「0」
                if abbr[j] == "0" and x == 0:
                    return False
                x = x * 10 + int(abbr[j])
            else:
                # 遇到字母先应用数字跳步 x 并归零
                i += x
                x = 0
                if i >= m or word[i] != abbr[j]:
                    return False
                i += 1
            j += 1
        # 末尾若以数字结尾，需加上剩余跳步 x 再核对是否恰好到达末尾
        return i + x == m and j == n
