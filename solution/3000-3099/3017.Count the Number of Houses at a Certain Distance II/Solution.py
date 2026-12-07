# ============================================================================
# 3017. 按距离统计房屋对数目 II - 方法一：差分数组 / 图结构分解
# 【算法思路】
# 当 n <= 10^5 时无法 O(n^2) 枚举点对，需利用「链 + 单条捷径边 (x, y)」的拓扑结构在线性时间内统计各距离的房屋对数。
# 做法一（差分）：固定起点 i，从 i 出发向左右两侧及经捷径进入环的两条路径，会在距离轴上形成若干连续区间，对每个起点在 O(1) 个关键距离端点做 +1/-1 差分标记，最后求前缀和；做法二（分解）：按纯链、环内、尾巴到环三类点对直接公式累加。
# 【图示推演】
# 以 n = 5, x = 2, y = 4 为例（中间形成 2-3-4 三元环，两侧各挂 1 个尾节点 1 和 5）：
#   对每个起点 i 累加距离区间差分，最终前缀和还原：
#   距离 1: 10 对, 距离 2: 8 对, 距离 3: 2 对, 距离 4..5: 0 对
# 返回 [10, 8, 2, 0, 0]。
# 【复杂度分析】
# 时间复杂度 O(n)，单次遍历更新差分并求前缀和；空间复杂度 O(n)。
#
# 【语言实现说明】
# 本实现采用图结构分解法：分别计算压缩链、环内以及左右两条尾巴到环内节点的距离分布直方图并相加。
# ============================================================================

class Solution:
    def countOfPairs(self, n: int, x: int, y: int) -> list[int]:
        # 若 |x - y| <= 1 则捷径无效，直接返回纯链的距离分布
        if abs(x - y) <= 1:
            return [2 * x for x in reversed(range(n))]
        cycle_len = abs(x - y) + 1
        n2 = n - cycle_len + 2
        res = [2 * x for x in reversed(range(n2))]
        while len(res) < n:
            res.append(0)
        # 计算环内点对的距离直方图并按环长奇偶处理对径点
        res2 = [cycle_len * 2] * (cycle_len >> 1)
        if not cycle_len & 1:
            res2[-1] = cycle_len
        res2[0] -= 2
        for i in range(len(res2)):
            res[i] += res2[i]
        if x > y:
            x, y = y, x
        tail1 = x - 1
        tail2 = n - y
        # 分别累加左右两条尾链到环内各节点的距离分布
        for tail in (tail1, tail2):
            if not tail:
                continue
            i_mx = tail + (cycle_len >> 1)
            val_mx = 4 * min((cycle_len - 3) >> 1, tail)
            i_mx2 = i_mx - (1 - (cycle_len & 1))
            res3 = [val_mx] * i_mx
            res3[0] = 0
            res3[1] = 0
            if not cycle_len & 1:
                res3[-1] = 0
            for i, j in enumerate(range(4, val_mx, 4)):
                res3[i + 2] = j
                res3[i_mx2 - i - 1] = j
            for i in range(1, tail + 1):
                res3[i] += 2
            if not cycle_len & 1:
                mn = cycle_len >> 1
                for i in range(mn, mn + tail):
                    res3[i] += 2
            for i in range(len(res3)):
                res[i] += res3[i]
        return res
