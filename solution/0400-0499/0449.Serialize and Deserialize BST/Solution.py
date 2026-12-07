# ============================================================================
# 449. 序列化和反序列化二叉搜索树 - 方法一：先序遍历 + 值域边界重建
#
# 【题目描述】
# 序列化是将数据结构或对象转换为一系列位的过程，以便它可以存储在文件或内存缓冲区中，或通过网络连接链路传输，以便稍后在同一个或另一个计算机环境中重建。
#
# 设计一个算法来序列化和反序列化 二叉搜索树 。 对序列化/反序列化算法的工作方式没有限制。 您只需确保二叉搜索树可以序列化为字符串，并且可以将该字符串反序列化为最初的二叉搜索树。
#
# 编码的字符串应尽可能紧凑。
#
# 示例 1：
#
# 输入：root = [2,1,3]
# 输出：[2,1,3]
#
# 示例 2：
#
# 输入：root = []
# 输出：[]
#
# 提示：
#
# - 树中节点数范围是 [0, 10^4]
#
# - 0 <= Node.val <= 10^4
#
# - 题目数据 保证 输入的树是一棵二叉搜索树。
#
# 【算法思路】
# 二叉搜索树（BST）的中序遍历天然有序，因此仅需保存先序遍历序列即可唯一确定整棵树，无需像普通二叉树那样存储空节点标记。
# 序列化时按「根 -> 左 -> 右」先序遍历树，将节点值用空格拼接为紧凑字符串。
# 反序列化时按先序顺序维护游标 i 与当前允许的值域区间 [mi, mx]：若下一个数值落在区间内则创建根节点，并分别用 (mi, x) 与 (x, mx) 递归构造左右子树；越界则说明该子树为空，直接返回空指针且游标不前进。
#
# 【图示推演】
# 以 BST: 2(左1, 右3) 为例：
# 1) 序列化先序遍历: 「2 1 3」
# 2) 反序列化 dfs(-inf, +inf): 读 2 在区间内 -> 建根(2)
#    ├─ 左子树 dfs(-inf, 2): 读 1 在区间内 -> 建根(1)，其左右均越界返回 null
#    └─ 右子树 dfs(2, +inf): 读 3 在区间内 -> 建根(3)，遍历结束返回
#
# 【复杂度分析】
# 时间复杂度：O(n)，序列化和反序列化各访问每个节点一次。
# 空间复杂度：O(n)，用于存储序列化列表及递归调用栈（最坏 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class Codec:
    def serialize(self, root: Optional[TreeNode]) -> str:
        """Encodes a tree to a single string."""

        def dfs(root: Optional[TreeNode]):
            if root is None:
                return
            # 先序遍历收集节点数值，BST 结构可由先序加值域唯一恢复
            nums.append(root.val)
            dfs(root.left)
            dfs(root.right)

        nums = []
        dfs(root)
        return " ".join(map(str, nums))

    def deserialize(self, data: str) -> Optional[TreeNode]:
        """Decodes your encoded data to tree."""

        def dfs(mi: int, mx: int) -> Optional[TreeNode]:
            nonlocal i
            # 值域检查：越界或读完则说明当前空位无节点
            if i == len(nums) or not mi <= nums[i] <= mx:
                return None
            x = nums[i]
            root = TreeNode(x)
            i += 1
            # 以 x 为界分别递归重建左右子树
            root.left = dfs(mi, x)
            root.right = dfs(x, mx)
            return root

        nums = list(map(int, data.split()))
        i = 0
        return dfs(-inf, inf)


# Your Codec object will be instantiated and called as such:
# Your Codec object will be instantiated and called as such:
# ser = Codec()
# deser = Codec()
# tree = ser.serialize(root)
# ans = deser.deserialize(tree)
# return ans
