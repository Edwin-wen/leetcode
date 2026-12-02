# ============================================================================
# 1609. 奇偶树 - 方法二：DFS
# 【算法思路】
# 先序遍历（根 -> 左 -> 右）访问同一深度的节点时，天然保持从左到右的顺序。
# 用哈希表 d 记录每一层 i 最近一次访问到的节点值 prev：递归到达节点时，按层号奇偶性校验当前节点值的奇偶性与严格单调性，校验通过后更新 d[i] = root.val 并继续递归左右子树。
# 【图示推演】
# 以 root = [1, 10, 4, 3, null, 7, 9] 为例（先序遍历）：
# dfs(1, 0): 偶层，1 > 0 且为奇 -> d[0] = 1
# dfs(10, 1): 奇层，10 < INF 且为偶 -> d[1] = 10
# dfs(3, 2): 偶层，3 > 0 且为奇 -> d[2] = 3；后续访问 4 更新 d[1]=4，访问 7, 9 依次校验并更新 d[2]
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅被递归访问一次。
# 空间复杂度：O(n)，哈希表与递归调用栈空间均不超过 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        def dfs(root, i):
            if root is None:
                return True
            even = i % 2 == 0
            # 获取第 i 层前驱值，首次到达时使用哨兵值
            prev = d.get(i, 0 if even else inf)
            # 偶数层校验奇数且严格递增
            if even and (root.val % 2 == 0 or prev >= root.val):
                return False
            # 奇数层校验偶数且严格递减
            if not even and (root.val % 2 == 1 or prev <= root.val):
                return False
            # 更新第 i 层最新访问的节点值
            d[i] = root.val
            return dfs(root.left, i + 1) and dfs(root.right, i + 1)

        d = {}
        return dfs(root, 0)
