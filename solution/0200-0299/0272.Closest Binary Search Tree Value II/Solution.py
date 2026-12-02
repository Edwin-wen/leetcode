# ============================================================================
# 272. 最接近的二叉搜索树值 II - 方法一：中序遍历 + 滑动窗口队列剪枝
#
# 【算法思路】
# 二叉搜索树的中序遍历结果是一个严格升序的序列，因此与目标值 target 最接近的 k 个值在升序序列中必定构成一段长度为 k 的连续窗口。
# 在中序遍历过程中维护一个容量上限为 k 的队列 q：若队列元素不足 k 个，直接将当前节点值入队；若已满 k 个，比较新节点与队头（窗口最左侧、也是目前窗口内距离左侧最远的元素）到 target 的距离。
# 若新节点更近，则弹出队头并入队当前节点（窗口右滑一格）；若新节点距离 >= 队头距离，说明窗口已跨过最佳位置，后续中序值只会更大更远，直接剪枝 return。
#
# 【图示推演】
# 以 root = [4, 2, 5, 1, 3]（中序序列 [1, 2, 3, 4, 5]）, target = 3.714, k = 2 为例：
#   访问 1: q=[1] (不足 2)
#   访问 2: q=[1, 2] (满 2)
#   访问 3: |3-3.714|=0.714 < |1-3.714|=2.714 -> 弹 1 进 3 -> q=[2, 3]
#   访问 4: |4-3.714|=0.286 < |2-3.714|=1.714 -> 弹 2 进 4 -> q=[3, 4]
#   访问 5: |5-3.714|=1.286 >= |3-3.714|=0.714 -> 右侧只会更远，剪枝返回！
# 最终返回 [3, 4]
#
# 【复杂度分析】
# 时间复杂度：O(n)，最坏情况下中序遍历整棵树，每个节点入队出队至多一次。
# 空间复杂度：O(n)，递归栈空间 O(h) 与队列存储 O(k)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def closestKValues(self, root: TreeNode, target: float, k: int) -> list[int]:
        def dfs(root):
            if root is None:
                return
            # 中序递归产生有序节点序列
            dfs(root.left)
            if len(q) < k:
                q.append(root.val)
            else:
                # 若当前值不再更接近 target，右侧数值只会更大更远，直接剪枝返回
                if abs(root.val - target) >= abs(q[0] - target):
                    return
                # 窗口满时淘汰队头并追加当前值
                q.popleft()
                q.append(root.val)
            dfs(root.right)

        q = deque()
        dfs(root)
        return list(q)
