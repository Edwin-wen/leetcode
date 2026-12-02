# ============================================================================
# 76. 最小覆盖子串 - 方法一：计数 + 双指针
#
# 【算法思路】
# 用 need 统计目标串 t 各字符所需频次，用 window 统计当前滑动窗口内各字符频次，cnt 记录窗口中已满足 t 配额的字符总个数。
# 右指针 r 不断右移扩张窗口：每当 window[c] <= need[c] 时，说明该字符对覆盖 t 做了有效贡献，cnt 加 1。
# 一旦 cnt == t.length()，窗口已完全覆盖 t，尝试更新最短窗口 [k, k + mi)，并不断右移左指针 l 收缩至不再覆盖为止。
#
# 【图示推演】
# 以 s = 「ADOBECODEBANC」, t = 「ABC」 (n=3) 为例：
# 1. r 移到 5 ('C')：窗口 「ADOBEC」，cnt=3 -> 记录长度 6 (「ADOBEC」)
# 2. 收缩 l：移出 'A' 后 cnt=2，l 停在 1 ('D')
# 3. r 继续右移至 10 ('A')：窗口 「DOBECODEBA」，cnt=3；收缩 l 至 5 ('C') -> 窗口 「CODEBA」 长 6
# 4. r 移至 12 ('C')：收缩 l 至 9 ('B') -> 窗口 「BANC」 长 4 -> 最小覆盖子串为 「BANC」
#
# 【复杂度分析】
# 时间复杂度：O(m + n)，左右指针各单调遍历字符串 s 一次；空间复杂度：O(|Σ|)，|Σ| 为字符集大小。
# ============================================================================

class Solution:
    def minWindow(self, s: str, t: str) -> str:
        need = Counter(t)
        window = Counter()
        cnt = l = 0
        k, mi = -1, inf
        for r, c in enumerate(s):
            # 右指针纳入字符 c，若未超出 need 配额则有效覆盖数加 1
            window[c] += 1
            if need[c] >= window[c]:
                cnt += 1
            # 已覆盖全部目标字符时，更新最短窗口并持续右移左边界
            while cnt == len(t):
                if r - l + 1 < mi:
                    mi = r - l + 1
                    k = l
                # 左端移除必要字符会导致覆盖缺口，同步减少 cnt
                if need[s[l]] >= window[s[l]]:
                    cnt -= 1
                window[s[l]] -= 1
                l += 1
        return "" if k < 0 else s[k : k + mi]
