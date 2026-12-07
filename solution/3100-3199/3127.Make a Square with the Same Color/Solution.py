# ============================================================================
# 3127. 构造相同颜色的正方形 - 方法一：枚举 2x2 子网格
# 【题目描述】
# 给你一个二维 3 x 3 的矩阵 grid ，每个格子都是一个字符，要么是 'B' ，要么是 'W' 。字符 'W' 表示白色，字符 'B' 表示黑色。
#
# 你的任务是改变 至多一个 格子的颜色，使得矩阵中存在一个 2 x 2 颜色完全相同的正方形。
#
# 如果可以得到一个相同颜色的 2 x 2 正方形，那么返回 true ，否则返回 false 。
#
# .grid-container {
# display: grid;
# grid-template-columns: 30px 30px 30px;
# padding: 10px;
# }
# .grid-item {
# background-color: black;
# border: 1px solid gray;
# height: 30px;
# font-size: 30px;
# text-align: center;
# }
# .grid-item-white {
# background-color: white;
# }
#
# 示例 1：
#
# 输入：grid = [["B","W","B"],["B","W","W"],["B","W","B"]]
#
# 输出：true
#
# 解释：
#
# 修改 grid[0][2] 的颜色，可以满足要求。
#
# 示例 2：
#
# 输入：grid = [["B","W","B"],["W","B","W"],["B","W","B"]]
#
# 输出：false
#
# 解释：
#
# 只改变一个格子颜色无法满足要求。
#
# 示例 3：
#
# 输入：grid = [["B","W","B"],["B","W","W"],["B","W","W"]]
#
# 输出：true
#
# 解释：
#
# grid 已经包含一个 2 x 2 颜色相同的正方形了。
#
# 提示：
#
# - grid.length == 3
#
# - grid[i].length == 3
#
# - grid[i][j] 要么是 'W' ，要么是 'B' 。
#
# 【算法思路】
# 网格固定为 3x3，共有 4 个 2x2 子正方形（左上角坐标分别为 (0,0), (0,1), (1,0), (1,1)）。
# 至多改变 1 个格子的颜色能使某个 2x2 子正方形同色，等价于该 2x2 内 4 个格子的颜色分布不是「2 黑 2 白」，即黑色个数与白色个数不相等（3:1、1:3、4:0 或 0:4 均满足）。
# 枚举全部 4 个 2x2 子网格，统计 'W' 与 'B' 的数量，只要存在 cnt1 != cnt2 即返回 true，否则返回 false。
# 【图示推演】
# 示例：grid = [[B,W,B],[B,W,W],[B,W,B]]
# 检查 (0,0) 子块 [B,W,B,W]：cnt1=2, cnt2=2（相等，不满足）
# 检查 (0,1) 子块 [W,B,W,W]：cnt1=3, cnt2=1（不等，改 1 格即可全白 -> 返回 true）。
# 【复杂度分析】
# 时间复杂度：O(1)，固定检查至多 4 个 2x2 子网格（共 16 次格子读取）。
# 空间复杂度：O(1)，仅使用常数额外空间。
# ============================================================================

class Solution:
    def canMakeSquare(self, grid: list[list[str]]) -> bool:
        for i in range(0, 2):
            for j in range(0, 2):
                cnt1 = cnt2 = 0
                # 通过 pairwise 偏移依次统计当前 2x2 子网格内黑白格子数
                for a, b in pairwise((0, 0, 1, 1, 0)):
                    x, y = i + a, j + b
                    cnt1 += grid[x][y] == "W"
                    cnt2 += grid[x][y] == "B"
                # 黑白数量不等说明至多修改 1 格即可全同色
                if cnt1 != cnt2:
                    return True
        return False
