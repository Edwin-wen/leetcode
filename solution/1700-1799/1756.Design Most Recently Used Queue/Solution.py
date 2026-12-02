# ============================================================================
# 1756. 设计最近使用（MRU）队列 - 方法一：模拟
#
# 【算法思路】
# 直接使用数组维护当前队列中的所有元素，初始为 [1, 2, ..., n]。
# 每次调用 fetch(k) 时，取出下标 k - 1 处的元素，将其从原位置删除并追加到数组末尾。
#
# 【图示推演】
# 以 n = 4 为例，初始 q = [1, 2, 3, 4]：
#   fetch(2) -> 取出 q[1]=2，删除并追加到末尾 -> q = [1, 3, 4, 2]
#   fetch(3) -> 取出 q[2]=4，删除并追加到末尾 -> q = [1, 3, 2, 4]
#   fetch(1) -> 取出 q[0]=1，删除并追加到末尾 -> q = [3, 2, 4, 1]
#
# 【复杂度分析】
# 时间复杂度：初始化 O(n)，单次 fetch 操作 O(n)。
# 空间复杂度：O(n)，用于存储队列元素。
# ============================================================================

class MRUQueue:
    def __init__(self, n: int):
        self.q = list(range(1, n + 1))

    def fetch(self, k: int) -> int:
        # 获取当前第 k 个元素（1-based 转 0-based）
        ans = self.q[k - 1]
        # 从原位置删除该元素并追加到队尾
        self.q[k - 1 : k] = []
        self.q.append(ans)
        return ans


# Your MRUQueue object will be instantiated and called as such:
# obj = MRUQueue(n)
# param_1 = obj.fetch(k)
