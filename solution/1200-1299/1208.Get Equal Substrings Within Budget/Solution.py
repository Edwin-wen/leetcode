# ============================================================================
# 1208. 尽可能使字符串相等 - 方法一：前缀和 + 二分查找
# 【算法思路】
# 1. 预处理前缀和数组 f，其中 f[i] 表示将 s[0..i-1] 转化为 t[0..i-1] 的累计 ASCII 差值开销，任意子串 [i..j] 的开销可 O(1) 由 f[j+1] - f[i] 求得。
# 2. 可行子串长度具有单调性（长度 x 可行则 x - 1 必可行），在 [0, n] 上二分答案长度 mid，用 check(mid) 线性检验是否存在长度 mid 且开销 <= maxCost 的子串。
# 【图示推演】
# s = 「abcd」, t = 「bcdf」, maxCost = 3
# 逐位开销: [1, 1, 1, 2] -> 前缀和 f = [0, 1, 2, 3, 5]
# 二分 mid=3: f[3]-f[0]=3 <= 3 (可行); mid=4: f[4]-f[0]=5 > 3 (不可行) -> 答案 3
# 【复杂度分析】
# 时间复杂度：O(n log n)；空间复杂度：O(n)。
# ============================================================================

class Solution:
    def equalSubstring(self, s: str, t: str, maxCost: int) -> int:
        def check(x):
            for i in range(n):
                j = i + mid - 1
                # 利用前缀和判断当前长度为 mid 的子串开销是否合法
                if j < n and f[j + 1] - f[i] <= maxCost:
                    return True
            return False

        n = len(s)
        # 使用 accumulate 预处理逐位 ASCII 差的前缀和
        f = list(accumulate((abs(ord(a) - ord(b)) for a, b in zip(s, t)), initial=0))
        l, r = 0, n
        while l < r:
            # 二分查找最大可行长度
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l
