# ============================================================================
# 1181. 前后拼接 - 方法一：哈希表 + 排序
# 【算法思路】
# 预处理每个短语的首单词与尾单词存入数组 ps。枚举所有有序对 (i, j)（i != j），若第 i 个短语的尾单词等于第 j 个短语的首单词，则将两者去重衔接词后拼接。
# 用哈希集合对所有拼接得到的新短语去重，最后转换为列表并按字典序升序排序返回。
# 【图示推演】
# 以 phrases = [「writing code」, 「code rocks」] 为例：
#   ps = [(「writing」, 「code」), (「code」, 「rocks」)]
#   i=0, j=1: ps[0][1] == ps[1][0] == 「code」
#   拼接: 「writing code」 + 「 rocks」 = 「writing code rocks」。
# 【复杂度分析】
# 时间复杂度：O(n^2 * m * log(n))，枚举有序对拼接并排序；空间复杂度：O(n^2 * m)。
# ============================================================================

class Solution:
    def beforeAndAfterPuzzles(self, phrases: list[str]) -> list[str]:
        ps = []
        for p in phrases:
            ws = p.split()
            # 提取每个短语的首尾单词
            ps.append((ws[0], ws[-1]))
        n = len(ps)
        ans = []
        for i in range(n):
            for j in range(n):
                # 枚举不同短语对，首尾匹配时拼接并最终去重排序
                if i != j and ps[i][1] == ps[j][0]:
                    ans.append(phrases[i] + phrases[j][len(ps[j][0]) :])
        return sorted(set(ans))
