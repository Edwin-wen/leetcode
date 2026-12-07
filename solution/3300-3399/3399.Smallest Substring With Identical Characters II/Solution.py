# ============================================================================
# 3399. 字符相同的最短子字符串 II - 方法一：二分答案 + 贪心校验
# 【算法思路】
# 与 3398 题题意相同但数据规模扩大至 n <= 10^5。二分答案的时间复杂度为 O(n log n)，依然能轻松通过。
# 校验长度 m 是否可行：m == 1 时分别与「0101...」和「1010...」比对取较小翻转次数；m >= 2 时对每个长度为 k 的极长相同字符段累加 floor(k / (m + 1))，判断总翻转次数是否不超过 numOps。
# 【图示推演】
# 示例 2: s = 「0000」, numOps = 2
# 二分 mid = 1: 与「0101」差 2 位，与「1010」差 2 位 -> min(2, 2) = 2 <= 2 (可行)
# 右边界收缩至 r = 1，循环结束返回 1
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为字符串长度。空间复杂度：O(1)。
# ============================================================================

class Solution:
    def minLength(self, s: str, numOps: int) -> int:
        def check(m: int) -> bool:
            cnt = 0
            # m == 1 时特判两种交替串取较小翻转次数
            if m == 1:
                t = "01"
                cnt = sum(c == t[i & 1] for i, c in enumerate(s))
                cnt = min(cnt, n - cnt)
            else:
                k = 0
                for i, c in enumerate(s):
                    k += 1
                    if i == len(s) - 1 or c != s[i + 1]:
                        # m >= 2 时每段长度 k 需翻转 k // (m + 1) 次
                        cnt += k // (m + 1)
                        k = 0
            return cnt <= numOps

        n = len(s)
        # 在 [1, n] 上二分查找最小可行长度
        return bisect_left(range(n), True, lo=1, key=check)
