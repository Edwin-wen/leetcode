# ============================================================================
# 3501. 操作后最大活跃区段数 II - 方法一：ST 表
# 【算法思路】
# 与 I 题相同，一次合法操作的净收益等于查询子串 s[L..R] 内某两段被 「1」 隔开的连续 「0」 的长度之和，答案即为整串 「1」 的总数 active 加上区间内最大净收益。
# 预处理所有连续 「0」 段的 (起始位置, 长度) 存入 zeros，并用 idx[i] 记录位置 i 左侧（含自身）最近的 「0」 段编号；对相邻两段 「0」 的长度之和建立稀疏表（ST 表），支持 O(1) 区间最大值查询。
# 回答查询 [L, R] 时分四种候选情况取最大值：1) 完全落在 [L, R] 内部的相邻 「0」 段对（ST 表 O(1) 查询）；2) 左端点 L 截断的残段与右端点 R 截断的残段恰好相邻；3) 左残段与其右侧第一个完整 「0」 段配对；4) 右残段与其左侧最后一个完整 「0」 段配对。
# 【图示推演】
# 以 s = 「0100」, queries = [[0,3], [0,2], [1,3]] 为例（active = 1）：
#   zeros = [(0,1), (2,2)]，相邻段和 st[0] = [1+2=3]
#   查询 [0,3]：左残段 cntL=1 (段0)，右残段 cntR=2 (段1)，相邻 -> 1 + 1 + 2 = 4
#   查询 [0,2]：左残段 cntL=1 (段0)，右残段 cntR=1 (段1)，相邻 -> 1 + 1 + 1 = 3
#   查询 [1,3]：区间内仅有 1 段 「0」 -> 无法交易 -> 返回 active = 1。
# 【复杂度分析】
# 时间复杂度：O(n log n + q)，其中 n 为字符串长度，q 为查询次数，建 ST 表 O(n log n)，每次查询 O(1)。
# 空间复杂度：O(n log n)，用于存储 「0」 段信息及 ST 表。
# ============================================================================

class Solution:
    def maxActiveSectionsAfterTrade(
        self, s: str, queries: list[list[int]]
    ) -> list[int]:
        n = len(s)
        active = s.count('1')
        if '0' not in s:
            return [active] * len(queries)

        zeros = []
        idx = [0] * n
        for i in range(n):
            if s[i] == '0':
                if i and s[i - 1] == '0':
                    zeros[-1][1] += 1
                else:
                    zeros.append([i, 1])
            # 预处理所有连续 「0」 段的起始位置与长度，并用 idx 记录位置归属
            idx[i] = len(zeros) - 1

        m = len(zeros) - 1
        K = m.bit_length() if m else 0
        st = [[0] * max(m, 0) for _ in range(max(K, 1))]
        for i in range(m):
            # 对相邻 「0」 段长度和构建 ST 表以实现 O(1) 区间最值查询
            st[0][i] = zeros[i][1] + zeros[i + 1][1]
        for k in range(1, K):
            for i in range(m - (1 << k) + 1):
                st[k][i] = max(st[k - 1][i], st[k - 1][i + (1 << (k - 1))])

        def query(l: int, r: int) -> int:
            if l > r or m <= 0:
                return 0
            k = (r - l + 1).bit_length() - 1
            return max(st[k][l], st[k][r - (1 << k) + 1])

        ans = []
        for L, R in queries:
            iL, iR = idx[L], idx[R]
            cntL = -1 if iL < 0 else zeros[iL][1] - (L - zeros[iL][0])
            cntR = -1 if iR < 0 else R - zeros[iR][0] + 1
            start = iL + 1
            end = iR - (s[R] == '0')
            best = active
            if start < end:
                # 合并内部完整相邻段对（ST 表）与左右端点残段参与配对的最大收益
                best = max(best, active + query(start, end - 1))
            if s[L] == '0' and s[R] == '0' and iL + 1 == iR:
                best = max(best, active + cntL + cntR)
            if s[L] == '0' and iL + 1 < iR + (s[R] == '1'):
                best = max(best, active + cntL + zeros[iL + 1][1])
            if s[R] == '0' and iL < iR - 1:
                best = max(best, active + cntR + zeros[iR - 1][1])
            ans.append(best)
        return ans
