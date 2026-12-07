# ============================================================================
# 3579. 字符串转换需要的最小操作数 - 方法一：贪心 + 动态规划
#
# 【算法思路】
# 定义 f[i] 表示将 word1 前 i 个字符转换为 word2 前 i 个字符所需的最小操作数，枚举最后一段起点 j 进行转移。
# 对于子串 [l, r]，反转操作至多做一次且可放在最前，因此比较不反转 calc(l, r, false) 与先反转 1 + calc(l, r, true) 的较小值。
# 在 calc 中，遍历位置对比字符对 (a, b)：若 a != b 且此前存在互逆的未配对 (b, a)，则两者可用一次交换同时解决，否则记入待处理计数并将操作数加 1。
#
# 【图示推演】
# 以 word1 = 「abcdf」, word2 = 「dacbe」 为例：
# 子串 [0,1] (「ab」->「da」): 不反转需 2 次；先反转得「ba」再替换 b->d 共 1+1=2 次
# 子串 [2,2] (「c」->「c」): 需 0 次，f[3] = f[2] + 0 = 2
# 子串 [3,4] (「df」->「be」): 需 2 次替换，f[5] = f[3] + 2 = 4
#
# 【复杂度分析】
# 时间复杂度 O(n^3 + |Σ|^2)，空间复杂度 O(n + |Σ|^2)，其中 n 为字符串长度，|Σ| = 26。
# ============================================================================

class Solution:
    def minOperations(self, word1: str, word2: str) -> int:
        def calc(l: int, r: int, rev: bool) -> int:
            cnt = Counter()
            res = 0
            for i in range(l, r + 1):
                # 若选择反转，则将 word1 的下标从右向左映射
                j = r - (i - l) if rev else i
                a, b = word1[j], word2[i]
                if a != b:
                    # 若存在互逆字符对 (b, a)，可通过一次交换配对消去
                    if cnt[(b, a)] > 0:
                        cnt[(b, a)] -= 1
                    else:
                        # 否则记录当前失配字符对 (a, b) 并累加一次操作
                        cnt[(a, b)] += 1
                        res += 1
            return res

        n = len(word1)
        f = [inf] * (n + 1)
        f[0] = 0
        for i in range(1, n + 1):
            for j in range(i):
                # 取不反转与先反转一次两种方案的较小操作数
                t = min(calc(j, i - 1, False), 1 + calc(j, i - 1, True))
                # 状态转移：更新前 i 个字符的最小操作数
                f[i] = min(f[i], f[j] + t)
        return f[n]
