# ============================================================================
# 3815. 设计拍卖系统 - 方法一：哈希表 + 有序集合
# 【算法思路】
# 为支持对数时间增删改查以及按「金额最大、并列取 userId 最大」查询最高出价者，同时维护两张哈希表。
# items[itemId] 存储有序集合，元素为 (bidAmount, userId) 按升序排列，因此集合末尾元素即为当前最高出价者。
# users[userId][itemId] 记录用户对该商品的当前出价金额，用于在更新或删除时 O(1) 定位旧出价并从有序集合中 O(log m) 移除。
# 【图示推演】
# 操作序列：addBid(1, 10, 50) -> addBid(2, 10, 50) -> getHighestBidder(10) -> updateBid(1, 10, 80)
#   addBid(1,10,50): items[10]={(50,1)}, users[1][10]=50
#   addBid(2,10,50): items[10]={(50,1),(50,2)}, users[2][10]=50
#   getHighestBidder(10): 取 items[10] 末元 (50,2) -> 返回 2
#   updateBid(1,10,80): 查旧价 50，删 (50,1) 插 (80,1) -> items[10]={(50,2),(80,1)}
# 【复杂度分析】
# 时间复杂度：addBid / updateBid / removeBid 为 O(log m)，getHighestBidder 为 O(1) 或 O(log m)，其中 m 为当前有效出价数；空间复杂度：O(m)。
# ============================================================================

class AuctionSystem:

    def __init__(self):
        self.items = defaultdict(SortedList)
        self.users = {}

    def addBid(self, userId: int, itemId: int, bidAmount: int) -> None:
        if userId not in self.users:
            self.users[userId] = {}
        # 若用户此前已对该商品出价，先移除旧出价
        if itemId in self.users[userId]:
            self.removeBid(userId, itemId)
        self.users[userId][itemId] = bidAmount
        self.items[itemId].add((bidAmount, userId))

    def updateBid(self, userId: int, itemId: int, newAmount: int) -> None:
        oldAmount = self.users[userId][itemId]
        self.items[itemId].remove((oldAmount, userId))
        self.items[itemId].add((newAmount, userId))
        # 用旧金额定位并移除旧二元组，再插入更新后的出价
        self.users[userId][itemId] = newAmount

    def removeBid(self, userId: int, itemId: int) -> None:
        oldAmount = self.users[userId][itemId]
        # 从商品有序列表与用户字典中同步删除该出价
        self.items[itemId].remove((oldAmount, userId))
        self.users[userId].pop(itemId)

    def getHighestBidder(self, itemId: int) -> int:
        ls = self.items[itemId]
        # 商品无出价返回 -1，否则取有序列表末尾元素的 userId
        return -1 if not ls else ls[-1][1]


# Your AuctionSystem object will be instantiated and called as such:
# obj = AuctionSystem()
# obj.addBid(userId,itemId,bidAmount)
# obj.updateBid(userId,itemId,newAmount)
# obj.removeBid(userId,itemId)
# param_4 = obj.getHighestBidder(itemId)
