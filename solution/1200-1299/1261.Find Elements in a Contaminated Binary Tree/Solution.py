# ============================================================================
# 1261. 在受污染的二叉树中查找元素 - 方法一：DFS + 哈希表
#
# 【算法思路】
# 二叉树节点值满足固定递推规则：根节点为 0，任意值为 x 的节点其左子节点为 2 * x + 1，右子节点为 2 * x + 2。
# 在构造函数中将 root->val 置为 0 后执行一次 DFS，自顶向下还原每个节点的真实值，并同步将所有节点值存入哈希集合 s。
# 调用 find(target) 时直接查询 target 是否在哈希集合 s 中即可，单次查询达到 O(1)。
#
# 【图示推演】
# 受污染树: [-1, null, -1]
# DFS 还原: root = 0 -> right = 2*0+2 = 2 -> 集合 s = {0, 2}
# find(1) -> false; find(2) -> true
#
# 【复杂度分析】
# 时间复杂度：初始化 O(n)，单次 find 查询 O(1)，其中 n 为二叉树节点数。
# 空间复杂度：O(n)，用于存储所有节点值的哈希集合与 DFS 递归栈。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class FindElements:

    def __init__(self, root: Optional[TreeNode]):
        def dfs(root: Optional[TreeNode]):
            # 将当前已还原的节点值加入哈希集合 self.s
            self.s.add(root.val)
            if root.left:
                # 按规则 2*val+1 和 2*val+2 还原左右子节点并递归
                root.left.val = root.val * 2 + 1
                dfs(root.left)
            if root.right:
                root.right.val = root.val * 2 + 2
                dfs(root.right)

        root.val = 0
        self.s = set()
        dfs(root)

    def find(self, target: int) -> bool:
        # O(1) 判断目标值是否存在于集合中
        return target in self.s


# Your FindElements object will be instantiated and called as such:
# obj = FindElements(root)
# param_1 = obj.find(target)
