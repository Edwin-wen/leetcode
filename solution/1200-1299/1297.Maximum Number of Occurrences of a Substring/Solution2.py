# ============================================================================
# 1297. 子串的最大出现次数 - 方法二：滑动窗口 + 字符串哈希
# 【算法思路】
# 利用定长滑动窗口维护长度为 minSize 的子串内各字符频次 freq 与不同字符种类数 k，避免每次重新扫描子串统计种类。
# 同时预处理字符串前缀哈希与幂次数组，在 O(1) 时间内求出合法窗口子串的整数哈希值作为键进行计数，将整体时间降至线性。
# 【图示推演】
# 示例: s = 「aababcaab」, maxLetters = 2, minSize = 3
# 预处理前缀哈希 h[i] 与幂次 p[i] (base=13331, mod=998244353)
# 窗口 [1..3]「aab」: k=2<=2 -> x=query(1,3) -> cnt[x]=1, ans=1 -> 移出 s[0]='a'
# 窗口 [4..6]「abc」: k=3>2  -> 不计入 -> 移出 s[3]='a'
# 窗口 [7..9]「aab」: k=2<=2 -> x=query(7,9) -> cnt[x]=2, ans=2
# 【复杂度分析】
# 时间复杂度：O(n)，预处理哈希与滑动窗口遍历均为线性时间。
# 空间复杂度：O(n)，用于存储前缀哈希、幂次数组及计数哈希表。
# ============================================================================

class Hashing:
    __slots__ = ["mod", "h", "p"]

    def __init__(
        self, s: Union[str, list[str]], base: int = 13331, mod: int = 998244353
    ):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        # 预处理字符串前缀哈希与 base 幂次
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        # O(1) 返回闭区间 [l, r] 的子串哈希值
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, maxSize: int) -> int:
        freq = Counter()
        hashing = Hashing(s)
        cnt = Counter()
        ans = k = 0
        for i, c in enumerate(s, 1):
            # 右端点字符入窗并维护不同字符数 k
            freq[c] += 1
            if freq[c] == 1:
                k += 1
            if i >= minSize:
                if k <= maxLetters:
                    # 窗口合法时查询子串哈希并更新最大出现次数
                    x = hashing.query(i - minSize + 1, i)
                    cnt[x] += 1
                    ans = max(ans, cnt[x])
                j = i - minSize
                # 左端点字符出窗，频次归零时减少种类数 k
                freq[s[j]] -= 1
                if freq[s[j]] == 0:
                    k -= 1
        return ans
