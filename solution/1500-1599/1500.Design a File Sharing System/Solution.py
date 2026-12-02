# ============================================================================
# 1500. 设计文件分享系统 - 方法一：有序集合/小根堆 + 哈希映射
# 【算法思路】
# 使用递增计数器 cur 发放新用户 ID，并用小根堆（或 TreeSet）reused 回收已离开用户的 ID，加入时优先复用最小空闲 ID。
# 使用映射 userChunks 记录每个在线用户拥有的文件块集合；request 时遍历在线用户收集拥有该块的 ID（升序），若非空则同时将该块加入请求用户的集合。
# 【图示推演】
# join([1,2]) -> 分配 ID=1; join([2,3]) -> 分配 ID=2
# request(1, 3) -> 拥有块 3 的用户为 [2], 用户 1 获得块 3
# leave(1) -> ID=1 放入 reused 回收池并删除用户 1
# join([]) -> 优先从 reused 复用最小 ID=1
# 【复杂度分析】
# 时间复杂度：join/leave 为 O(log U + c)，request 为 O(U log U)（TreeMap 为 O(U)）；空间复杂度：O(U * c)。
# ============================================================================

class FileSharing:
    def __init__(self, m: int):
        self.cur = 0
        self.chunks = m
        self.reused = []
        self.user_chunks = defaultdict(set)

    def join(self, ownedChunks: list[int]) -> int:
        if self.reused:
            # 优先从小根堆 reused 中弹出最小空闲用户 ID
            userID = heappop(self.reused)
        else:
            self.cur += 1
            userID = self.cur
        self.user_chunks[userID] = set(ownedChunks)
        return userID

    def leave(self, userID: int) -> None:
        # 用户离开时回收其 ID 并移除其文件块记录
        heappush(self.reused, userID)
        self.user_chunks.pop(userID)

    def request(self, userID: int, chunkID: int) -> list[int]:
        if chunkID < 1 or chunkID > self.chunks:
            return []
        res = []
        for k, v in self.user_chunks.items():
            if chunkID in v:
                res.append(k)
        if res:
            # 若成功找到持有者，则请求用户也获得该文件块
            self.user_chunks[userID].add(chunkID)
        return sorted(res)


# Your FileSharing object will be instantiated and called as such:
# obj = FileSharing(m)
# param_1 = obj.join(ownedChunks)
# obj.leave(userID)
# param_3 = obj.request(userID,chunkID)
