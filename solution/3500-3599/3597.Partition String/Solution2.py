# ============================================================================
# 3597. 分割字符串 - 方法二：字符串哈希 + 哈希表 + 模拟
#
# 【算法思路】
# 预处理字符串 s 的多项式前缀哈希数组 h 与幂次数组 p，支持在 O(1) 时间内查询任意子串 [l, r] 的哈希值。
# 维护当前段的左端点 l（1-based），向右移动右端点 r 并查询子串 [l, r] 的哈希值 x。
# 若 x 未在哈希集合 vis 中出现，则将 x 记入 vis、切下对应子串加入答案，并令 l = r + 1 开启新段。
#
# 【图示推演】
# 以 s = 「abbcc」 为例（1-based）：
# l=1, r=1: hash(1,1)=hash(「a」) 未出现 -> 切下「a」, l=2
# l=2, r=2: hash(2,2)=hash(「b」) 未出现 -> 切下「b」, l=3
# l=3, r=3: hash(3,3)=hash(「b」) 已出现 -> r 右移
# l=3, r=4: hash(3,4)=hash(「bc」) 未出现 -> 切下「bc」, l=5
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为字符串长度。
# ============================================================================

class Hashing:
    __slots__ = ["mod", "h", "p"]

    def __init__(
        self, s: Union[str, list[str]], base: int = 13331, mod: int = 998244353
    ):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            # 预处理前缀哈希数组 h 与基数幂次数组 p
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        # O(1) 计算子串 [l, r] 的多项式哈希值
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class Solution:
    def partitionString(self, s: str) -> list[str]:
        hashing = Hashing(s)
        vis = set()
        l = 1
        ans = []
        for r, c in enumerate(s, 1):
            x = hashing.query(l, r)
            # 若当前子串哈希未出现过，则切分该段并移动左端点 l
            if x not in vis:
                vis.add(x)
                ans.append(s[l - 1 : r])
                l = r + 1
        return ans
