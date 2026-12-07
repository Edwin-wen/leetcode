# ============================================================================
# 85. 最大矩形：单调栈
#
# 【题目描述】
# 给定一个仅包含 0 和 1 、大小为 rows x cols 的二维二进制矩阵，找出只包含 1 的最大矩形，并返回其面积。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
# 输出：6
# 解释：最大矩形如上图所示。
#
# 示例 2：
#
# 输入：matrix = [["0"]]
# 输出：0
#
# 示例 3：
#
# 输入：matrix = [["1"]]
# 输出：1
#
# 提示：
#
# - rows == matrix.length
#
# - cols == matrix[0].length
#
# - 1 <= rows, cols <= 200
#
# - matrix[i][j] 为 '0' 或 '1'
#
# 【算法思路】
# 枚举矩阵的每一行作为矩形底边：定义 heights[j] 为从当前行第 j 列向上连续出现字符「1」的个数（遇到「0」则归零，遇到「1」则累加 1）。
# 这样每一行都等价于第 84 题的一维柱状图最大矩形问题，直接调用单调栈在 O(n) 时间内求出以当前行为底的最大矩形面积，对所有行取最大值即可。
#
# 【图示推演】
# 示例：matrix 前三行如下
# 行0: [1, 0, 1, 0, 0] -> heights=[1, 0, 1, 0, 0] -> 最大矩形=1
# 行1: [1, 0, 1, 1, 1] -> heights=[2, 0, 2, 1, 1] -> 最大矩形=3
# 行2: [1, 1, 1, 1, 1] -> heights=[3, 1, 3, 2, 2] -> 最大矩形=6 (高2x宽3)
# 行3: [1, 0, 0, 1, 0] -> heights=[4, 0, 0, 3, 0] -> 最大矩形=4
# 综合所有行，最大面积为 6
#
# 【复杂度分析】
# 时间复杂度：O(mn)，共 m 行，每行更新高度并运行一次 O(n) 单调栈；空间复杂度：O(n)。
#
# 【语言实现说明】
# Python 版本的 largestRectangleArea 辅助函数采用两趟单调栈分别计算 left 与 right 数组（先正序求 left，清空栈后再逆序求 right），与题解正文描述的两趟步骤完全一致。
# ============================================================================

class Solution:
    def maximalRectangle(self, matrix: list[list[str]]) -> int:
        heights = [0] * len(matrix[0])
        ans = 0
        # 逐行累加以当前行为底的直方图高度
        for row in matrix:
            for j, v in enumerate(row):
                if v == "1":
                    heights[j] += 1
                else:
                    heights[j] = 0
            # 对当前行高度数组求最大矩形面积并更新答案
            ans = max(ans, self.largestRectangleArea(heights))
        return ans

    def largestRectangleArea(self, heights: list[int]) -> int:
        n = len(heights)
        stk = []
        left = [-1] * n
        right = [n] * n
        # 第一趟正序单调栈，记录每根柱子左侧首个更矮下标
        for i, h in enumerate(heights):
            while stk and heights[stk[-1]] >= h:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        # 第二趟逆序单调栈，记录每根柱子右侧首个更矮下标
        for i in range(n - 1, -1, -1):
            h = heights[i]
            while stk and heights[stk[-1]] >= h:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)
        return max(h * (right[i] - left[i] - 1) for i, h in enumerate(heights))
