# ============================================================================
# 894. 所有可能的真二叉树 - 方法一：记忆化搜索
#
# 【题目描述】
# 给你一个整数 n ，请你找出所有可能含 n 个节点的 真二叉树 ，并以列表形式返回。答案中每棵树的每个节点都必须符合 Node.val == 0 。
#
# 答案的每个元素都是一棵真二叉树的根节点。你可以按 任意顺序 返回最终的真二叉树列表。
#
# 真二叉树 是一类二叉树，树中每个节点恰好有 0 或 2 个子节点。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：n = 7
# 输出：[[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,null,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
#
# 示例 2：
#
# 输入：n = 3
# 输出：[[0,0,0]]
#
# 提示：
#
# - 1 <= n <= 20
#
# 【算法思路】
# 真二叉树中每个结点要么有 0 个子结点，要么有 2 个子结点（总结点数必为奇数，偶数时构造结果为空列表）。
# 定义 dfs(n) 返回含 n 个结点的所有真二叉树根结点列表：当 n == 1 时直接返回仅含单根结点的列表。
# 当 n > 1 时，根结点占 1 个结点，枚举左子树结点数 i（0 到 n - 2），右子树结点数为 j = n - 1 - i，分别递归构造左右子树列表并进行笛卡尔积组合，同时用数组记忆化缓存中间结果。
#
# 【图示推演】
# 以 n = 5 为例（仅奇数子问题非空）：
# dfs(1) -> [单结点]
# dfs(3) -> 左=1, 右=1 -> 1 种：
#     0
#    ╱ ╲
#   0   0
# dfs(5) -> 两种合法拆分：(左=1, 右=3) 与 (左=3, 右=1)，各 1 * 1 = 1 种，共 2 种真二叉树。
#
# 【复杂度分析】
# 时间复杂度 O(2^n / sqrt(n))，空间复杂度 O(2^n / sqrt(n))，等价于对应卡特兰数级别的方案总数。
#
# 【语言实现说明】
# Python 版本借助 @cache 装饰器自动记忆化 dfs(n) 的结果列表。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def allPossibleFBT(self, n: int) -> list[Optional[TreeNode]]:
        # 使用 @cache 缓存不同结点数 n 对应的真二叉树列表
        @cache
        def dfs(n: int) -> list[Optional[TreeNode]]:
            # 递归基：单个结点直接返回 [TreeNode()]
            if n == 1:
                return [TreeNode()]
            ans = []
            # 枚举左子树结点数 i，右子树结点数为 n - 1 - i
            for i in range(n - 1):
                j = n - 1 - i
                # 组合所有左右子树方案构造当前根结点
                for left in dfs(i):
                    for right in dfs(j):
                        ans.append(TreeNode(0, left, right))
            return ans

        return dfs(n)
