# ============================================================================
# 1297. 子串的最大出现次数 - 方法二：滑动窗口 + 字符串哈希
# 【题目描述】
# 给你一个字符串 s ，请你返回满足以下条件且出现次数最大的 任意 子串的出现次数：
#
# - 子串中不同字母的数目必须小于等于 maxLetters 。
#
# - 子串的长度必须大于等于 minSize 且小于等于 maxSize 。
#
# 示例 1：
#
# 输入：s = "aababcaab", maxLetters = 2, minSize = 3, maxSize = 4
# 输出：2
# 解释：子串 "aab" 在原字符串中出现了 2 次。
# 它满足所有的要求：2 个不同的字母，长度为 3 （在 minSize 和 maxSize 范围内）。
#
# 示例 2：
#
# 输入：s = "aaaa", maxLetters = 1, minSize = 3, maxSize = 3
# 输出：2
# 解释：子串 "aaa" 在原字符串中出现了 2 次，且它们有重叠部分。
#
# 示例 3：
#
# 输入：s = "aabcabcab", maxLetters = 2, minSize = 2, maxSize = 3
# 输出：3
#
# 示例 4：
#
# 输入：s = "abcde", maxLetters = 2, minSize = 3, maxSize = 3
# 输出：0
#
# 提示：
#
# - 1 <= s.length <= 10^5
#
# - 1 <= maxLetters <= 26
#
# - 1 <= minSize <= maxSize <= min(26, s.length)
#
# - s 只包含小写英文字母。
#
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
