# ============================================================================
# 2055. 蜡烛之间的盘子 - 方法一：前缀和 + 最近蜡烛预处理
# 【算法思路】
# 一个盘子在查询区间 [l, r] 内被两支蜡烛夹住，等价于它位于「l 右侧（含 l）最近蜡烛 i」与「r 左侧（含 r）最近蜡烛 j」之间。
# 预处理三个数组：盘子数量前缀和 presum、每个位置左侧最近蜡烛下标 left、右侧最近蜡烛下标 right。对每个查询 [l, r]，取 i = right[l]、j = left[r]，若 i >= 0、j >= 0 且 i < j，则 O(1) 返回 presum[j] - presum[i + 1]。
# 【图示推演】
# 示例：s = 「**|**|***|」（下标 0~9），查询 [2, 5] 与 [5, 9]
#   presum = [0,1,2,2,3,4,4,5,6,7,7]
#   查询 [2, 5]：i = right[2] = 2，j = left[5] = 5 -> presum[5] - presum[3] = 4 - 2 = 2
#   查询 [5, 9]：i = right[5] = 5，j = left[9] = 9 -> presum[9] - presum[6] = 7 - 4 = 3
# 【复杂度分析】
# 时间复杂度：O(n + q)，其中 n 为字符串长度，q 为查询次数。
# 空间复杂度：O(n)，用于存储前缀和及左右最近蜡烛数组。
# ============================================================================

class Solution:
    def platesBetweenCandles(self, s: str, queries: list[list[int]]) -> list[int]:
        n = len(s)
        presum = [0] * (n + 1)
        for i, c in enumerate(s):
            # 构建盘子 '*' 的前缀和数组 presum
            presum[i + 1] = presum[i] + (c == '*')

        left, right = [0] * n, [0] * n
        l = r = -1
        for i, c in enumerate(s):
            if c == '|':
                l = i
            # 预处理每个位置左侧最近蜡烛下标 left
            left[i] = l
        for i in range(n - 1, -1, -1):
            if s[i] == '|':
                r = i
            right[i] = r

        ans = [0] * len(queries)
        for k, (l, r) in enumerate(queries):
            i, j = right[l], left[r]
            if i >= 0 and j >= 0 and i < j:
                # 区间内最左蜡烛 i 与最右蜡烛 j 之间的盘子数为 presum[j] - presum[i + 1]
                ans[k] = presum[j] - presum[i + 1]
        return ans
