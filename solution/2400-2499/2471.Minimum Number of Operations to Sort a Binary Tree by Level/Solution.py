# ============================================================================
# 2471. 逐层排序二叉树所需的最少操作数目 - 方法一：BFS + 离散化 + 置换环交换
# 【算法思路】
# 使用 BFS 按层遍历二叉树，收集每一层的节点值数组 t，各层之间的排序操作相互独立。
# 对于单层数组，将其排序并离散化映射到目标下标 0..m-1；随后遍历每个位置 i，若 t[i] != i 则不断将 t[i] 交换到其目标位置 t[t[i]]，每交换一次使至少一个元素归位，总交换次数即为该层最少操作数。
# 将所有层的最少交换次数累加即为答案。
# 【图示推演】
# 示例某层: t = [7, 6, 8, 5]
# 排序后:   [5, 6, 7, 8] -> 离散化映射: 5->0, 6->1, 7->2, 8->3
# 映射后 t = [2, 1, 3, 0]
# i=0: t[0]=2 != 0 -> swap(t[0], t[2]) -> [3, 1, 2, 0] (+1)
#      t[0]=3 != 0 -> swap(t[0], t[3]) -> [0, 1, 2, 3] (+1)
# 所有元素已归位，该层最少操作数为 2。
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为二叉树节点数，每层排序与离散化总耗时 O(n log n)，置换归位总耗时 O(n)。
# 空间复杂度：O(n)，BFS 队列与每层辅助数组及哈希表空间总计 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def minimumOperations(self, root: Optional[TreeNode]) -> int:
        def swap(arr, i, j):
            arr[i], arr[j] = arr[j], arr[i]

        def f(t):
            n = len(t)
            # 对层内元素排序并构建值到目标下标的映射
            m = {v: i for i, v in enumerate(sorted(t))}
            for i in range(n):
                t[i] = m[t[i]]
            ans = 0
            for i in range(n):
                # 元素未归位时与目标位置交换并累加操作数
                while t[i] != i:
                    swap(t, i, t[i])
                    ans += 1
            return ans

        q = deque([root])
        ans = 0
        while q:
            t = []
            for _ in range(len(q)):
                node = q.popleft()
                t.append(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            # 累加本层排序的最少交换次数
            ans += f(t)
        return ans
