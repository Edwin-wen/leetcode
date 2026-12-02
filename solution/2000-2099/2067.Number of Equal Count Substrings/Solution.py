# ============================================================================
# 2067. 等计数子串的数量 - 方法一：枚举 + 滑动窗口
# 【算法思路】
# 等计数子串中每种出现的字母恰好出现 count 次，且字符集仅含 26 个小写字母。
# 因此可以枚举子串中不同字母的种类数 i ∈ [1, 26]，此时合法子串的长度固定为 k = i * count。
# 对每个固定长度 k 在字符串 s 上维护滑动窗口，并用 cnt 记录各字母频次、t 记录频次恰为 count 的字母种类数；
# 字符进出窗口时同步更新 cnt 与 t，当 i == t 时说明当前窗口内恰好有 i 种字母且每种均出现 count 次，答案加一。
# 【图示推演】
# 示例: s = 「aaabcbbcc」, count = 3, n = 9
# i = 1, k = 3: 窗口 [0..2]=「aaa」 -> cnt[a]=3, t=1 == i -> ans=1
# i = 2, k = 6: 窗口 [3..8]=「bcbbcc」 -> cnt[b]=3, cnt[c]=3, t=2 == i -> ans=2
# i = 3, k = 9: 窗口 [0..8]=「aaabcbbcc」 -> cnt[a]=cnt[b]=cnt[c]=3, t=3 == i -> ans=3
# 最终返回 ans = 3
# 【复杂度分析】
# 时间复杂度：O(n * C)，其中 n 为字符串 s 的长度，C = 26 为字符集大小。
# 空间复杂度：O(C)，仅需大小为 26 的计数数组。
# ============================================================================

class Solution:
    def equalCountSubstrings(self, s: str, count: int) -> int:
        ans = 0
        # 枚举子串中不同字母的种类数 i，固定窗口长度为 k = i * count
        for i in range(1, 27):
            k = i * count
            if k > len(s):
                break
            cnt = Counter()
            t = 0
            for j, c in enumerate(s):
                # 右端点字符入窗，维护频次恰为 count 的字母种类数 t
                cnt[c] += 1
                t += cnt[c] == count
                t -= cnt[c] == count + 1
                # 当遍历下标 j >= k 时，将左端滑出窗口的字符 s[j - k] 从计数中移除
                if j >= k:
                    cnt[s[j - k]] -= 1
                    t += cnt[s[j - k]] == count
                    t -= cnt[s[j - k]] == count - 1
                # 若频次恰为 count 的字母种数 t 等于 i，则合法子串数加一
                ans += i == t
        return ans
