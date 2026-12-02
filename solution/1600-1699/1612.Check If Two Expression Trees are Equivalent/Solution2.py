# ============================================================================
# 1612. 检查两棵二叉表达式树是否等价 - 方法二：递归（系数向量）
# 【算法思路】
# 为了同时支持进阶中的减法运算符 '-'，不能只统计无符号出现次数，而应递归计算每棵子树对应的 26 维字母系数向量。
# 叶节点返回对应字母系数为 1 的向量；遇到 '+' 时将左右子树系数向量相加，遇到 '-' 时将右子树系数向量取反后再相加，最后比较两棵树的根向量是否相等。
# 【图示推演】
# 以 root1 = a - (b - c) 为例：
# 子树 (b - c) -> 向量 {b: 1, c: -1}
# 根节点 a - (b - c) -> {a: 1} - {b: 1, c: -1} = {a: 1, b: -1, c: 1}
# 若 root2 得到的系数向量同为 {a: 1, b: -1, c: 1}，则两棵树等价
# 【复杂度分析】
# 时间复杂度：O(n * Σ)，其中 Σ = 26，每个节点合并长度为 26 的向量。
# 空间复杂度：O(n * Σ)，递归栈及每层创建的 26 维系数向量。
# ============================================================================

# Definition for a binary tree node.
# class Node(object):
#     def __init__(self, val=" ", left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def checkEquivalence(self, root1: 'Node', root2: 'Node') -> bool:
        def dfs(root):
            cnt = [0] * 26
            if root is None:
                return cnt
            if root.val in '+-':
                l, r = dfs(root.left), dfs(root.right)
                # 加号对应 +1，减号对应 -1
                k = 1 if root.val == '+' else -1
                for i in range(26):
                    # 合并左右子树 26 维字母系数向量
                    cnt[i] += l[i] + r[i] * k
            else:
                cnt[ord(root.val) - ord('a')] += 1
            return cnt

        # 直接比较两棵树返回的系数向量是否相等
        return dfs(root1) == dfs(root2)
