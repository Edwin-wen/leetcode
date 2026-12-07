# ============================================================================
# 3815. 设计拍卖系统 - 方法一：哈希表 + 有序集合
# 【题目描述】
# 请你设计一个拍卖系统，该系统可以实时管理来自多个用户的出价。
#
# 每个出价都与一个 userId（用户 ID）、一个 itemId（商品 ID）和一个 bidAmount（出价金额）相关联。
#
# 实现 AuctionSystem 类：
#
# - AuctionSystem(): 初始化 AuctionSystem 对象。
#
# - void addBid(int userId, int itemId, int bidAmount): 为 itemId 添加 userId 的一条新的出价，金额为 bidAmount。如果同一个 userId 已经对 itemId 出过价，则 用新的 bidAmount 替换 原有出价。
#
# - void updateBid(int userId, int itemId, int newAmount): 将 userId 对 itemId 的已有出价更新为 newAmount。题目数据 保证 此出价 一定存在。
#
# - void removeBid(int userId, int itemId): 移除 userId 对 itemId 的出价。题目数据 保证 此出价 一定存在。
#
# - int getHighestBidder(int itemId): 返回对 itemId 出价最高的用户 userId。如果有多个用户的出价 相同且最高，返回 userId 较大的用户。如果该商品没有任何出价，则返回 -1。
#
# 示例 1：
#
# 输入:
#
# ["AuctionSystem", "addBid", "addBid", "getHighestBidder", "updateBid", "getHighestBidder", "removeBid", "getHighestBidder", "getHighestBidder"]
#
# [[], [1, 7, 5], [2, 7, 6], [7], [1, 7, 8], [7], [2, 7], [7], [3]]
#
# 输出:
#
# [null, null, null, 2, null, 1, null, 1, -1]
#
# 解释:
#
# AuctionSystem auctionSystem = new AuctionSystem(); // 初始化拍卖系统
# auctionSystem.addBid(1, 7, 5); // 用户 1 对商品 7 出价 5
# auctionSystem.addBid(2, 7, 6); // 用户 2 对商品 7 出价 6
# auctionSystem.getHighestBidder(7); // 返回 2，因为用户 2 的出价最高
# auctionSystem.updateBid(1, 7, 8); // 用户 1 更新对商品 7 的出价为 8
# auctionSystem.getHighestBidder(7); // 返回 1，因为用户 1 的出价现在最高
# auctionSystem.removeBid(2, 7); // 移除用户 2 对商品 7 的出价
# auctionSystem.getHighestBidder(7); // 返回 1，因为用户 1 是当前最高出价者
# auctionSystem.getHighestBidder(3); // 返回 -1，因为商品 3 没有任何出价
#
# 提示：
#
# - 1 <= userId, itemId <= 5 * 10^4
#
# - 1 <= bidAmount, newAmount <= 10^9
#
# - 最多调用 5 * 10^4 次 addBid、updateBid、removeBid 和 getHighestBidder。
#
# - 输入保证，对于 updateBid 和 removeBid 操作，给定的 userId 和 itemId 的出价一定有效。
#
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
