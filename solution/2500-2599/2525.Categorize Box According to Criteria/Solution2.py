# ============================================================================
# 2525. 根据规则将箱子分类 - 方法二：直接条件分支判断
# 【算法思路】
# 先用 64 位整数计算体积 v，得到两个布尔标志 bulky 和 heavy。
# 按照「同时满足 -> Both、仅 bulky -> Bulky、仅 heavy -> Heavy、均不满足 -> Neither」的顺序直接分支返回，逻辑直观清晰。
# 【图示推演】
# 以 length=200, width=50, height=800, mass=50 为例：
#   v = 8,000,000 < 10^9 -> bulky = false
#   mass = 50 < 100      -> heavy = false
#   依次不满足前三个分支 -> 返回 「Neither」。
# 【复杂度分析】
# 时间复杂度：O(1)；空间复杂度：O(1)。
# ============================================================================

class Solution:
    def categorizeBox(self, length: int, width: int, height: int, mass: int) -> str:
        v = length * width * height
        # 判断箱子是否满足 Bulky 条件
        bulky = any(x >= 10000 for x in (length, width, height)) or v >= 10**9
        heavy = mass >= 100

        # 优先判断是否同时满足 Bulky 和 Heavy
        if bulky and heavy:
            return "Both"
        if bulky:
            return "Bulky"
        if heavy:
            return "Heavy"

        return "Neither"
