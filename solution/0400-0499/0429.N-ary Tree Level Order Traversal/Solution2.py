# ============================================================================
# 429. N 叉树的层序遍历 - 方法二：深度优先搜索（DFS）
#
# 【题目描述】
# 给定一个 N 叉树，返回其节点值的层序遍历。（即从左到右，逐层遍历）。
#
# 树的序列化输入是用层序遍历，每组子节点都由 null 值分隔（参见示例）。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,null,3,2,4,null,5,6]
# 输出：[[1],[3,2,4],[5,6]]
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
# 输出：[[1],[2,3,4,5],[6,7,8,9,10],[11,12,13],[14]]
#
# 提示：
#
# - 树的高度不会超过 1000
#
# - 树的节点总数在 [0, 10^4] 之间
#
# 【算法思路】
# 递归函数 dfs(root, i) 携带当前节点所处的深度下标 i（根节点深度为 0）。
# 访问节点时若答案列表长度 <= i，说明尚未为第 i 层分配容器，先追加一个空列表；再将 root.val 放入 ans[i]。
# 由于同一层总是按照「从左到右」递归各子节点，因此每一层的节点值天然按从左到右的顺序填入 ans[i]。
#
# 【图示推演】
# 以 root = [1, null, 3, 2, 4, null, 5, 6] 为例：
#   dfs(1, 0) -> ans[0].add(1)
#     dfs(3, 1) -> ans[1].add(3)
#       dfs(5, 2) -> ans[2].add(5);  dfs(6, 2) -> ans[2].add(6)
#     dfs(2, 1) -> ans[1].add(2);  dfs(4, 1) -> ans[1].add(4)
#   最终 ans = [[1], [3, 2, 4], [5, 6]]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点恰好被递归访问一次。
# 空间复杂度：O(n)，最坏情况树退化为链，递归栈深度为 O(n)。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class Solution:
    def levelOrder(self, root: 'Node') -> list[list[int]]:
        def dfs(root, i):
            if root is None:
                return
            # 首次抵达第 i 层时在 ans 末尾创建新层列表
            if len(ans) <= i:
                ans.append([])
            # 追加当前节点值到第 i 层
            ans[i].append(root.val)
            for child in root.children:
                # 按从左到右顺序递归子节点并把深度加 1
                dfs(child, i + 1)

        ans = []
        dfs(root, 0)
        return ans
