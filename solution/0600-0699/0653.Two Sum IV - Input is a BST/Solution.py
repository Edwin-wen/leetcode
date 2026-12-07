# ============================================================================
# 653. 两数之和 IV - 输入二叉搜索树 - 方法一：哈希表 + DFS
#
# 【题目描述】
# 给定一个二叉搜索树 root 和一个目标结果 k，如果二叉搜索树中存在两个元素且它们的和等于给定的目标结果，则返回 true。
#
# 示例 1：
#
# [图示见题面]
#
# 输入: root = [5,3,6,2,4,null,7], k = 9
# 输出: true
#
# 示例 2：
#
# [图示见题面]
#
# 输入: root = [5,3,6,2,4,null,7], k = 28
# 输出: false
#
# 提示:
#
# - 二叉树的节点个数的范围是 [1, 10^4].
#
# - -10^4 <= Node.val <= 10^4
#
# - 题目数据保证，输入的 root 是一棵 有效 的二叉搜索树
#
# - -10^5 <= k <= 10^5
#
# 【算法思路】
# 遍历整棵二叉树的同时判断是否存在两个不同节点之和等于目标值 k。
# 使用哈希集合 vis 记录已经访问过的节点值。在递归 DFS 过程中，对每个非空节点先查询补数 k - root.val 是否已存在于 vis 中：若存在，说明树中已有另一节点能与其凑成 k，直接返回 true；否则将当前节点值加入 vis，继续递归搜索左子树与右子树。
#
# 【图示推演】
# 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
# 1) 访问 5: 9-5=4 不在 vis -> vis={5}
# 2) 访问 3: 9-3=6 不在 vis -> vis={5, 3}
# 3) 访问 2: 9-2=7 不在 vis -> vis={5, 3, 2}
# 4) 访问 4: 9-4=5 命中 vis -> 直接返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点至多访问和查表一次。
# - 空间复杂度：O(n)，哈希集合与递归调用栈均最多占用 O(n) 空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findTarget(self, root: Optional[TreeNode], k: int) -> bool:
        def dfs(root):
            # 空节点返回 False 作为递归终点
            if root is None:
                return False
            # 先判断补数 k - root.val 是否已出现在 vis 中
            if k - root.val in vis:
                return True
            # 登记当前节点值后递归查找左右子树
            vis.add(root.val)
            return dfs(root.left) or dfs(root.right)

        vis = set()
        return dfs(root)
