# ============================================================================
# 1622. 奇妙序列 - 方法二：全局仿射变换 + 乘法逆元
# 【算法思路】
# 每次 addAll 和 multAll 均作用于当前所有已有元素，因此可以用全局线性变换 f(x) = (a * x + b) % MOD 统一表示后续所有操作，初始 a = 1, b = 0。
# 数组中存储逆变换后的原始值 x：append(val) 时存入 x = (val - b) * a^(-1) % MOD（由费马小定理 a^(-1) ≡ a^(MOD-2)），addAll(inc) 令 b += inc，multAll(m) 令 a *= m 且 b *= m，getIndex(idx) 直接返回 (a * nums[idx] + b) % MOD。
# 【图示推演】
# 以 append(2) -> addAll(3) -> multAll(2) -> getIndex(0) 为例：
# 初始 a=1, b=0；append(2): x = (2-0)*1 = 2 -> nums=[2]
# addAll(3): b = 3；multAll(2): a = 2, b = 6
# getIndex(0): (2 * 2 + 6) % MOD = 10
# 【复杂度分析】
# 时间复杂度：append 为 O(log MOD)（快速幂求逆元），addAll / multAll / getIndex 均为 O(1)。
# 空间复杂度：O(n)，存储逆变换后的序列 nums。
# ============================================================================

class Fancy:
    def __init__(self):
        self.mod = 10**9 + 7
        self.nums = []
        self.a = 1
        self.b = 0

    def append(self, val: int) -> None:
        # 用内置快速幂求 a 的模逆元并存入逆变换值
        x = (val - self.b) * pow(self.a, self.mod - 2, self.mod) % self.mod
        self.nums.append(x)

    def addAll(self, inc: int) -> None:
        self.b = (self.b + inc) % self.mod

    def multAll(self, m: int) -> None:
        # 全局乘 m 同步更新线性变换系数 a 和 b
        self.a = self.a * m % self.mod
        self.b = self.b * m % self.mod

    def getIndex(self, idx: int) -> int:
        if idx >= len(self.nums):
            return -1
        # 直接计算 (a * nums[idx] + b) % mod 返回真实值
        return (self.a * self.nums[idx] + self.b) % self.mod
