# ============================================================================
# 3292. 形成目标字符串需要的最少字符串数 II - 方法一：字符串哈希 + 二分查找 + 贪心
# 【算法思路】
# 数据规模扩大至 5*10^4，O(n^2) 的字典树 DP 会超时。预处理 target 的前缀滚动哈希，并将 words 所有前缀的哈希值按长度分组存入哈希集合数组 s[len]。
# 对每个起点 i，能匹配的最长有效前缀长度 dist 具有单调性，可通过二分查找 O(log m) 求出；随后问题转化为「跳跃游戏 II」：维护当前段边界 last 与最远可达位置 mx，到达 last 时贪心步数加一并推进边界。
# 【图示推演】
# target = 「aabcdabc」, n = 8
# 二分求各位置最长匹配 dist: i=0 -> dist=2 (可达 2), i=2 -> dist=3 (可达 5), i=5 -> dist=3 (可达 8)
# 跳跃过程: last=0, mx=0 -> i=0: mx=2, i==last -> last=2, ans=1
#           i=2: mx=5, i==last -> last=5, ans=2 -> i=5: mx=8, i==last -> last=8, ans=3
# 【复杂度分析】
# 时间复杂度：O(L + n log m)，其中 L 为 words 总长度，n = len(target)，m 为 words 中最长单词长度。
# 空间复杂度：O(L + n)，用于存储前缀哈希集合与 target 的哈希数组。
# ============================================================================

class Hashing:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: list[str], base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    # O(1) 查询 1-indexed 区间 [l, r] 的滚动哈希值
    def query(self, l: int, r: int) -> int:
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def minValidStrings(self, words: list[str], target: str) -> int:
        # 二分查找从下标 i 出发能匹配的最长有效前缀长度
        def f(i: int) -> int:
            l, r = 0, min(n - i, m)
            while l < r:
                mid = (l + r + 1) >> 1
                sub = hashing.query(i + 1, i + mid)
                if sub in s[mid]:
                    l = mid
                else:
                    r = mid - 1
            return l

        base, mod = 13331, 998244353
        hashing = Hashing(target, base, mod)
        m = max(len(w) for w in words)
        s = [set() for _ in range(m + 1)]
        # 预处理 words 所有前缀哈希并按长度分组存入 s
        for w in words:
            h = 0
            for j, c in enumerate(w, 1):
                h = (h * base + ord(c)) % mod
                s[j].add(h)
        ans = last = mx = 0
        n = len(target)
        for i in range(n):
            dist = f(i)
            mx = max(mx, i + dist)
            # 跳跃游戏贪心：到达当前边界 last 时段数加一，无法前进返回 -1
            if i == last:
                if i == mx:
                    return -1
                last = mx
                ans += 1
        return ans
