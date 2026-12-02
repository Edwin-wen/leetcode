# ============================================================================
# 1178. 猜字谜 - 方法一：状态压缩 + 哈希表 + 子集枚举
# 【算法思路】
# 合法谜底 word 只需满足其字符集合是谜面 puzzle 字符集合的子集，且包含 puzzle 的首字母。因此可将每个单词压缩为 26 位二进制掩码 mask，并用哈希表 cnt 统计各掩码出现次数。
# 由于每个谜面长度固定为 7，枚举其二进制掩码 mask 的所有非空子集 j（利用 j = (j - 1) & mask），若 j 包含谜面首字母则累加 cnt[j]。
# 【图示推演】
# 以 puzzle = 「abslute」（首字母 'a'，第 0 位）为例：
#   1. 计算 puzzle 的位掩码 mask（含 7 个 1 位）
#   2. 沿 j = (j - 1) & mask 枚举 mask 的 2^7 - 1 个非空子集
#   3. 仅当 (j >> 0) & 1 == 1 时，将 cnt[j] 累加到当前谜面答案。
# 【复杂度分析】
# 时间复杂度：O(m|w| + n * 2^|p|)，|p| = 7 故每谜面枚举 128 次；空间复杂度：O(m)。
# ============================================================================

class Solution:
    def findNumOfValidWords(self, words: list[str], puzzles: list[str]) -> list[int]:
        cnt = Counter()
        for w in words:
            mask = 0
            for c in w:
                # 将每个单词的字母集合状态压缩为整数掩码
                mask |= 1 << (ord(c) - ord("a"))
            cnt[mask] += 1

        ans = []
        for p in puzzles:
            mask = 0
            for c in p:
                mask |= 1 << (ord(c) - ord("a"))
            x, i, j = 0, ord(p[0]) - ord("a"), mask
            while j:
                # 若当前子集包含谜面首字母，则累加匹配单词数
                if j >> i & 1:
                    x += cnt[j]
                # 通过 (j - 1) & mask 跳到下一个二进制子集
                j = (j - 1) & mask
            ans.append(x)
        return ans
