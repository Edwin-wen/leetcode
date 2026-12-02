# ============================================================================
# 1797. 设计一个验证系统 - 方法一：哈希表
#
# 【算法思路】
# 使用哈希表 d 记录每个验证码 tokenId 的过期时刻。
# generate 直接将 d[tokenId] 设为 currentTime + timeToLive；
# renew 仅当 tokenId 存在且其过期时刻严格大于 currentTime（过期优先于续期）时，才将其更新为 currentTime + timeToLive；
# countUnexpiredTokens 遍历哈希表所有值，统计过期时刻严格大于 currentTime 的条目数。
#
# 【图示推演】
# timeToLive = 5:
#   generate('aaa', 2) -> d['aaa'] = 7
#   countUnexpiredTokens(6) -> 7 > 6, 返回 1
#   renew('aaa', 8) -> 7 <= 8 已过期，忽略
#   countUnexpiredTokens(8) -> 无大于 8 的条目，返回 0
#
# 【复杂度分析】
# 时间复杂度：generate 和 renew 为 O(1)，countUnexpiredTokens 为 O(n)。
# 空间复杂度：O(n)，其中 n 为哈希表中存储的验证码总数。
# ============================================================================

class AuthenticationManager:
    def __init__(self, timeToLive: int):
        self.t = timeToLive
        self.d = defaultdict(int)

    def generate(self, tokenId: str, currentTime: int) -> None:
        # 写入验证码的过期时刻
        self.d[tokenId] = currentTime + self.t

    def renew(self, tokenId: str, currentTime: int) -> None:
        # 不存在或已过期则直接忽略续期
        if self.d[tokenId] <= currentTime:
            return
        self.d[tokenId] = currentTime + self.t

    def countUnexpiredTokens(self, currentTime: int) -> int:
        # 统计过期时刻严格大于当前时间的验证码数量
        return sum(exp > currentTime for exp in self.d.values())


# Your AuthenticationManager object will be instantiated and called as such:
# obj = AuthenticationManager(timeToLive)
# obj.generate(tokenId,currentTime)
# obj.renew(tokenId,currentTime)
# param_3 = obj.countUnexpiredTokens(currentTime)
