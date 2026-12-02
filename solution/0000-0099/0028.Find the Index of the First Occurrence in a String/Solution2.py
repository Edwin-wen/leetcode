# ============================================================================
# 28. 找出字符串中第一个匹配项的下标 - 方法二：Rabin-Karp 字符串匹配算法
#
# 【算法思路】
# 将长度固定为 m 的字符串视作 256 进制大整数，并对大素数 mod = 2^31 - 1 取模得到滚动哈希。
# 先算出 needle 的目标哈希 target 以及最高位权重 multi = 256^(m-1) % mod。
# 右指针右移将新字符纳入窗口哈希；窗口满 m 个字符且哈希相等时再核对原串以防碰撞，失配则减去最左字符贡献并右移左指针。
#
# 【图示推演】
# haystack = 「ababc」, needle = 「abc」 (m=3, base=256)
#   target = hash(「abc」), multi = 256^2 % mod
#   窗口 [0..2] 「aba」: sha != target -> 减去 「a」*multi, 左移 left=1
#   窗口 [1..3] 「bab」: sha != target -> 减去 「b」*multi, 左移 left=2
#   窗口 [2..4] 「abc」: sha == target 且原串核对相等 -> 返回 left = 2
#
# 【复杂度分析】
# 时间复杂度：期望 O(n + m)，哈希冲突极少，每个字符仅进出滑动窗口一次。
# 空间复杂度：O(1)，仅维护常数个整型哈希变量。
# ============================================================================

class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        n, m = len(haystack), len(needle)
        mod = (1 << 31) - 1
        target = sha = 0
        multi = 1
        # 计算模式串的滚动哈希基准值 target
        for i in range(m):
            target = (target * 256 + ord(needle[i])) % mod
        # 预计算 256^(m-1) % mod 以便 O(1) 移出窗口左端字符
        for _ in range(1, m):
            multi = multi * 256 % mod
        left = 0
        for right in range(n):
            # 将当前右端字符纳入窗口哈希
            sha = (sha * 256 + ord(haystack[right])) % mod
            if right - left + 1 < m:
                continue
            # 哈希相等且子串核对一致时，立即返回起始索引
            if sha == target and haystack[left : right + 1] == needle:
                return left
            # 从哈希中减去左端滑出字符的贡献并右移 left
            sha = (sha - ord(haystack[left]) * multi % mod + mod) % mod
            left += 1
        return -1
