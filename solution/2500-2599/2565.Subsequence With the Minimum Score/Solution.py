# ============================================================================
# 2565. 最少得分子序列 - 方法一：前后缀预处理 + 二分查找
#
# 【算法思路】
# 删除下标范围 [left, right] 内的字符得分为 right - left + 1，因此最优方案等价于删除 t 的一个连续子串，
# 使剩余的 t 前缀与 t 后缀能分别作为 s 的不相交前缀子序列与后缀子序列。
# 预处理两个贪心匹配数组：f[j] 表示匹配 t[0..j] 所需的最左 s 结束下标，g[j] 表示匹配 t[j..n-1] 所需的最右 s 起始下标。
# 由于删除长度 len 具有单调性，二分枚举 len：只要存在起点 k 使 f[k-1] < g[k+len]，说明删去 t[k..k+len-1] 可行。
#
# 【图示推演】
# 以 s = 「abacaba」, t = 「bzaa」 为例（m=7, n=4）：
#   前缀匹配 f: t[0]='b'->1, t[1]='z'->inf -> f = [1, inf, inf, inf]
#   后缀匹配 g: t[3]='a'->6, t[2]='a'->4, t[1]='z'->-1 -> g = [-1, -1, 4, 6]
#   二分 len=1: 取 k=1 删去 t[1]='z'，检查 f[0]=1 < g[2]=4 成立 -> 最小得分 1。
#
# 【复杂度分析】
# 时间复杂度：O(m + n log n)，其中 m、n 为 s、t 长度，前后缀预处理 O(m+n)，二分验证 O(n log n)。
# 空间复杂度：O(n)，数组 f 与 g 各占 O(n) 空间。
# ============================================================================

class Solution:
    def minimumScore(self, s: str, t: str) -> int:
        def check(x):
            for k in range(n):
                i, j = k - 1, k + x
                l = f[i] if i >= 0 else -1
                r = g[j] if j < n else m + 1
                # 若剩余前缀在 s 中的结束下标小于剩余后缀的起始下标，则长度 x 可行
                if l < r:
                    return True
            return False

        m, n = len(s), len(t)
        f = [inf] * n
        g = [-1] * n
        i, j = 0, 0
        while i < m and j < n:
            if s[i] == t[j]:
                # 贪心预处理前缀最左匹配位置 f
                f[j] = i
                j += 1
            i += 1
        i, j = m - 1, n - 1
        while i >= 0 and j >= 0:
            if s[i] == t[j]:
                g[j] = i
                j -= 1
            i -= 1

        # 在 [0, n] 范围内二分查找最小可行删除长度
        return bisect_left(range(n + 1), True, key=check)
