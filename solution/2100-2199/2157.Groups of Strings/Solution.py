# ============================================================================
# 2157. 字符串分组 - 方法一：状态压缩（位运算） + 并查集
#
# 【算法思路】
# 每个字符串中各小写字母至多出现一次，因此可用一个 26 位二进制掩码 x 唯一表示其字母集合，并用哈希并查集维护连通分量及其大小、总组数 n 与最大组大小 mx。
# 先将所有单词转为掩码并合并相同掩码；随后对每个已出现的掩码 x，枚举翻转第 i 位（对应添加或删除一个字母）以及先删第 i 位再加第 j 位（对应替换一个字母），若目标掩码存在则合并两组。
#
# 【图示推演】
# 以 words = [「a」, 「b」, 「ab」, 「cde」] 为例：
#   掩码编码：「a」=00001, 「b」=00010, 「ab」=00011, 「cde」=11100
#   初始：n = 4 组，每组大小均为 1，mx = 1
#   枚举邻居合并：
#     「a」(00001) 翻转第1位 -> 「ab」(00011) 合并 -> n=3, mx=2
#     「a」(00001) 替换0为1 -> 「b」(00010)  合并 -> n=2, mx=3
#     「cde」(11100) 无相邻掩码 -> 独立成组
#   最终返回 [2, 3]
#
# 【复杂度分析】
# - 时间复杂度：O(n * C^2 * α(n))，其中 n 为单词数，C = 26 为字符集大小，α 为并查集反阿克曼函数。
# - 空间复杂度：O(n)，哈希表 p 和 size 存储至多 n 个不同掩码。
# ============================================================================

class Solution:
    def groupStrings(self, words: list[str]) -> list[int]:
        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        def union(a, b):
            nonlocal mx, n
            if b not in p:
                return
            pa, pb = find(a), find(b)
            if pa == pb:
                return
            p[pa] = pb
            size[pb] += size[pa]
            mx = max(mx, size[pb])
            n -= 1

        p = {}
        size = Counter()
        n = len(words)
        mx = 0
        for word in words:
            x = 0
            for c in word:
                # 将单词的字母集合压缩为 26 位二进制整数
                x |= 1 << (ord(c) - ord('a'))
            p[x] = x
            size[x] += 1
            mx = max(mx, size[x])
            if size[x] > 1:
                n -= 1
        for x in p.keys():
            for i in range(26):
                # 翻转第 i 位以尝试合并增删一个字母得到的掩码
                union(x, x ^ (1 << i))
                if (x >> i) & 1:
                    for j in range(26):
                        if ((x >> j) & 1) == 0:
                            # 先删第 i 位再加第 j 位，合并替换一个字母得到的掩码
                            union(x, x ^ (1 << i) | (1 << j))
        return [n, mx]
