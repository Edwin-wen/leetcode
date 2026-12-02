# ============================================================================
# 2102. 序列顺序查询 - 方法二：对顶堆（双优先队列）
#
# 【算法思路】
# 1. 由于 get 查询的名次严格从 1 开始逐次递增 1，可用对顶堆将景点分为两部分：good 堆存前 k 好的景点（堆顶为其中最差者，即第 k 好），bad 堆存其余较差景点（堆顶为其中最好者）。
# 2. add(name, score) 时：先将新景点压入 good 堆，再将 good 堆顶（最差者）弹出转入 bad 堆，保持 good 堆大小不变且所有元素优于 bad 堆。
# 3. get() 时：将 bad 堆顶（剩余最好者）弹出压入 good 堆，此时 good 堆大小加 1，其堆顶恰好为当前第 i 好的景点。
#
# 【图示推演】
# 初始: good=[], bad=[]
# add(「bradford」,2): good->bad => good=[], bad=[(2,bradford)]
# add(「branford」,3): good->bad => good=[], bad=[(3,branford),(2,bradford)]
# get(): bad 顶 (3,branford) 移入 good => good 顶 「branford」
# add(「alps」,2): 先入 good 再把最差 (2,alps) 移入 bad
# get(): bad 顶 (2,alps) 移入 good => good 顶 「alps」
#
# 【复杂度分析】
# 时间复杂度：单次 add 与 get 均为 O(log n)，其中 n 为已添加景点数。
# 空间复杂度：O(n)，两个优先队列共存储 n 个景点。
# ============================================================================

class Node:
    def __init__(self, s: str):
        self.s = s

    # 自定义 Node 反转字符串比较方向，使 good 小根堆在同分时将字典序大者置于堆顶
    def __lt__(self, other):
        return self.s > other.s


class SORTracker:

    def __init__(self):
        self.good = []
        self.bad = []

    def add(self, name: str, score: int) -> None:
        # 先压入 good 再弹出最差者放入 bad，维持对顶堆分界
        score, node = heappushpop(self.good, (score, Node(name)))
        heappush(self.bad, (-score, node.s))

    def get(self) -> str:
        # 从 bad 弹出当前最好者加入 good，good 堆顶即为本次查询结果
        score, name = heappop(self.bad)
        heappush(self.good, (-score, Node(name)))
        return self.good[0][1].s


# Your SORTracker object will be instantiated and called as such:
# obj = SORTracker()
# obj.add(name,score)
# param_2 = obj.get()
