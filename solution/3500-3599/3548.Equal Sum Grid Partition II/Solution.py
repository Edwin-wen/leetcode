# ============================================================================
# 3548. 等和矩阵分割 II - 方法一：枚举分割线
# 【算法思路】
# 编写 check(g) 枚举所有水平分割线（将矩阵分为上部分 0..i 和下部分 i+1..m-1），并通过转置矩阵复用 check(rotate(grid)) 覆盖所有垂直分割线。
# 用 s1、s2 与哈希表 cnt1、cnt2 动态维护上下两部分的元素和与元素频次。若 s1 == s2 直接返回 true；否则设 diff = |s1 - s2|，在和较大的一侧查找是否存在值为 diff 的单元格。
# 为保证移除该单元格后该侧仍连通，需满足以下条件之一：(1) 该侧行数 > 1 且列数 > 1；(2) 该侧仅 1 行且 diff 位于该行首尾端点；(3) 该侧仅 1 列（n == 1）且 diff 位于该列首尾端点。
# 【图示推演】
# 以 grid = [[1, 2], [3, 4]] 为例：
# 1. 水平分割 i=0：上 [1,2] (s1=3)，下 [3,4] (s2=7)，diff = 4，下侧仅 1 行且右端 g[1][1]=4==diff -> 可移除 4 但需检查，实际上例转置后同样可切
# 2. 垂直分割（转置后 [[1,3],[2,4]]）：上 s1=4, 下 s2=6, diff=2，下侧 1 行且首端为 2 -> 移除后仍连通，返回 true
# 【复杂度分析】
# 时间复杂度：O(m * n)，水平和转置后各线性扫描一次矩阵。
# 空间复杂度：O(m * n)，哈希表与转置矩阵占用 O(m * n) 空间。
# ============================================================================

class Solution:
    def canPartitionGrid(self, grid: list[list[int]]) -> bool:
        def check(g: list[list[int]]) -> bool:
            m, n = len(g), len(g[0])
            s1 = s2 = 0
            cnt1 = defaultdict(int)
            cnt2 = defaultdict(int)
            for i, row in enumerate(g):
                for j, x in enumerate(row):
                    s2 += x
                    cnt2[x] += 1
            for i, row in enumerate(g[: m - 1]):
                # 逐行移动分割线，更新上下两部分的和与元素计数
                for x in row:
                    s1 += x
                    s2 -= x
                    cnt1[x] += 1
                    cnt2[x] -= 1
                if s1 == s2:
                    return True
                if s1 < s2:
                    diff = s2 - s1
                    if cnt2[diff]:
                        if (
                            # 判断下部分移除 diff 后是否连通（多行多列或位于单行/单列端点）
                            (m - i - 1 > 1 and n > 1)
                            or (
                                i == m - 2
                                and (g[i + 1][0] == diff or g[i + 1][-1] == diff)
                            )
                            or (n == 1 and (g[i + 1][0] == diff or g[-1][0] == diff))
                        ):
                            return True
                else:
                    diff = s1 - s2
                    if cnt1[diff]:
                        if (
                            # 判断上部分移除 diff 后是否连通
                            (i + 1 > 1 and n > 1)
                            or (i == 0 and (g[0][0] == diff or g[0][-1] == diff))
                            or (n == 1 and (g[0][0] == diff or g[i][0] == diff))
                        ):
                            return True
            return False

        # 利用 zip(*grid) 转置矩阵以复用水平分割逻辑处理垂直分割
        return check(grid) or check(list(zip(*grid)))
