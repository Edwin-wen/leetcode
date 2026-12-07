# ============================================================================
# 987. 二叉树的垂序遍历 - 方法二：BFS + 排序
# 【题目描述】
# 给你二叉树的根结点 root ，请你设计算法计算二叉树的 垂序遍历 序列。
#
# 对位于 (row, col) 的每个结点而言，其左右子结点分别位于 (row + 1, col - 1) 和 (row + 1, col + 1) 。树的根结点位于 (0, 0) 。
#
# 二叉树的 垂序遍历 从最左边的列开始直到最右边的列结束，按列索引每一列上的所有结点，形成一个按出现位置从上到下排序的有序列表。如果同行同列上有多个结点，则按结点的值从小到大进行排序。
#
# 返回二叉树的 垂序遍历 序列。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [3,9,20,null,null,15,7]
# 输出：[[9],[3,15],[20],[7]]
# 解释：
# 列 -1 ：只有结点 9 在此列中。
# 列 0 ：只有结点 3 和 15 在此列中，按从上到下顺序。
# 列 1 ：只有结点 20 在此列中。
# 列 2 ：只有结点 7 在此列中。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,5,6,7]
# 输出：[[4],[2],[1,5,6],[3],[7]]
# 解释：
# 列 -2 ：只有结点 4 在此列中。
# 列 -1 ：只有结点 2 在此列中。
# 列 0 ：结点 1 、5 和 6 都在此列中。
# 1 在上面，所以它出现在前面。
# 5 和 6 位置都是 (2, 0) ，所以按值从小到大排序，5 在 6 的前面。
# 列 1 ：只有结点 3 在此列中。
# 列 2 ：只有结点 7 在此列中。
#
# 示例 3：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,6,5,7]
# 输出：[[4],[2],[1,5,6],[3],[7]]
# 解释：
# 这个示例实际上与示例 2 完全相同，只是结点 5 和 6 在树中的位置发生了交换。
# 因为 5 和 6 的位置仍然相同，所以答案保持不变，仍然按值从小到大排序。
#
# 提示：
#
# - 树中结点数目总数在范围 [1, 1000] 内
#
# - 0 <= Node.val <= 1000
#
# 【算法思路】
# 使用广度优先搜索遍历二叉树，同时用双端队列 columnsValues 动态维护从最左列 leftmostCol 到最右列 rightmostCol 的各列节点列表。
# 每当遇到新列时在双端队列头部或尾部扩展空桶，通过下标 col - leftmostCol 实现 O(1) 定位并存入 (row, val)；遍历结束后对每列按 (row, val) 排序并提取节点值。
# 【图示推演】
# 示例：root = [3, 9, 20, null, null, 15, 7]
#   BFS 入队：(3,0,0) -> (9,1,-1) 左扩桶, (20,1,1) 右扩桶 -> (15,2,0), (7,2,2) 右扩桶
#   各列桶 (row,val)：col=-1:[(1,9)], col=0:[(0,3),(2,15)], col=1:[(1,20)], col=2:[(2,7)]
#   每列排序并提取值：[[9], [3, 15], [20], [7]]
# 【复杂度分析】
# 时间复杂度：O(n log n)，最坏情况下所有节点集中在少数列中排序耗时 O(n log n)。空间复杂度：O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def verticalTraversal(self, root: Optional[TreeNode]) -> list[list[int]]:
        # Format: (tree node, row, column).
        queue: deque[tuple[TreeNode, int, int]] = deque([(root, 0, 0)])

        # Deque append left speeds up indexing.
        # Each tuple format: (row, value).
        columns_values: deque[list[tuple[int, int]]] = deque([[]])

        leftmost_col, rightmost_col = 0, 0

        while queue:
            node, row, column = queue.popleft()

            # 遇到更左的新列，在双端队列左侧插入空桶
            if column < leftmost_col:
                leftmost_col = column
                columns_values.appendleft([])

            # 遇到更右的新列，在双端队列右侧插入空桶
            if column > rightmost_col:
                rightmost_col = column
                columns_values.append([])

            # 通过偏移量 column - leftmost_col 写入对应列
            columns_values[column - leftmost_col].append((row, node.val))

            if node.left:
                queue.append((node.left, row + 1, column - 1))
            if node.right:
                queue.append((node.right, row + 1, column + 1))

        vertical_traversal: list[list[int]] = []

        for column_values in columns_values:
            vertical_traversal.append([])

            # 对每列内的 (row, val) 排序并提取节点值
            column_values.sort()
            for _, value in column_values:
                vertical_traversal[-1].append(value)

        return vertical_traversal
