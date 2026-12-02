# ============================================================================
# 1214. 查找两棵二叉搜索树之和 - 方法一：中序遍历 + 双指针
# 【算法思路】
# 1. 二叉搜索树的中序遍历结果为严格递增序列：分别对 root1 与 root2 执行中序遍历，得到有序数组 nums[0] 与 nums[1]。
# 2. 使用相向双指针：i 从 nums[0] 最左端出发，j 从 nums[1] 最右端出发，根据两数之和与 target 的大小关系移动指针，相等则返回 true。
# 【图示推演】
# root1 中序: [1, 2, 4], root2 中序: [0, 1, 3], target = 5
# i=0(1), j=2(3): 1+3=4 < 5 -> i++
# i=1(2), j=2(3): 2+3=5 == 5 -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(m + n)，m、n 分别为两棵树的节点数；空间复杂度：O(m + n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def twoSumBSTs(
        self, root1: Optional[TreeNode], root2: Optional[TreeNode], target: int
    ) -> bool:
        def dfs(root: Optional[TreeNode], i: int):
            if root is None:
                return
            # 中序遍历两棵 BST 得到两个升序数组
            dfs(root.left, i)
            nums[i].append(root.val)
            dfs(root.right, i)

        nums = [[], []]
        dfs(root1, 0)
        dfs(root2, 1)
        # 双指针 i 从左向右、j 从右向左寻找和为 target 的数对
        i, j = 0, len(nums[1]) - 1
        while i < len(nums[0]) and ~j:
            x = nums[0][i] + nums[1][j]
            if x == target:
                return True
            # 和偏小则右移 i，偏大则左移 j
            if x < target:
                i += 1
            else:
                j -= 1
        return False
