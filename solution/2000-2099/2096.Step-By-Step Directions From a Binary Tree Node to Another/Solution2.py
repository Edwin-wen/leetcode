# ============================================================================
# 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法二：根路径去除最长公共前缀
#
# 【算法思路】
# 1. 无需单独求 LCA：直接从根节点 root 出发，通过两次 DFS 分别得到 root 到 startValue 的方向串 pathToStart 和到 destValue 的方向串 pathToDest。
# 2. 两条路径从根出发共享一段最长公共前缀，公共前缀的终点恰好就是二者的最近公共祖先（LCA）。
# 3. 找到首个分叉位置 i 后，起点回到 LCA 需要 len(pathToStart) - i 个 'U'，再拼接 pathToDest 从下标 i 开始的后缀即可。
#
# 【图示推演】
# root = [5, 1, 2, 3, null, 6, 4], start = 3, dest = 6
#   root -> 3: pathToStart = 「LL」
#   root -> 6: pathToDest  = 「RL」
#   最长公共前缀长度 i = 0 (首字符 'L' != 'R')
#   结果 = 'U' * (2 - 0) + 「RL」[0:] = 「UURL」
#
# 【复杂度分析】
# 时间复杂度：O(n)，两次 DFS 遍历二叉树，线性扫描公共前缀。
# 空间复杂度：O(n)，递归栈与路径存储最坏 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def getDirections(
        self, root: Optional[TreeNode], startValue: int, destValue: int
    ) -> str:
        def dfs(node: Optional[TreeNode], x: int, path: list[str]):
            if node is None:
                return False
            if node.val == x:
                return True
            path.append("L")
            if dfs(node.left, x, path):
                return True
            # 左子树未命中时改为 'R' 探索右子树
            path[-1] = "R"
            if dfs(node.right, x, path):
                return True
            path.pop()
            return False

        path_to_start = []
        path_to_dest = []

        dfs(root, startValue, path_to_start)
        dfs(root, destValue, path_to_dest)
        i = 0
        # 跳过两条从根出发路径的最长公共前缀
        while (
            i < len(path_to_start)
            and i < len(path_to_dest)
            and path_to_start[i] == path_to_dest[i]
        ):
            i += 1
        # 拼接起点剩余步数个 'U' 与终点路径剩余后缀
        return "U" * (len(path_to_start) - i) + "".join(path_to_dest[i:])
