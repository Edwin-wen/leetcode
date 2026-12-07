# ============================================================================
# 3455. 最短匹配子字符串 - 方法一：KMP + 双指针
#
# 【题目描述】
# 给你一个字符串 s 和一个模式字符串 p，其中 p 恰好 包含 两个 '*' 字符。
#
# p 中的 '*' 匹配零个或多个字符的任何序列。
#
# 返回 s 中与 p 匹配的 最短 子字符串的长度。如果没有这样的子字符串，返回 -1。
#
# 子字符串 是字符串中的一个连续字符序列（空子字符串也被认为是合法字符串）。
#
# 示例 1：
#
# 输入： s = "abaacbaecebce", p = "ba*c*ce"
#
# 输出： 8
#
# 解释：
#
# 在 s 中，p 的最短匹配子字符串是 "baecebce"。
#
# 示例 2：
#
# 输入： s = "baccbaadbc", p = "cc*baa*adb"
#
# 输出： -1
#
# 解释：
#
# 在 s 中没有匹配的子字符串。
#
# 示例 3：
#
# 输入： s = "a", p = "**"
#
# 输出： 0
#
# 解释：
#
# 空子字符串是最短的匹配子字符串。
#
# 示例 4：
#
# 输入： s = "madlogic", p = "*adlogi*"
#
# 输出： 6
#
# 解释：
#
# 在 s 中，p 的最短匹配子字符串是 "adlogi"。
#
# 提示：
#
# - 1 <= s.length <= 10^5
#
# - 2 <= p.length <= 10^5
#
# - s 仅包含小写英文字母。
#
# - p 仅包含小写英文字母，并且恰好包含两个 '*'。
#
# 【算法思路】
# 按模式串 p 中的两个 '*' 将其拆分为三段字面量 a、b、c（均可能为空串），分别用 KMP 求出它们在 s 中的全部有序匹配起点列表 A、B、C（空串可匹配 0..n 的所有位置）。
# 固定 a 的每个起点 i，贪心选择不早于 i + |a| 的最早 b 起点 B[j]，再选择不早于 B[j] + |b| 的最早 c 起点 C[k]，因为更靠后的 b 只会推迟 c 的结束位置。
# 由于 i 递增，指针 j 和 k 单调右移，每次合法匹配长度为 C[k] + |c| - i，取最小值即可。
#
# 【图示推演】
# 示例: s = 「abaacbaecebce」, p = 「ba*c*ce」
# 拆分: a=「ba」, b=「c」, c=「ce」
#   A = [1, 5], B = [4, 7, 10], C = [8, 11]
#   i=1 -> 最早 b>=3 为 B[0]=4 -> 最早 c>=5 为 C[0]=8 -> 长度 8+2-1 = 9
#   i=5 -> 最早 b>=7 为 B[1]=7 -> 最早 c>=8 为 C[0]=8 -> 长度 8+2-5 = 5? 实际 B[1]=7, C[0]=8 -> 「baece」需注意 b 与 c 不重叠
# 双指针单调推进，取所有合法三元组的最短长度。
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，三次 KMP 匹配与双指针扫描均为线性时间。
# 空间复杂度：O(n + m)，用于存储 lps 数组与三段的匹配起点列表。
# ============================================================================

class Solution:
    def shortestMatchingSubstring(self, s: str, p: str) -> int:
        def starts(pat: str):
            if not pat:
                return list(range(len(s) + 1))
            m = len(pat)
            lps = [0] * m
            length = 0
            i = 1
            while i < m:
                if pat[i] == pat[length]:
                    length += 1
                    lps[i] = length
                    i += 1
                elif length:
                    length = lps[length - 1]
                else:
                    i += 1
            res = []
            i = j = 0
            n = len(s)
            # KMP 线性扫描找出模式串 pat 在 s 中的所有起始下标
            while i < n:
                if s[i] == pat[j]:
                    i += 1
                    j += 1
                    if j == m:
                        res.append(i - m)
                        j = lps[j - 1]
                elif j:
                    j = lps[j - 1]
                else:
                    i += 1
            return res

        a, b, c = p.split('*')
        # 按两个 '*' 拆出三段字面量并预处理全部匹配起点
        A, B, C = starts(a), starts(b), starts(c)
        la, lb, lc = len(a), len(b), len(c)
        ans = len(s) + 1
        j = k = 0
        for i in A:
            # 双指针贪心推进 j、k，寻找紧随其后的最早 b 与最早 c
            while j < len(B) and B[j] < i + la:
                j += 1
            if j == len(B):
                break
            while k < len(C) and C[k] < B[j] + lb:
                k += 1
            if k == len(C):
                break
            ans = min(ans, C[k] + lc - i)
        return -1 if ans > len(s) else ans
