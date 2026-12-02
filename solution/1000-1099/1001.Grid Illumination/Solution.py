# ============================================================================
# 1001. 网格照明 - 方法一：哈希表
# 【算法思路】
# 网格边长 n 可达 10^9，不能直接开二维数组。一盏位于 (i, j) 的灯照亮行 i、列 j、主对角线 i - j 和副对角线 i + j，因此用集合 s 去重记录亮灯坐标，并用四张哈希表分别统计这四条直线上的亮灯数量。
# 每次查询 (i, j) 时，只要其所在四条直线中任意一条的灯数大于 0 即被照亮；随后遍历 (i, j) 及其周围 8 个邻格，若存在亮灯则从集合移除并将对应四条直线的计数各减 1。
# 【图示推演】
# 示例：n = 5, lamps = [[0,0],[4,4]], queries = [[1,1],[1,0]]
#   初始：row={0:1,4:1}, col={0:1,4:1}, diag1={0:2}, diag2={0:1,8:1}
#   查询 (1,1)：diag1[0]=2 > 0 -> ans[0]=1；关闭九宫格内的 (0,0)，diag1[0] 变为 1
#   查询 (1,0)：四条线计数均为 0 -> ans[1]=0 -> 返回 [1, 0]
# 【复杂度分析】
# 时间复杂度：O(m + q)，其中 m、q 分别为 lamps 和 queries 长度。空间复杂度：O(m)。
# ============================================================================

class Solution:
    def gridIllumination(
        self, n: int, lamps: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        # 使用集合对初始亮灯坐标去重
        s = {(i, j) for i, j in lamps}
        row, col, diag1, diag2 = Counter(), Counter(), Counter(), Counter()
        for i, j in s:
            row[i] += 1
            col[j] += 1
            diag1[i - j] += 1
            diag2[i + j] += 1
        ans = [0] * len(queries)
        for k, (i, j) in enumerate(queries):
            # 四条直线任意一条计数非零即说明当前格子被照亮
            if row[i] or col[j] or diag1[i - j] or diag2[i + j]:
                ans[k] = 1
            for x in range(i - 1, i + 2):
                for y in range(j - 1, j + 2):
                    # 检查 3x3 邻域内是否有亮灯，若有则熄灭并更新计数
                    if (x, y) in s:
                        s.remove((x, y))
                        row[x] -= 1
                        col[y] -= 1
                        diag1[x - y] -= 1
                        diag2[x + y] -= 1
        return ans
