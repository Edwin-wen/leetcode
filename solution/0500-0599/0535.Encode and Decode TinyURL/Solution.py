# ============================================================================
# 535. TinyURL 的加密与解密 - 方法一：自增 ID + 哈希表映射
#
# 【算法思路】
# 题目要求保证每个长链接加密后的短链接能够无歧义地还原回原 URL，且不要求短码不可预测。
# 维护一个自增整数计数器 idx 与哈希表 m：调用 encode 时将 idx 自增 1 作为唯一短码，记录 m[id] = longUrl 并拼接域名前缀返回。
# 调用 decode 时从 shortUrl 中找到最后一个 「/」 的位置提取末尾的唯一 ID，再从哈希表 m 中 O(1) 查回原始 longUrl。
#
# 【图示推演】
# 初始：idx = 0, m = {}
# encode(「https://leetcode.com/problems/design-tinyurl」): idx=1, m[「1」]=原串 -> 返回 「https://tinyurl.com/1」
# decode(「https://tinyurl.com/1」): 截取末段 「1」 -> 查表 m[「1」] 返回原串
#
# 【复杂度分析】
# - 时间复杂度：encode 与 decode 均只需 O(L) 字符串拼接/查找末尾斜杠及 O(1) 哈希表读写，其中 L 为 URL 长度。
# - 空间复杂度：O(N * L)，N 次编码需存储 N 条完整长链接。
# ============================================================================

class Codec:
    def __init__(self):
        self.m = defaultdict()
        self.idx = 0
        self.domain = 'https://tinyurl.com/'

    def encode(self, longUrl: str) -> str:
        """Encodes a URL to a shortened URL."""
        # 自增编号作为唯一键并记录映射关系
        self.idx += 1
        self.m[str(self.idx)] = longUrl
        # 拼接固定域名前缀生成短链接
        return f'{self.domain}{self.idx}'

    def decode(self, shortUrl: str) -> str:
        """Decodes a shortened URL to its original URL."""
        # 按斜杠切分取末尾短码，从映射表中查回原始长链接
        idx = shortUrl.split('/')[-1]
        return self.m[idx]


# Your Codec object will be instantiated and called as such:
# codec = Codec()
# codec.decode(codec.encode(url))
