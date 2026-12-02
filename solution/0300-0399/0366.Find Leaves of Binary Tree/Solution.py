# ============================================================================
# 366. 寻找二叉树的叶子节点 - 方法一：后序遍历求节点高度
#
# 【算法思路】
# 观察剥离过程：第 1 轮被移除的是叶子节点（到叶子的距离为 0）；
# 移除它们后，新的叶子节点正是那些左右子树高度最大值减 1 为 1 的节点；依此类推。
# 因此，一个节点在第几轮被剥离（从 0 开始计数），严格等于它作为根的子树高度 h = max(leftHeight, rightHeight)，其中空节点返回高度 0。
# 使用后序遍历递归计算每个节点的左右子树高度 l 和 r，得到 h = max(l, r)，
# 将当前节点值加入答案数组 ans[h] 中（必要时先扩充一层），并向父节点返回 h + 1。
#
# 【图示推演】
# 示例二叉树 root = [1, 2, 3, 4, 5]：
#         1 (h=max(2,1)=2) -> ans[2] = [1]
#        ╱ ╲
#     2(h=1) 3(h=0)       -> ans[1] = [2], ans[0] 含 3
#      ╱ ╲
#   4(h=0) 5(h=0)         -> ans[0] = [4, 5, 3]
#   最终输出：[[4, 5, 3], [2], [1]]。
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅访问一次；空间复杂度：O(n)，递归栈及结果列表所需空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findLeaves(self, root: Optional[TreeNode]) -> list[list[int]]:
        def dfs(root: Optional[TreeNode]) -> int:
            # 空节点返回 0，保证叶子的 h 为 0
            if root is None:
                return 0
            l, r = dfs(root.left), dfs(root.right)
            # 当前节点所在剥离层数 h = max(左高度, 右高度)
            h = max(l, r)
            # 若答案列表长度不足则新建当前层的空列表
            if len(ans) == h:
                ans.append([])
            # 将节点值放入第 h 层并向上返回 h + 1
            ans[h].append(root.val)
            return h + 1

        ans = []
        dfs(root)
        return ans
