# ============================================================================
# 1244. 力扣排行榜 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 使用哈希表 d 记录每位参赛者 playerId 对应的当前总分，实现 O(1) 查询与更新；同时使用有序多重集合（如 multiset、TreeMap 或 SortedList）维护所有参赛者的分数顺序。
# addScore(playerId, score)：若选手已在榜上，先从有序集合中删除其旧分数，更新哈希表后再插入新分数。
# top(K)：直接从有序集合最高分一端累加前 K 个分数；reset(playerId)：从哈希表和有序集合中同步移除该选手的当前分数。
#
# 【图示推演】
# addScore(1,73), (2,56), (3,39), (4,51), (5,4)
# d = {1:73, 2:56, 3:39, 4:51, 5:4}, rank(降序) = [73, 56, 51, 39, 4]
# top(1) -> 73; reset(1), reset(2) -> rank = [51, 39, 4]
# addScore(2,51) -> rank = [51, 51, 39, 4]; top(3) -> 51+51+39 = 141
#
# 【复杂度分析】
# 时间复杂度：addScore 和 reset 为 O(log n)，top(K) 为 O(K)（或 O(K log n)）。
# 空间复杂度：O(n)，其中 n 为当前在榜参赛者人数。
# ============================================================================

class Leaderboard:
    def __init__(self):
        self.d = defaultdict(int)
        self.rank = SortedList()

    def addScore(self, playerId: int, score: int) -> None:
        if playerId not in self.d:
            self.d[playerId] = score
            self.rank.add(score)
        else:
            # 已存在选手先从有序列表中移除旧分，更新后再插入新分
            self.rank.remove(self.d[playerId])
            self.d[playerId] += score
            self.rank.add(self.d[playerId])

    def top(self, K: int) -> int:
        # 切片取升序 SortedList 末尾最大的 K 个分数求和
        return sum(self.rank[-K:])

    def reset(self, playerId: int) -> None:
        # 弹出选手分数并从有序列表中同步删除
        self.rank.remove(self.d.pop(playerId))


# Your Leaderboard object will be instantiated and called as such:
# obj = Leaderboard()
# obj.addScore(playerId,score)
# param_2 = obj.top(K)
# obj.reset(playerId)
