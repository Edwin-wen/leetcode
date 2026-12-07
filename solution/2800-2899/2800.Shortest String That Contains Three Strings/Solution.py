# ============================================================================
# 2800. 包含三个字符串的最短字符串 - 方法一：枚举
#
# 【算法思路】
# 三个字符串共有 3! = 6 种排列顺序。枚举每种排列 (s[i], s[j], s[k])，依次调用合并函数 f(f(s[i], s[j]), s[k]) 得到候选超串。
# 合并函数 f(s, t)：若其中一个串已包含另一个串，直接返回较长者；否则从大到小枚举重叠长度，找到 s 的后缀与 t 的前缀最长重合部分后拼接。
# 在所有 6 个候选串中，优先取长度最短者，长度相同时取字典序最小者。
#
# 【图示推演】
# a = 「abc」, b = 「bca」, c = 「aaa」
# 排列 (c, a, b):
#   f(「aaa」, 「abc」): 后缀「a」与前缀「a」重合 -> 「aaabc」
#   f(「aaabc」, 「bca」): 后缀「bc」与前缀「bc」重合 -> 「aaabca」 (长度 6)
# 其他排列最短长度均为 6 但字典序更大，故最优解为 「aaabca」
#
# 【复杂度分析】
# 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为三个字符串的最大长度。
# ============================================================================

class Solution:
    def minimumString(self, a: str, b: str, c: str) -> str:
        def f(s: str, t: str) -> str:
            if s in t:
                return t
            if t in s:
                return s
            m, n = len(s), len(t)
            # 从大到小枚举 s 的后缀与 t 的前缀的最长重合长度
            for i in range(min(m, n), 0, -1):
                if s[-i:] == t[:i]:
                    return s + t[i:]
            return s + t

        ans = ""
        for a, b, c in permutations((a, b, c)):
            # 按当前排列顺序依次合并三个字符串
            s = f(f(a, b), c)
            # 优先保留长度更短、长度相同时字典序更小的答案
            if ans == "" or len(s) < len(ans) or (len(s) == len(ans) and s < ans):
                ans = s
        return ans
