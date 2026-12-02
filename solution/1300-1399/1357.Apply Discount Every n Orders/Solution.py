# ============================================================================
# 1357. 每隔 n 个顾客打折 - 方法一：哈希表 + 模拟
# 【算法思路】
# 初始化时用哈希表 d 建立商品编号到单价的映射，并维护顾客计数器 i（初始为 0）。
# 每次调用 getBill 时，将计数器更新为 (i + 1) % n，累加本次购买各商品总价 x；若 i == 0 说明恰为第 n 位顾客，按公式 x - discount * x / 100 打折返回。
# 【图示推演】
# n=3, discount=50, d={1:100, 2:200}
# 顾客1: i=1, 买 [1,2]x[1,2] -> x=500, i!=0 -> 返回 500.0
# 顾客2: i=2, i!=0 -> 原价返回
# 顾客3: i=(2+1)%3=0 -> 触发 50% 折扣，返回 x * 0.5
# 【复杂度分析】
# 时间复杂度：初始化 O(k)，每次 getBill O(m)；空间复杂度：O(k)，其中 k 为商品种类数，m 为单次购买商品种类数。
# ============================================================================

class Cashier:

    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.i = 0
        self.n = n
        self.discount = discount
        # 构建商品编号到单价的字典映射
        self.d = {a: b for a, b in zip(products, prices)}

    def getBill(self, product: list[int], amount: list[int]) -> float:
        # 顾客计数加一并对 n 取模
        self.i = (self.i + 1) % self.n
        x = sum(self.d[a] * b for a, b in zip(product, amount))
        # 计数为 0 时对整单应用折扣
        if self.i == 0:
            return x - (self.discount * x) / 100
        return x


# Your Cashier object will be instantiated and called as such:
# obj = Cashier(n, discount, products, prices)
# param_1 = obj.getBill(product,amount)
