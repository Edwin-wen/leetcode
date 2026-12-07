# ============================================================================
# 2953. 统计完全子字符串 - 方法一：枚举字符种类数 + 滑动窗口
#
# 【题目描述】
# 给你一个字符串 word 和一个整数 k 。
#
# 如果 word 的一个子字符串 s 满足以下条件，我们称它是 完全字符串：
#
# - s 中每个字符 恰好 出现 k 次。
#
# - 相邻字符在字母表中的顺序 至多 相差 2 。也就是说，s 中两个相邻字符 c1 和 c2 ，它们在字母表中的位置相差 至多 为 2 。
#
# 请你返回 word 中 完全 子字符串的数目。
#
# 子字符串 指的是一个字符串中一段连续 非空 的字符序列。
#
# 示例 1：
#
# 输入：word = "igigee", k = 2
# 输出：3
# 解释：完全子字符串需要满足每个字符恰好出现 2 次，且相邻字符相差至多为 2 ：igigee, igigee, igigee 。
#
# 示例 2：
#
# 输入：word = "aaabbbccc", k = 3
# 输出：6
# 解释：完全子字符串需要满足每个字符恰好出现 3 次，且相邻字符相差至多为 2 ：aaabbbccc, aaabbbccc, aaabbbccc, aaabbbccc, aaabbbccc, aaabbbccc 。
#
# 提示：
#
# - 1 <= word.length <= 10^5
#
# - word 只包含小写英文字母。
#
# - 1 <= k <= word.length
#
# 【算法思路】
# 首先根据条件二（相邻字符字母表距离 <= 2），用双指针将原串切分为若干极长合法段，完全子串不可能跨越段边界。
# 在每一段 s 内，由于字符种类最多为 26，枚举子串包含的字符种类数 i (1 <= i <= 26)，此时合法子串长度固定为 l = i * k。
# 使用长度为 l 的定长滑动窗口，维护每个字符的出现次数 cnt 及「出现次数的频次」freq；每当 freq[k] == i 时即找到一个完全子串。
#
# 【图示推演】
# 以 word = 「igigee」, k = 2 为例：
#   相邻差 <= 2 切分：|i-g|=2, |g-i|=2, |i-g|=2, |g-e|=2, |e-e|=0 -> 整段 「igigee」
#   枚举种类数 i=1 (l=2): 窗口 [ig], [gi], [ig], [ge], [ee] -> 「ee」 满足 freq[2]==1 (+1)
#   枚举种类数 i=2 (l=4): 窗口 [igig], [gige], [igee] -> 「igig」 满足 freq[2]==2 (+1)
#   枚举种类数 i=3 (l=6): 窗口 [igigee] -> i:2, g:2, e:2，满足 freq[2]==3 (+1)
#   总计返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n * |Sigma|)，|Sigma| = 26，每段最多枚举 26 次定长滑动窗口。
# 空间复杂度：O(|Sigma|)，仅需维护字符计数数组与频次哈希表。
# ============================================================================

class Solution:
    def countCompleteSubstrings(self, word: str, k: int) -> int:
        def f(s: str) -> int:
            m = len(s)
            ans = 0
            # 枚举字符种类数 i (1~26)，定长窗口大小为 l = i * k
            for i in range(1, 27):
                l = i * k
                if l > m:
                    break
                cnt = Counter(s[:l])
                freq = Counter(cnt.values())
                # 利用 freq[k] == i 判断窗口内是否每种字符均恰出现 k 次
                ans += freq[k] == i
                for j in range(l, m):
                    # 滑窗右移时动态维护入窗与出窗字符的计数及频次表
                    freq[cnt[s[j]]] -= 1
                    cnt[s[j]] += 1
                    freq[cnt[s[j]]] += 1

                    freq[cnt[s[j - l]]] -= 1
                    cnt[s[j - l]] -= 1
                    freq[cnt[s[j - l]]] += 1

                    ans += freq[k] == i
            return ans

        n = len(word)
        ans = i = 0
        while i < n:
            j = i + 1
            # 按相邻字符码差 <= 2 将原串切分为极长合法段
            while j < n and abs(ord(word[j]) - ord(word[j - 1])) <= 2:
                j += 1
            ans += f(word[i:j])
            i = j
        return ans
