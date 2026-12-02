# ============================================================================
# 108. 将有序数组转换为二叉搜索树 - 方法一：二分中点 + 分治递归
#
# 【算法思路】
# 严格递增的有序数组等价于二叉搜索树（BST）的中序遍历序列。
# 为保证构造出的 BST 高度平衡（任意节点左右子树高度差不超过 1），每次取当前区间 [l, r] 的中点下标 mid = (l + r) >> 1 作为根节点：
# 1. 若 l > r，当前区间为空，返回空节点；
# 2. 以 nums[mid] 创建根节点，左区间 [l, mid - 1] 与右区间 [mid + 1, r] 的元素数量至多相差 1；
# 3. 分别递归构造左子树与右子树并挂接到根节点上。
#
# 【图示推演】
# 以 nums = [-10, -3, 0, 5, 9]（索引 0..4）为例：
#   区间 [0, 4]：mid = 2 (val=0)  -> 根为 0
#     ├── 左 [0, 1]：mid = 0 (val=-10)，左空，右 [1, 1] -> -3
#     └── 右 [3, 4]：mid = 3 (val=5)，  左空，右 [4, 4] -> 9
# 最终平衡 BST：0(-10(null, -3), 5(null, 9))
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个数组元素仅被访问一次用来创建节点；空间复杂度：O(log n)，递归树高度严格为 O(log n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def sortedArrayToBST(self, nums: list[int]) -> Optional[TreeNode]:
        def dfs(l: int, r: int) -> Optional[TreeNode]:
            # 左下标大于右下标说明区间为空
            if l > r:
                return None
            # 取中点并分治递归构造左右平衡子树
            mid = (l + r) >> 1
            return TreeNode(nums[mid], dfs(l, mid - 1), dfs(mid + 1, r))

        return dfs(0, len(nums) - 1)
