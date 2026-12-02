# ============================================================================
# 2525. 根据规则将箱子分类 - 方法一：位编码查表模拟
# 【算法思路】
# 计算箱子体积 v = length * width * height（注意使用 64 位整数防止溢出），分别判断箱子是否满足 Bulky（任一维度 >= 10^4 或体积 >= 10^9）和 Heavy（质量 >= 100）。
# 将两个布尔结果编码为一个 2 位二进制索引 i = (heavy << 1) | bulky，直接映射到表 [「Neither」, 「Bulky」, 「Heavy」, 「Both」] 返回，避免多层条件分支。
# 【图示推演】
# 以 length=1000, width=35, height=700, mass=300 为例：
#   v = 24,500,000 < 10^9 且各维度 < 10^4 -> bulky = 0
#   mass = 300 >= 100                     -> heavy = 1
#   索引 i = (1 << 1) | 0 = 2 -> d[2] = 「Heavy」。
# 【复杂度分析】
# 时间复杂度：O(1)；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        v = length * width * height
        # 判断箱子是否满足 Bulky 条件（任一边 >= 10^4 或体积 >= 10^9）
        bulky = int(any(x >= 10000 for x in (length, width, height)) or v >= 10**9)
        heavy = int(mass >= 100)
        # 将 heavy 与 bulky 组合为 0..3 的下标查表返回
        i = heavy << 1 | bulky
        d = ['Neither', 'Bulky', 'Heavy', 'Both']
        return d[i]
