# ============================================================================
# 655. 输出二叉树 - 方法二：两次 BFS（层序求高 + 层序填表）
#
# 【算法思路】
# 把方法一中的两次递归 DFS 改写为两次迭代层序 BFS：
# 第一次 BFS 按层遍历二叉树，每完整扩展一层就将高度 h 加 1（初始 h = -1，遍历完根所在层后变为 0），从而求出树高 h 并创建 (h + 1) x (2^(h + 1) - 1) 的结果矩阵。
# 第二次 BFS 在队列中维护三元组 (node, r, c)，初始将 (root, 0, (n - 1) / 2) 入队；每次出队填写矩阵位置 [r][c]，再把非空左右子节点按列偏移量 2^(h - r - 1) 推入队列。
#
# 【图示推演】
# 示例：root = [1, 2]，首次 BFS 经历 2 层 -> h = 1 -> m = 2, n = 3
# 二次 BFS 初始队列：[(1, r=0, c=1)]
# 出队 (1, 0, 1): 填 ans[0][1]='1'，偏移 2^(1-0-1)=1，左子入队 (2, 1, 0)
# 出队 (2, 1, 0): 填 ans[1][0]='2'，得到 [['','1',''], ['2','','']]
#
# 【复杂度分析】
# - 时间复杂度：O(h * 2^h)，受限于输出矩阵的总单元格数量。
# - 空间复杂度：O(2^h)（树节点队列宽度上界；不计返回矩阵时，队列最多容纳一层的节点）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def printTree(self, root: Optional[TreeNode]) -> list[list[str]]:
        # 第一次 BFS 按层推进统计二叉树的高度 h
        def height(root):
            q = deque([root])
            h = -1
            while q:
                h += 1
                for _ in range(len(q)):
                    root = q.popleft()
                    if root.left:
                        q.append(root.left)
                    if root.right:
                        q.append(root.right)
            return h

        h = height(root)
        m, n = h + 1, 2 ** (h + 1) - 1
        ans = [[""] * n for _ in range(m)]
        # 第二次 BFS 携带坐标 (r, c) 出队并填充结果矩阵
        q = deque([(root, 0, (n - 1) // 2)])
        while q:
            node, r, c = q.popleft()
            ans[r][c] = str(node.val)
            # 将非空左右子节点按偏移列推入队列
            if node.left:
                q.append((node.left, r + 1, c - 2 ** (h - r - 1)))
            if node.right:
                q.append((node.right, r + 1, c + 2 ** (h - r - 1)))
        return ans
