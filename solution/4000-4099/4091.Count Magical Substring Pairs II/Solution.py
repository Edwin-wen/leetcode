# ============================================================================
# 4091. 统计神奇子字符串对 II - 方法一：滑动窗口
# 【算法思路】
# 定义 f[r][k] 为以 r 结尾、不同字符数不超过 k 的最长子串长度，则以 r 结尾且不同字符数恰好为 k 的子串个数为 f[r][k] - f[r][k - 1]。
# 对每个 k ∈ [1, 26] 用滑动窗口线性求出原串的 left 和反转串的 right（对应原串从 j + 1 向右延伸的子串），最后枚举分割点 j 和字符数 k 将两侧计数相乘累加。
# 【图示推演】
# 以 s = 「aba」 为例：
# 原串 left: j=0(「a」) 恰1种=1; j=1(「ab」) 恰1种=1, 恰2种=1
# 反转串 「aba」 right: j=0 对应 r=1(「ba」) 恰1种=1, 恰2种=1; j=1 对应 r=0(「a」) 恰1种=1
# 汇总: j=0 贡献 1*1=1, j=1 贡献 1*1=1 -> ans = 2
# 【复杂度分析】
# 时间复杂度：O(|Σ| * n)，对 26 种字符数上限各做一次双指针扫描。
# 空间复杂度：O(|Σ| * n)，用于存储 left 和 right 两个二维数组。
# ============================================================================

class Solution:
    def calc(self, s: str) -> list[list[int]]:
        n = len(s)
        f = [[0] * 27 for _ in range(n)]
        for k in range(1, 27):
            cnt = [0] * 26
            l = distinct = 0
            for r, c in enumerate(s):
                c = ord(c) - ord("a")
                if cnt[c] == 0:
                    distinct += 1
                cnt[c] += 1
                # 不同字符数大于 k 时不断右移左指针收缩窗口
                while distinct > k:
                    c = ord(s[l]) - ord("a")
                    cnt[c] -= 1
                    if cnt[c] == 0:
                        distinct -= 1
                    l += 1
                # 记录以 r 结尾、不同字符数不超过 k 的最长后缀长度
                f[r][k] = r - l + 1
        return f

    def countMagicalPairs(self, s: str) -> int:
        n = len(s)
        left = self.calc(s)
        right = self.calc(s[::-1])
        ans = 0
        for j in range(n - 1):
            r = n - 2 - j
            for k in range(1, 27):
                # 通过差分计算恰好 k 种字符的左右子串数并相乘累加
                ans += (left[j][k] - left[j][k - 1]) * (right[r][k] - right[r][k - 1])
        return ans
