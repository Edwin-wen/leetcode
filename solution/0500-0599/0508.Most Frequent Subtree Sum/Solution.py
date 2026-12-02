# ============================================================================
# 508. 出现次数最多的子树元素和 - 方法一：哈希表 + 后序 DFS
#
# 【算法思路】
# 每个节点的子树元素和等于左子树和 + 右子树和 + 当前节点值，天然适合自底向上的后序遍历。
# 在递归回溯算出每棵子树和 s 后，立即在哈希表 cnt 中累加坡频次并实时维护最大频次 mx；整棵树遍历完毕后，收集 cnt 中出现次数等于 mx 的全部元素和。
#
# 【图示推演】
# 以 root = [5, 2, -3] 为例：
# 叶节点 2 -> 子树和 2 (cnt[2]=1)
# 叶节点 -3 -> 子树和 -3 (cnt[-3]=1)
# 根节点 5 -> 子树和 5 + 2 + (-3) = 4 (cnt[4]=1) -> 最大频次 mx=1，返回 [2, -3, 4]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> list[int]:
        def dfs(root: Optional[TreeNode]) -> int:
            if root is None:
                return 0
            l, r = dfs(root.left), dfs(root.right)
            # 后序合并左右子树之和及当前节点值
            s = l + r + root.val
            # 累加当前子树和在哈希计数器中的频次
            cnt[s] += 1
            return s

        cnt = Counter()
        dfs(root)
        mx = max(cnt.values())
        # 返回频次等于最大值的所有子树元素和
        return [k for k, v in cnt.items() if v == mx]
