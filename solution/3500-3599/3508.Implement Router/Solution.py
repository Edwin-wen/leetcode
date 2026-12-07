# ============================================================================
# 3508. 设计路由器 - 方法一：哈希表 + 队列 + 二分查找
# 【算法思路】
# 需要同时支持 O(1) 判重、O(1) FIFO 淘汰/转发以及 O(log n) 按目的地与时间区间统计，因此组合四种数据结构：哈希集合 vis 存三元组判重，双端队列 q 按到达顺序缓存数据包，哈希表 d[dest] 存该目的地所有到达包的时间戳（按题目保证单调递增），哈希表 idx[dest] 记录该目的地已被转发的包数量（逻辑左边界）。
# addPacket：先在 vis 中判重；若队列已达 memoryLimit 则先调用 forwardPacket 淘汰最旧包；再入队、记录 vis 并追加时间戳到 d[destination]。
# forwardPacket：弹出队首包，从 vis 移除并令 idx[d]++（无需从时间戳数组头部删除，避免 O(n) 移动）。getCount：在 d[destination] 从 idx[destination] 开始的未转发有序后缀上二分查找 [startTime, endTime] 的元素个数。
# 【图示推演】
# 假设 memoryLimit = 2：
#   addPacket(1, 10, 5)  -> q=[(1,10,5)], d[10]=[5], idx[10]=0
#   addPacket(2, 10, 8)  -> q=[(1,10,5),(2,10,8)], d[10]=[5,8], idx[10]=0
#   addPacket(3, 10, 12) -> 满容先淘汰 (1,10,5) -> idx[10]=1; 再入队 -> d[10]=[5,8,12]
#   getCount(10, 5, 12)  -> 仅在 d[10][1..] = [8,12] 上二分 -> 返回 2。
# 【复杂度分析】
# 时间复杂度：addPacket 与 forwardPacket 均为均摊 O(1)，getCount 为 O(log n)（n 为该目的地历史数据包数）。
# 空间复杂度：O(Q)，其中 Q 为 addPacket 的总调用次数。
# ============================================================================

class Router:

    def __init__(self, memoryLimit: int):
        self.lim = memoryLimit
        self.vis = set()
        self.q = deque()
        self.idx = defaultdict(int)
        self.d = defaultdict(list)

    def addPacket(self, source: int, destination: int, timestamp: int) -> bool:
        x = self.f(source, destination, timestamp)
        # 利用三元组集合 vis 判重
        if x in self.vis:
            return False
        self.vis.add(x)
        # 超出内存上限时先转发淘汰最旧包
        if len(self.q) >= self.lim:
            self.forwardPacket()
        self.q.append((source, destination, timestamp))
        self.d[destination].append(timestamp)
        return True

    def forwardPacket(self) -> list[int]:
        if not self.q:
            return []
        s, d, t = self.q.popleft()
        self.vis.remove(self.f(s, d, t))
        self.idx[d] += 1
        return [s, d, t]

    def f(self, a: int, b: int, c: int) -> tuple:
        return (a, b, c)

    def getCount(self, destination: int, startTime: int, endTime: int) -> int:
        ls = self.d[destination]
        k = self.idx[destination]
        # 在 d[destination] 的未转发后缀（起始下标 k）上用 bisect_left 统计区间数量
        i = bisect_left(ls, startTime, k)
        j = bisect_left(ls, endTime + 1, k)
        return j - i


# Your Router object will be instantiated and called as such:
# obj = Router(memoryLimit)
# param_1 = obj.addPacket(source,destination,timestamp)
# param_2 = obj.forwardPacket()
# param_3 = obj.getCount(destination,startTime,endTime)
