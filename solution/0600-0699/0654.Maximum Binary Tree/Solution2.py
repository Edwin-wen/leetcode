# ============================================================================
# 654. 最大二叉树 - 方法二：线段树优化区间最大值查询
#
# 【题目描述】
# 给定一个不重复的整数数组 nums 。 最大二叉树 可以用下面的算法从 nums 递归地构建:
#
# - 创建一个根节点，其值为 nums 中的最大值。
#
# - 递归地在最大值 左边 的 子数组前缀上 构建左子树。
#
# - 递归地在最大值 右边 的 子数组后缀上 构建右子树。
#
# 返回 nums 构建的 最大二叉树 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：nums = [3,2,1,6,0,5]
# 输出：[6,3,5,null,2,0,null,null,1]
# 解释：递归调用如下所示：
# - [3,2,1,6,0,5] 中的最大值是 6 ，左边部分是 [3,2,1] ，右边部分是 [0,5] 。
# - [3,2,1] 中的最大值是 3 ，左边部分是 [] ，右边部分是 [2,1] 。
# - 空数组，无子节点。
# - [2,1] 中的最大值是 2 ，左边部分是 [] ，右边部分是 [1] 。
# - 空数组，无子节点。
# - 只有一个元素，所以子节点是一个值为 1 的节点。
# - [0,5] 中的最大值是 5 ，左边部分是 [0] ，右边部分是 [] 。
# - 只有一个元素，所以子节点是一个值为 0 的节点。
# - 空数组，无子节点。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：nums = [3,2,1]
# 输出：[3,null,2,null,1]
#
# 提示：
#
# - 1 <= nums.length <= 1000
#
# - 0 <= nums[i] <= 1000
#
# - nums 中的所有整数 互不相同
#
# 【算法思路】
# 方法一的性能瓶颈在于每次都要 O(n) 扫描区间找最大值。因为数组 nums 静态不变且元素互不相同，先预处理映射 d[val] = index + 1 记录每个数值对应的 1-based 下标，并构建一棵维护区间最大值的线段树。
# 递归建树 dfs(l, r) 时，在 O(log n) 时间内向线段树查询 [l, r] 内的最大值 val，随后通过 d[val] 立即定位切分下标 i，再递归建左区间 [l, i - 1] 与右区间 [i + 1, r]。
#
# 【图示推演】
# 示例：nums = [3, 2, 1, 6, 0, 5]，建立位置映射 d[6]=4, d[3]=1, d[5]=6...
# dfs(1, 6): 线段树查询最大值 6 -> i=d[6]=4 -> 根 6
#   ├─ dfs(1, 3): 线段树查询最大值 3 -> i=1 -> 根 3 -> dfs(2, 3)...
#   └─ dfs(5, 6): 线段树查询最大值 5 -> i=6 -> 根 5 -> dfs(5, 5)...
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，线段树建树耗时 O(n)，共进行 n 次区间最大值查询，每次 O(log n)。
# - 空间复杂度：O(n)，线段树节点数组（4n 规模）、位置映射与递归栈空间均为 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        def dfs(l, r):
            if l > r:
                return None
            # 通过线段树在 O(log n) 内求得区间 [l, r] 的最大值
            val = tree.query(1, l, r)
            root = TreeNode(val)
            root.left = dfs(l, d[val] - 1)
            root.right = dfs(d[val] + 1, r)
            return root

        # 建立数值到 1-based 下标的字典映射 d
        d = {v: i for i, v in enumerate(nums, 1)}
        tree = SegmentTree(nums)
        return dfs(1, len(nums))


class Node:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTree:
    def __init__(self, nums):
        self.nums = nums
        n = len(nums)
        self.tr = [Node() for _ in range(n << 2)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l, self.tr[u].r = l, r
        if l == r:
            self.tr[u].v = self.nums[l - 1]
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    # 线段树区间最大值查询，合并左右半区查询结果
    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v = max(v, self.query(u << 1, l, r))
        if r > mid:
            v = max(v, self.query(u << 1 | 1, l, r))
        return v

    def pushup(self, u):
        self.tr[u].v = max(self.tr[u << 1].v, self.tr[u << 1 | 1].v)
