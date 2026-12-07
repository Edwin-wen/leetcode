# ============================================================================
# 339. 嵌套列表加权和 - 方法一：深度优先搜索（DFS）
#
# 【题目描述】
# 给定一个嵌套的整数列表 nestedList ，每个元素要么是整数，要么是列表。同时，列表中元素同样也可以是整数或者是另一个列表。
#
# 整数的 深度 是其在列表内部的嵌套层数。例如，嵌套列表 [1,[2,2],[[3],2],1] 中每个整数的值就是其深度。
#
# 请返回该列表按深度加权后所有整数的总和。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：nestedList = [[1,1],2,[1,1]]
# 输出：10
# 解释：因为列表中有四个深度为 2 的 1 ，和一个深度为 1 的 2。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：nestedList = [1,[4,[6]]]
# 输出：27
# 解释：一个深度为 1 的 1，一个深度为 2 的 4，一个深度为 3 的 6。所以，1 + 4*2 + 6*3 = 27。
#
# 示例 3：
#
# 输入：nestedList = [0]
# 输出：0
#
# 提示：
#
# - 1
#
# - 嵌套列表中整数的值在范围 [-100, 100] 内
#
# - 任何整数的最大 深度 都小于或等于 50
#
# 【算法思路】
# 嵌套列表天然构成一棵多叉树结构，每个整数节点对总和的贡献等于「整数值 × 当前嵌套深度」，顶层深度为 1。
# 定义递归函数 dfs(nestedList, depth)：遍历列表中的每一项 item，若 item.isInteger() 为真则累加 item.getInteger() * depth；否则递归调用 dfs(item.getList(), depth + 1) 并累加子列表结果。
#
# 【图示推演】
# 以 nestedList = [1, [4, [6]]] 为例：
#   depth=1: 遇整数 1 -> 贡献 1*1 = 1; 遇列表 [4, [6]] -> 进入 depth=2
#     depth=2: 遇整数 4 -> 贡献 4*2 = 8; 遇列表 [6] -> 进入 depth=3
#       depth=3: 遇整数 6 -> 贡献 6*3 = 18
#   总加权和 = 1 + 8 + 18 = 27
#
# 【复杂度分析】
# 时间复杂度：O(N)，其中 N 为嵌套列表中元素（整数与子列表）的总数，每个元素访问一次。
# 空间复杂度：O(D)，其中 D 为最大嵌套深度，即递归调用栈深度。
# ============================================================================

# """
# This is the interface that allows for creating nested lists.
# You should not implement it, or speculate about its implementation
# """
# class NestedInteger:
#    def __init__(self, value=None):
#        """
#        If value is not specified, initializes an empty list.
#        Otherwise initializes a single integer equal to value.
#        """
#
#    def isInteger(self):
#        """
#        @return True if this NestedInteger holds a single integer, rather than a nested list.
#        :rtype bool
#        """
#
#    def add(self, elem):
#        """
#        Set this NestedInteger to hold a nested list and adds a nested integer elem to it.
#        :rtype void
#        """
#
#    def setInteger(self, value):
#        """
#        Set this NestedInteger to hold a single integer equal to value.
#        :rtype void
#        """
#
#    def getInteger(self):
#        """
#        @return the single integer that this NestedInteger holds, if it holds a single integer
#        Return None if this NestedInteger holds a nested list
#        :rtype int
#        """
#
#    def getList(self):
#        """
#        @return the nested list that this NestedInteger holds, if it holds a nested list
#        Return None if this NestedInteger holds a single integer
#        :rtype list[NestedInteger]
#        """
class Solution:
    def depthSum(self, nestedList: list[NestedInteger]) -> int:
        def dfs(nestedList, depth):
            depth_sum = 0
            for item in nestedList:
                # 若为整数则按当前嵌套深度加权累计
                if item.isInteger():
                    depth_sum += item.getInteger() * depth
                else:
                    # 若为子列表则以 depth + 1 继续递归
                    depth_sum += dfs(item.getList(), depth + 1)
            return depth_sum

        # 从深度 1 开始搜索整个嵌套列表
        return dfs(nestedList, 1)
