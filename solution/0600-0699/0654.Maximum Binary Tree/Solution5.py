# ============================================================================
# 654. 最大二叉树 - 方法五：线段树 + 显式栈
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
# 结合方法二的线段树与方法四的显式栈：既用线段树把区间最大值查询加速到 O(log n)，又用显式栈取代函数递归，彻底避免深度退化链引起的栈溢出。
# 预处理数值到 1-based 下标的映射 d[val] 与线段树；显式栈初始放入 Frame(1, n, 0, nullptr)。每次弹出合法区间 [cur.l, cur.r]，调用 tree->query(1, cur.l, cur.r) 得到最大值 val 并建节点挂载到父节点，随后查出下标 i = d[val]，将右区间 [i+1, cur.r] 和左区间 [cur.l, i-1] 依次压栈。
#
# 【图示推演】
# 示例：nums = [3, 2, 1, 6, 0, 5]
# 栈初值：[Frame(1, 6, root)]
# 弹出 [1,6]: query -> val=6, i=d[6]=4 -> root=6，压入 [5,6] 与 [1,3]
# 弹出 [1,3]: query -> val=3, i=d[3]=1 -> 6.left=3，压入 [2,3] 与 [1,0](跳过)
# 持续出栈建树直至栈空
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，建树 O(n) 加 n 次 O(log n) 的线段树查询。
# - 空间复杂度：O(n)，线段树、位置映射数组与显式栈共占 O(n) 空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        d = {v: i for i, v in enumerate(nums, 1)}
        tree = SegmentTree(nums)
        root = None
        # 显式栈替代递归分治，初始压入全区间 [1, n]
        stk = [(1, len(nums), None, 0)]
        while stk:
            l, r, parent, side = stk.pop()
            if l > r:
                continue
            # 通过线段树 O(log n) 获取当前区间最大值 val
            val = tree.query(1, l, r)
            node = TreeNode(val)
            i = d[val]
            if parent is None:
                root = node
            elif side == 0:
                parent.left = node
            else:
                parent.right = node
            # 利用映射表 d[val] 找到切分点 i 并压入左右子区间
            stk.append((i + 1, r, node, 1))
            stk.append((l, i - 1, node, 0))
        return root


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
