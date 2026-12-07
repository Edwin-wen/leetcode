# ============================================================================
# 3144. 分割字符频率相等的最少子字符串 - 方法二：记忆化搜索（优化）
#
# 【算法思路】
# 省去方法一中的 freq 哈希表。在 dfs(i) 向右扩展 j 的过程中，仅维护字符频次 cnt、当前子串中不同字符种类数 k 以及最大字符频次 m。
# 子串 s[i..j] 中所有字符出现次数相等，当且仅当子串长度 j - i + 1 == k * m，从而以 O(1) 常数开销判定平衡并递归转移 1 + dfs(j+1)。
#
# 【图示推演】
# 示例：s = 「fabccddg」
#   i=0, j=2 (「fab」): k=3, m=1, 长度 3 == 3*1 -> 平衡，转移 1 + dfs(3)
#   i=3, j=6 (「ccdd」): k=2, m=2, 长度 4 == 2*2 -> 平衡，转移 1 + dfs(7)
#   i=7, j=7 (「g」): k=1, m=1, 长度 1 == 1*1 -> 平衡，转移 1 + dfs(8) = 1
#   最终返回 dfs(0) = 3
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，状态数 O(n)，每状态线性扩展 O(n)。
# 空间复杂度：O(n * |Σ|)，递归栈深度 O(n)，每层占用 O(|Σ|) 计数空间。
# ============================================================================

class Solution:
    def minimumSubstringsInPartition(self, s: str) -> int:
        @cache
        def dfs(i: int) -> int:
            if i >= n:
                return 0
            cnt = defaultdict(int)
            m = 0
            ans = n - i
            for j in range(i, n):
                cnt[s[j]] += 1
                # 维护当前子串中字符的最大出现次数 m
                m = max(m, cnt[s[j]])
                # 长度等于最大频次乘种类数即为平衡子串，更新答案
                if j - i + 1 == m * len(cnt):
                    ans = min(ans, 1 + dfs(j + 1))
            return ans

        n = len(s)
        ans = dfs(0)
        # 清理缓存释放内存
        dfs.cache_clear()
        return ans
