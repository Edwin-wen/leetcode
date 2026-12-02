# ============================================================================
# 2641. 二叉树的堂兄弟节点 II - 方法一：两次 DFS
# 【算法思路】
# 一个节点的堂兄弟节点值之和等于「该节点所在层的全部节点值之和」减去「该节点与其亲兄弟节点的值之和」。
# 第一次 DFS 统计每一层的节点值总和 s[depth]；将根节点置 0 后，第二次 DFS 在父节点处计算左右子节点之和 sub，并将存在的子节点值更新为 s[depth + 1] - sub。
# 【图示推演】
# 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
#   第1次 DFS 统计层和: s[0]=5, s[1]=4+9=13, s[2]=1+10+7=18
#   第2次 DFS 替换值  : 根 5 → 0
#     父=5: 子和 sub=4+9=13 → 左4→13-13=0, 右9→13-13=0
#     父=4: 子和 sub=1+10=11 → 左1→18-11=7, 右10→18-11=7；父=9: 子和 sub=7 → 右7→18-7=11
# 【复杂度分析】
# 时间复杂度：O(n)，n 为二叉树节点数，两次 DFS 各访问每个节点一次。
# 空间复杂度：O(n)，层和数组 s 与递归栈最多占用 O(n) 空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def dfs1(root: Optional[TreeNode], depth: int):
            if root is None:
                return
            if len(s) <= depth:
                s.append(0)
            # 累加当前节点值到第 depth 层总和
            s[depth] += root.val
            dfs1(root.left, depth + 1)
            dfs1(root.right, depth + 1)

        def dfs2(root: Optional[TreeNode], depth: int):
            # 计算左右子节点之和作为亲兄弟和
            sub = (root.left.val if root.left else 0) + (
                root.right.val if root.right else 0
            )
            depth += 1
            if root.left:
                # 将左子节点替换为子层总和减去亲兄弟之和
                root.left.val = s[depth] - sub
                dfs2(root.left, depth)
            if root.right:
                root.right.val = s[depth] - sub
                dfs2(root.right, depth)

        s = []
        # 两次 DFS：先求层和，再自顶向下替换节点值
        dfs1(root, 0)
        root.val = 0
        dfs2(root, 0)
        return root
