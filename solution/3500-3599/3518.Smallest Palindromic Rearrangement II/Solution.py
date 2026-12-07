# ============================================================================
# 3518. 最小回文排列 II - 方法一：组合计数 + 逐位试填
# 【算法思路】
# 回文串由前半部分多重集唯一决定，因此求第 k 小不同回文排列等价于求前半部分字符多重集的第 k 小不同排列。
# 统计各字符频次并取半得到 half，若奇数频次字符超过 1 个或总排列数小于 k 则无解返回空串。
# 从左到右逐位试填 'a'..'z'：假设当前位选字母 i，计算剩余字符的多重集排列数 suffix（超过 k 上限 10^6+1 时截断防溢出）；若 suffix >= rank 则确定选 i，否则令 rank -= suffix 并尝试下一个字母。最后补上中心字符并镜像右半部分。
# 【图示推演】
# 以 s = 「abba」, k = 2 为例：half = {'a':1, 'b':1}，halfLen = 2，rank = 2：
# 1. 第 0 位试填 'a'：剩余 {'b':1}，suffix = 1 < rank(2) -> 跳过 'a'，rank = 2 - 1 = 1
# 2. 第 0 位试填 'b'：剩余 {'a':1}，suffix = 1 >= rank(1) -> 确定第 0 位为 'b'
# 3. 第 1 位试填 'a'：剩余空集，suffix = 1 >= rank(1) -> 确定第 1 位为 'a'
# 4. 镜像右半部分：「ba」 -> 「baab」
# 【复杂度分析】
# 时间复杂度：O(n * |Σ|^2)，其中 n 为字符串长度，|Σ| = 26，由于组合数在达到 k 上限时立即截断，单次计数极快。
# 空间复杂度：O(n + |Σ|)，用于存储结果串与频次数组。
# ============================================================================

class Solution:
    def smallestPalindrome(self, s: str, k: int) -> str:
        limit = 1_000_001
        freq = [0] * 26
        for ch in s:
            freq[ord(ch) - 97] += 1
        odd = 0
        mid = 26
        for i, v in enumerate(freq):
            if v & 1:
                odd += 1
                mid = i
        if odd > 1:
            return ""
        half = [v // 2 for v in freq]
        half_len = sum(half)

        # 计算多重集排列数，超过 limit 时截断避免大数计算
        def count_permutations(counts: list[int]) -> int:
            remaining = sum(counts)
            perms = 1
            for count in counts:
                if count == 0:
                    continue
                selected = min(count, remaining - count)
                combos = 1
                for step in range(1, selected + 1):
                    combos = combos * (remaining - step + 1) // step
                    if combos >= limit:
                        combos = limit
                        break
                perms *= combos
                if perms >= limit:
                    return limit
                remaining -= count
            return perms

        # 总排列数不足 k 则无解
        if k > count_permutations(half):
            return ""
        n = len(s)
        pal = [""] * n
        rank = k
        pos = 0
        for _ in range(half_len):
            for i in range(26):
                if half[i] == 0:
                    continue
                half[i] -= 1
                # 试填字母 i 后统计剩余后缀排列数
                suffix = count_permutations(half)
                # 若后缀排列数 >= rank 则选定该字母，否则扣减 rank 并回溯
                if suffix >= rank:
                    pal[pos] = chr(97 + i)
                    pos += 1
                    break
                rank -= suffix
                half[i] += 1
        if mid < 26:
            pal[half_len] = chr(97 + mid)
        for i in range(half_len):
            pal[n - 1 - i] = pal[i]
        return "".join(pal)
