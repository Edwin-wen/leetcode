# ============================================================================
# 809. 情感丰富的文字 - 方法一：遍历计数 + 双指针
# 【算法思路】
# 对 words 中的每个候选单词 t，利用双指针 i、j 分别同步扫描目标串 s 和单词 t 的连续相同字符段。
# 若某段字符不同，则无法扩张；否则统计该字符在 s 中的连续长度 c1 和在 t 中的连续长度 c2。
# 扩张操作只能将字符组长度增加到至少 3，因此若 c1 < c2，或 c1 < 3 且 c1 != c2，均不合法。两指针同时到达末尾时匹配成功。
# 【图示推演】
# 示例：s = 「heeellooo」，t = 「hello」
#   段1: s=「h」(c1=1), t=「h」(c2=1) -> c1==c2, 合法
#   段2: s=「eee」(c1=3), t=「e」(c2=1) -> c1>=c2 且 c1>=3, 合法
#   段3: s=「ll」(c1=2), t=「ll」(c2=2) -> c1==c2, 合法
#   段4: s=「ooo」(c1=3), t=「o」(c2=1) -> c1>=c2 且 c1>=3, 合法 -> 匹配成功
# 【复杂度分析】
# 时间复杂度：O(n * m + sum(w_i))，其中 n 为 s 的长度，m 为 words 的长度，w_i 为第 i 个单词长度。
# 空间复杂度：O(1)，双指针扫描仅需常数级额外空间。
# ============================================================================

class Solution:
    def expressiveWords(self, s: str, words: list[str]) -> int:
        def check(s, t):
            m, n = len(s), len(t)
            if n > m:
                return False
            i = j = 0
            while i < m and j < n:
                # 段首字符不同说明无法匹配
                if s[i] != t[j]:
                    return False
                k = i
                # 推进指针统计 s 当前连续字母组长度 c1
                while k < m and s[k] == s[i]:
                    k += 1
                c1 = k - i
                i, k = k, j
                # 推进指针统计 t 当前连续字母组长度 c2
                while k < n and t[k] == t[j]:
                    k += 1
                c2 = k - j
                j = k
                # 不能缩减字母数，若目标组长度小于 3 则必须与原组等长
                if c1 < c2 or (c1 < 3 and c1 != c2):
                    return False
            return i == m and j == n

        return sum(check(s, t) for t in words)
