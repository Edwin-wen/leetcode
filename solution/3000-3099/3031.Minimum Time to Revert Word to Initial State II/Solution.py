# ============================================================================
# 3031. 将单词恢复初始状态所需的最短时间 II - 方法一：枚举 + 字符串哈希
#
# 【算法思路】
# 本题与 3029 题题意相同，但数据范围扩大到 n <= 10^6，不能直接 O(n^2) 切片比较。
# 经过 i/k 秒后原串剩余后缀为 word[i..n-1]，只要它等于原串等长前缀 word[0..n-i-1] 即可恢复。
# 预处理字符串的多项式前缀哈希数组 h 与幂数组 p，按步长 k 枚举 i，
# 在 O(1) 时间内比较区间 [1, n-i] 与 [i+1, n] 的哈希值；若均不等则返回 ceil(n / k)。
#
# 【图示推演】
# 以 word = 「abacaba」, n = 7, k = 3 为例（1-indexed）：
#   预处理前缀哈希 h[1..7] 与幂次 p[0..7]
#   i = 3: query(1, 4)「abac」 != query(4, 7)「caba」
#   i = 6: query(1, 1)「a」    == query(7, 7)「a」 -> 返回 6 / 3 = 2
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为字符串长度，预处理哈希 O(n)，枚举查询 O(n / k)。
# 空间复杂度：O(n)，用于存储哈希前缀数组 h 和幂数组 p。
# ============================================================================

class Hashing:
    __slots__ = ["mod", "h", "p"]

    def __init__(self, s: str, base: int, mod: int):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            # 预处理前缀哈希值与 base 的各次幂
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        # O(1) 计算 1-indexed 区间 [l, r] 的子串哈希
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def minimumTimeToInitialState(self, word: str, k: int) -> int:
        hashing = Hashing(word, 13331, 998244353)
        n = len(word)
        for i in range(k, n, k):
            # O(1) 比较前缀 [1, n-i] 与后缀 [i+1, n] 是否相等
            if hashing.query(1, n - i) == hashing.query(i + 1, n):
                return i // k
        return (n + k - 1) // k
