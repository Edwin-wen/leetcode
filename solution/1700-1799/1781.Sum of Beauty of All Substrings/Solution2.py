# ============================================================================
# 1781. 所有子字符串美丽值之和 - 方法二：枚举 + 频次计数优化
#
# 【算法思路】
# 方法一每扩展一个字符都要扫描 26 个字母求 mi 与 mx；可通过额外维护「频次的频次」表 freq 将内层降至 O(1)。
# 字符 k 频次从 c 增至 c+1 时：freq[c] 减 1，freq[c+1] 加 1。
# 若 c+1 == 1 则 mi = 1；若原最小频次 freq[mi] 归零则 mi 自增 1；若 c+1 > mx 则更新 mx。
#
# 【图示推演】
# 以 s = 「aab」 起点 i=0 为例：
#   j=0('a'): cnt[a]=1, freq={1:1} -> mi=1, mx=1 -> +0
#   j=1('a'): cnt[a]=2, freq={1:0,2:1} -> freq[1]==0 故 mi=2, mx=2 -> +0
#   j=2('b'): cnt[b]=1, freq={1:1,2:1} -> cnt[b]==1 故 mi=1, mx=2 -> +1
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，每个子串的 mi 与 mx 均在 O(1) 内维护。
# 空间复杂度：O(n + C)，freq 哈希表最多记录 O(n) 种频次。
# ============================================================================

class Solution:
    def beautySum(self, s: str) -> int:
        ans, n = 0, len(s)
        for i in range(n):
            cnt = Counter()
            freq = Counter()
            mi = mx = 1
            for j in range(i, n):
                # 更新字符频次 cnt 及频次的频次 freq
                freq[cnt[s[j]]] -= 1
                cnt[s[j]] += 1
                freq[cnt[s[j]]] += 1

                if cnt[s[j]] == 1:
                    mi = 1
                # 原最小频次无对应字符时将 mi 增 1
                if freq[mi] == 0:
                    mi += 1
                if cnt[s[j]] > mx:
                    mx = cnt[s[j]]

                # 累加当前子串的美丽值 mx - mi
                ans += mx - mi
        return ans
