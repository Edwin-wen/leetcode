# ============================================================================
# 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法四：显式栈对齐根路径
#
# 【算法思路】
# 1. 结合方法二与方法三的优点：省去单独求 LCA 的步骤，同时用显式栈替代递归 DFS，彻底避免退化链树导致的栈溢出。
# 2. 用三态显式栈（state 0 探左、state 1 改右、state 2 回溯）从 root 分别求出到 startValue 与 destValue 的方向串 pathToStart 和 pathToDest。
# 3. 跳过二者的最长公共前缀 i，返回 len(pathToStart) - i 个 'U' 拼接 pathToDest[i:]。
#
# 【图示推演】
# 显式栈从 root 分别求出:
#   pathToStart = 「...」 (root -> start)
#   pathToDest  = 「...」 (root -> dest)
# 跳过相同前缀 [0..i-1] (即 root -> LCA)
# 拼接: 'U' * (len(pathToStart) - i) + pathToDest[i:]
#
# 【复杂度分析】
# 时间复杂度：O(n)，两次显式栈遍历及一次线性前缀比较。
# 空间复杂度：O(n)，显式栈与路径数组最坏占用 O(n) 空间。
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
        def dfs(start: Optional[TreeNode], x: int, path: list[str]) -> bool:
            stk = [(start, 0)]
            while stk:
                node, state = stk.pop()
                if state == 0:
                    if node is None:
                        continue
                    if node.val == x:
                        return True
                    # 显式栈 state=0 先向左探索，避免深链递归栈溢出
                    path.append('L')
                    stk.append((node, 1))
                    stk.append((node.left, 0))
                elif state == 1:
                    # state=1 表示左子树失败，改末尾为 'R' 探索右子树
                    path[-1] = 'R'
                    stk.append((node, 2))
                    stk.append((node.right, 0))
                else:
                    path.pop()
            return False

        path_to_start: list[str] = []
        path_to_dest: list[str] = []
        dfs(root, startValue, path_to_start)
        dfs(root, destValue, path_to_dest)
        i = 0
        # 跳过两条根路径的最长公共前缀，直接拼接结果
        while (
            i < len(path_to_start)
            and i < len(path_to_dest)
            and path_to_start[i] == path_to_dest[i]
        ):
            i += 1
        return 'U' * (len(path_to_start) - i) + ''.join(path_to_dest[i:])
