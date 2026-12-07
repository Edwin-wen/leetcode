# ============================================================================
# 3734. 大于目标字符串的最小字典序回文排列 - 方法一：贪心构造
#
# 【算法思路】
# 先统计 s 中各字母频次：若奇数频次字母超过 1 个，则无法构成回文串，直接返回空串。
# 回文串由左半段（长度 halfLen = n / 2）与至多一个中心字母唯一决定。
# 先尽量让左半段匹配 target 的前 halfLen 个字符：若完全匹配且镜像后严格大于 target，直接返回。
# 否则从最长可匹配位置向前枚举分歧位 pos：在 pos 处放入严格大于 target[pos] 的最小可用字母，
# 剩余左半段字母按字典序升序填充，再镜像构造完整回文串，首个大于 target 的结果即为最优解。
#
# 【图示推演】
# 以 s = 「baba」, target = 「abba」 为例：freq = {a:2, b:2}, half = {a:1, b:1}, halfLen = 2：
# 1. 尝试完全匹配 targetHalf = 「ab」：可匹配，构造 「abba」，不严格大于 「abba」。
# 2. 从 pos = 1 向前枚举：targetHalf[1] = 'b'，无更大可用字母。
# 3. pos = 0：targetHalf[0] = 'a'，可选更大字母 'b'，剩余 'a' 升序填入得左半 「ba」，
#    镜像构造 「baab」 > 「abba」 -> 返回 「baab」。
#
# 【复杂度分析】
# 时间复杂度：O(n^2)（或 O(n * |Sigma|)），枚举分歧位并构造候选回文串。
# 空间复杂度：O(n)，用于存储候选字符串与字母频次数组。
# ============================================================================

class Solution:
    def lexPalindromicPermutation(self, s: str, target: str) -> str:
        def build(left: str, middle: str, n: int) -> str:
            right = left[::-1]
            if n % 2:
                return left + middle + right
            return left + right

        n = len(s)
        freq = [0] * 26
        for c in s:
            freq[ord(c) - 97] += 1
        odd = 0
        middle = ""
        for i, v in enumerate(freq):
            if v % 2:
                odd += 1
                middle = chr(97 + i)
        # 奇数频次字母超过 1 个时直接返回空串
        if odd > 1:
            return ""

        half = [v // 2 for v in freq]
        half_len = n // 2
        target_half = target[:half_len]
        remaining = half[:]
        prefix = []
        matched = 0
        for i in range(half_len):
            x = ord(target_half[i]) - 97
            if remaining[x] == 0:
                break
            prefix.append(target_half[i])
            remaining[x] -= 1
            matched += 1

        # 若左半段完全匹配 target 前缀且回文结果更大，直接返回
        if matched == half_len:
            cand = build("".join(prefix), middle, n)
            if cand > target:
                return cand

        last = half_len - 1 if matched == half_len else matched
        # 倒序枚举分歧位 pos，寻找最小合法回文排列
        for pos in range(last, -1, -1):
            rem = half[:]
            valid = True
            for i in range(pos):
                x = ord(target_half[i]) - 97
                if rem[x] == 0:
                    valid = False
                    break
                rem[x] -= 1
            if not valid:
                continue
            target_char = ord(target_half[pos]) - 97
            for c in range(target_char + 1, 26):
                if rem[c] == 0:
                    continue
                # 在 pos 处换上更大字母，剩余字母按字典序升序填充左半段
                left = target_half[:pos] + chr(97 + c)
                rem[c] -= 1
                for x in range(26):
                    left += chr(97 + x) * rem[x]
                    rem[x] = 0
                cand = build(left, middle, n)
                if cand > target:
                    return cand
                rem = half[:]
                for i in range(pos):
                    rem[ord(target_half[i]) - 97] -= 1
        return ""
