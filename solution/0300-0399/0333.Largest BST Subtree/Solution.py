# ============================================================================
# 333. 最大二叉搜索子树 - 方法一：后序遍历（自底向上校验 BST）
#
# 【题目描述】
# 给定一个二叉树，找到其中最大的二叉搜索树（BST）子树，并返回该子树的大小。其中，最大指的是子树节点数最多的。
#
# 二叉搜索树（BST）中的所有节点都具备以下属性：
#
# -
#
# 左子树的值小于其父（根）节点的值。
#
# -
#
# 右子树的值大于其父（根）节点的值。
#
# 注意：子树必须包含其所有后代。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [10,5,15,1,8,null,7]
# 输出：3
# 解释：本例中最大的 BST 子树是高亮显示的子树。返回值是子树的大小，即 3 。
#
# 示例 2：
#
# 输入：root = [4,2,7,2,3,5,null,2,null,null,null,null,null,1]
# 输出：2
#
# 提示：
#
# - 树上节点数目的范围是 [0, 10^4]
#
# - -10^4 <= Node.val <= 10^4
#
# 进阶: 你能想出 O(n) 时间复杂度的解法吗？
#
# 【算法思路】
# 为避免自顶向下重复校验每棵子树是否为 BST，采用后序遍历自底向上收集信息。
# 递归函数 dfs(root) 返回三元组 (min_val, max_val, size)：分别表示以 root 为根的合法 BST 的最小值、最大值与节点总数。
# 空节点返回 (inf, -inf, 0)，保证叶子节点必然满足「左最大 < root.val < 右最小」。若当前节点满足 BST 条件，则合并左右规模更新全局答案并返回更新后的极值与规模；否则返回阻断哨兵 (-inf, inf, 0)，确保所有祖先节点均无法将其判定为合法 BST。
#
# 【图示推演】
# 以 root = [10, 5, 15, 1, 8, null, 7] 为例：
#   节点 1, 8: 均返回各自单节点 BST (1,1,1) 与 (8,8,1)
#   节点 5   : 1 < 5 < 8 成立 -> 返回 (1, 8, 3), ans 更新为 3
#   节点 15  : 右子 7 < 15 不成立 -> 返回阻断哨兵 (-inf, inf, 0)
#   节点 10  : 右子最小为 inf? 实际因 10 < inf 否（rmi=-inf）不成立 -> 最终返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅在后序遍历中访问一次。
# 空间复杂度：O(h)，h 为二叉树高度，最坏情况 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def largestBSTSubtree(self, root: Optional[TreeNode]) -> int:
        def dfs(root):
            # 空节点返回 (inf, -inf, 0) 以使单节点顺利通过大小比较
            if root is None:
                return inf, -inf, 0
            lmi, lmx, ln = dfs(root.left)
            rmi, rmx, rn = dfs(root.right)
            nonlocal ans
            # 左子树最大值严格小于当前值且当前值严格小于右子树最小值
            if lmx < root.val < rmi:
                ans = max(ans, ln + rn + 1)
                return min(lmi, root.val), max(rmx, root.val), ln + rn + 1
            # 非 BST 子树返回 (-inf, inf, 0) 阻止祖先合并
            return -inf, inf, 0

        ans = 0
        dfs(root)
        return ans
