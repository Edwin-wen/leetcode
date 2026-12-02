# ============================================================================
# 1507. 转变日期格式 - 方法一：模拟
# 【算法思路】
# 输入日期严格遵循「Day Month Year」格式，按空格拆分为日、月、年三部分。
# 年份直接保留；月份通过英文缩写映射（或在拼接字符串中查找下标整除 3 加 1）转为两位数字；日期去掉末尾两位序数后缀（st/nd/rd/th）并补前导零，最后按 YYYY-MM-DD 拼接。
# 【图示推演】
# date = 「6th Jun 1933」
# 拆分 -> day=「6th」, month=「Jun」, year=「1933」
# 转换 -> day=「06」, month=「06」, year=「1933」
# 拼接 -> 「1933-06-06」
# 【复杂度分析】
# 时间复杂度：O(1)，空间复杂度：O(1)。
# ============================================================================

class Solution:
    def reformatDate(self, date: str) -> str:
        s = date.split()
        s.reverse()
        months = " JanFebMarAprMayJunJulAugSepOctNovDec"
        # 查表换算月份数字并补零至两位
        s[1] = str(months.index(s[1]) // 3 + 1).zfill(2)
        # 去掉日期末尾两位序数后缀并补零至两位
        s[2] = s[2][:-2].zfill(2)
        return "-".join(s)
