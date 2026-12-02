# ============================================================================
# 395. 至少有 K 个重复字符的最长子串 - 方法一：分治（按低频字符切分）
#
# 【算法思路】
# 对于任意子串 s[l..r]，如果其中存在某个出现过的字符 split，其出现次数严格小于 k，
# 那么任何跨越或包含该字符 split 的子串都必然无法满足「每个字符至少出现 k 次」的要求。
# 因此，以 split 作为天然分隔符，把当前区间 [l, r] 切分成若干个不含 split 的连续极长子段，递归求解各子段取最大值即可。
# 若当前区间内所有出现过的字符频次均 >= k（找不到任何 split），则整个区间 [l, r] 合法，直接返回长度 r - l + 1。
# 由于每深入一层递归至少会彻底剔除一种字母，字符集大小 C <= 26 决定了递归树深度不超过 26 层。
#
# 【图示推演】
# 示例 s = 「ababbc」, k = 2：
#   区间 [0, 5] 「ababbc」：统计得 a:2, b:3, c:1 -> 'c' 频次 1 < 2，选 split = 'c'
#   按 'c' 切分为左段 [0, 4] 「ababb」
#   递归 [0, 4] 「ababb」：统计得 a:2, b:3 -> 均 >= 2，无 split -> 返回长度 5。
#
# 【复杂度分析】
# 时间复杂度：O(n * |Sigma|)，其中 n = s.length，|Sigma| = 26，最多递归 26 层且每层总扫描量为 O(n)；空间复杂度：O(|Sigma|^2)，递归栈深度与每层计数数组。
# ============================================================================

class Solution:
    def longestSubstring(self, s: str, k: int) -> int:
        def dfs(l, r):
            # 统计子串 s[l..r] 的字符频次，寻找首个频次不足 k 的字符作为分隔符
            cnt = Counter(s[l : r + 1])
            split = next((c for c, v in cnt.items() if v < k), '')
            # 若不存在不足 k 次的字符，则当前子串本身就是合法解
            if not split:
                return r - l + 1
            i = l
            ans = 0
            # 跳过分隔字符 split，切分各连续子区间递归求解并取最大长度
            while i <= r:
                while i <= r and s[i] == split:
                    i += 1
                if i >= r:
                    break
                j = i
                while j <= r and s[j] != split:
                    j += 1
                t = dfs(i, j - 1)
                ans = max(ans, t)
                i = j
            return ans

        return dfs(0, len(s) - 1)
