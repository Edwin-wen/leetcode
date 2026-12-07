# ============================================================================
# 314. 二叉树的垂直遍历 - 方法二：BFS 层序遍历（按列分桶）
#
# 【题目描述】
# 给你一个二叉树的根结点，返回其结点按 垂直方向（从上到下，逐列）遍历的结果。
#
# 如果两个结点在同一行和列，那么顺序则为 从左到右。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [3,9,20,null,null,15,7]
# 输出：[[9],[3,15],[20],[7]]
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [3,9,8,4,0,1,7]
# 输出：[[4],[9],[3,0,1],[8],[7]]
#
# 示例 3：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,10,9,11,null,5,null,null,null,null,null,null,null,6]
# 输出：[[4],[2,5],[1,10,9,6],[3],[11]]
#
# 提示：
#
# - 树中结点的数目在范围 [0, 100] 内
#
# - -100 <= Node.val <= 100
#
# 【算法思路】
# 相比方法一需要在同列内部按深度再次排序，广度优先搜索（BFS）本身就是严格按照深度从上到下、同层从左到右依次出队的。
# 在队列中保存 (node, offset) 二元组，根节点以 (root, 0) 入队。出队时直接将 node.val 追加到映射 d[offset] 末尾，再把左孩子 (left, offset - 1) 和右孩子 (right, offset + 1) 入队。
# 遍历结束后，各列桶内的元素顺序已天然符合要求，只需按列号 offset 从小到大输出即可。
#
# 【图示推演】
# 示例：root = [3, 9, 20, null, null, 15, 7]
# 层 0: 出队 (3, 0)   -> d[0]=[3]
# 层 1: 出队 (9, -1), (20, 1) -> d[-1]=[9], d[1]=[20]
# 层 2: 出队 (15, 0), (7, 2)  -> d[0]=[3,15], d[2]=[7]
# 按列号有序输出：[[9], [3,15], [20], [7]]
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)（TreeMap╱std::map 或对列键排序；若记录 min╱max 列范围改用数组索引可至 O(n)）。
# - 空间复杂度：O(n)，队列与列映射表存储全部 n 个节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def verticalOrder(self, root: Optional[TreeNode]) -> list[list[int]]:
        if root is None:
            return []
        q = deque([(root, 0)])
        d = defaultdict(list)
        while q:
            for _ in range(len(q)):
                root, offset = q.popleft()
                # 按层序遍历顺序将节点值直接追加到对应列偏移桶中
                d[offset].append(root.val)
                if root.left:
                    # 左子节点偏移减 1、右子节点偏移加 1 入队
                    q.append((root.left, offset - 1))
                if root.right:
                    q.append((root.right, offset + 1))
        # 对列偏移排序后依次输出各列列表
        return [v for _, v in sorted(d.items())]
