# ============================================================================
# 385. 迷你语法分析器 - 方法一：递归下降解析
#
# 【题目描述】
# 给定一个字符串 s 表示一个整数嵌套列表，实现一个解析它的语法分析器并返回解析的结果 NestedInteger 。
#
# 列表中的每个元素只可能是整数或整数嵌套列表
#
# 示例 1：
#
# 输入：s = "324",
# 输出：324
# 解释：你应该返回一个 NestedInteger 对象，其中只包含整数值 324。
#
# 示例 2：
#
# 输入：s = "[123,[456,[789]]]",
# 输出：[123,[456,[789]]]
# 解释：返回一个 NestedInteger 对象包含一个有两个元素的嵌套列表：
# 1. 一个 integer 包含值 123
# 2. 一个包含两个元素的嵌套列表：
# i. 一个 integer 包含值 456
# ii. 一个包含一个元素的嵌套列表
# a. 一个 integer 包含值 789
#
# 提示：
#
# - 1 <= s.length <= 5 * 10^4
#
# - s 由数字、方括号 "[]"、负号 '-' 、逗号 ','组成
#
# - 用例保证 s 是可解析的 NestedInteger
#
# - 输入中的所有值的范围是 [-10^6, 10^6]
#
# 【算法思路】
# 根据输入字符串 s 的语法结构进行递归下降解析：
# 1）若 s 为空串或 「[]」，直接返回空的 NestedInteger 列表对象；
# 2）若 s 不以 '[' 开头，说明当前片段是一个纯整数，直接解析并返回单整数 NestedInteger；
# 3）否则 s 形如 [elem_1, elem_2, ...]：去掉外层左右括号（从 i = 1 开始扫描），用 depth 维护当前嵌套括号深度，用 j 记录当前顶层元素的起始下标。
#    遇到 '[' 时 depth 加 1，遇到 ']' 时 depth 减 1（注意最外层的结尾 ']' 使 depth 回到 0 之前或在 depth == 0 且 i == len - 1 时触发切分）；
#    当 depth == 0 且遇到逗号 ',' 或字符串末尾右括号时，截取 s[j:i] 递归解析并 add 到结果列表，随后更新 j = i + 1。
#
# 【图示推演】
# 示例 s = 「[123,[456,[789]]]」：
#   外层从 j=1 开始：
#     i=4 (','), depth==0 -> 递归解析 「123」 得整数 123 并 add
#     j=5, i=6..15 经过内层 '[' 与 ']'，depth 升至 2 后逐级降回 0
#     i=16 (最外层 ']'), depth==0 -> 递归解析 「[456,[789]]」 并 add。
#
# 【复杂度分析】
# 时间复杂度：最坏 O(n^2)（嵌套极深时每层扫描与切片累计）；空间复杂度：O(n)，递归栈与子串空间。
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
    def deserialize(self, s: str) -> NestedInteger:
        if not s or s == '[]':
            return NestedInteger()
        # 若不以 '[' 开头则为单个整数，直接转 int 构造对象
        if s[0] != '[':
            return NestedInteger(int(s))
        ans = NestedInteger()
        depth, j = 0, 1
        for i in range(1, len(s)):
            # 仅当括号深度为 0 时遇到 ',' 或外层末尾才切出一段子元素递归
            if depth == 0 and (s[i] == ',' or i == len(s) - 1):
                ans.add(self.deserialize(s[j:i]))
                j = i + 1
            # 遇到内层括号时增减 depth，跳过子列表内部的逗号
            elif s[i] == '[':
                depth += 1
            elif s[i] == ']':
                depth -= 1
        return ans
