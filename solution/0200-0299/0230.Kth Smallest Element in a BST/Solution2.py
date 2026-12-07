# ============================================================================
# 230. 二叉搜索树中第 K 小的元素 - 方法二：预处理结点数
#
# 【题目描述】
# 给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 小的元素（k 从 1 开始计数）。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [3,1,4,null,2], k = 1
# 输出：1
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [5,3,6,2,4,null,null,1], k = 3
# 输出：3
#
# 提示：
#
# - 树中的节点数为 n 。
#
# - 1 <= k <= n <= 10^4
#
# - 0 <= Node.val <= 10^4
#
# 进阶：如果二叉搜索树经常被修改（插入/删除操作）并且你需要频繁地查找第 k 小的值，你将如何优化算法？
#
# 【算法思路】
# 若在静态 BST 上频繁查询不同的第 k 小元素，每次重新中序遍历会重复扫描左侧路径。为此可预先统计并缓存每个节点为根的子树节点总数 cnt[node]。
# 查询时从根下行：设左子树节点数为 v。若 v == k - 1，则当前节点正是第 k 小；若 v < k - 1，说明目标在右子树，跳过左子树和根（令 k -= v + 1）并转向右孩子；若 v > k - 1，则只需转向左孩子。
#
# 【图示推演】
# 以 root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例（括号内为子树大小 cnt）：
#           5(6)
#          ╱   ╲
#        3(4)   6(1)
#        ╱ ╲
#      2(2) 4(1)
#      ╱
#    1(1)
#   在 5 处: 左子树 3 的大小 v=4 > k-1(=2) => 往左走至 3
#   在 3 处: 左子树 2 的大小 v=2 == k-1(=2) => 直接返回 3。
#
# 【复杂度分析】
# 时间复杂度：预处理 O(n)，单次查询 O(H)，其中 H 为树高（频繁查询场景下优势显著）。
# 空间复杂度：O(n)，哈希表 cnt 需存储全树 n 个节点的子树规模。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class BST:
    def __init__(self, root):
        self.cnt = Counter()
        self.root = root
        self.count(root)

    def kthSmallest(self, k):
        node = self.root
        while node:
            # 左子树节点数恰等于 k-1 时，当前根节点即为第 k 小
            if self.cnt[node.left] == k - 1:
                return node.val
            if self.cnt[node.left] < k - 1:
                # 左子树与根节点合共占去 cnt[left]+1 个位置，转向右子树查找剩余名次
                k -= self.cnt[node.left] + 1
                node = node.right
            else:
                node = node.left
        return 0

    def count(self, root):
        if root is None:
            return 0
        # 递归后序计算并缓存每个节点作为根时的子树总节点数
        n = 1 + self.count(root.left) + self.count(root.right)
        self.cnt[root] = n
        return n


class Solution:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        bst = BST(root)
        return bst.kthSmallest(k)
