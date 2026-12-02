# ============================================================================
# 679. 24 点游戏 - 方法一：回溯递归（DFS 枚举操作数与运算符）
#
# 【算法思路】
# 只有 4 张牌，通过加减乘除与任意括号组合计算 24。任意合法的带括号四则表达式，总能看作先把其中两个数字取出做一次二元运算得到 1 个新数，使数字总数从 4 降为 3、再降为 2、最终降为 1。
# 因此将初始 4 个整数转为浮点数后递归 dfs(nums)：
# 1) 递归基：当 nums.size() == 1 时，因浮点除法存在舍入误差，判断 |nums[0] - 24| < 1e-6 是否成立；
# 2) 递归步：枚举有序下标对 (i, j)（i != j）作为左右操作数，把其余 n - 2 个数保留进新列表 nxt；随后对 4 种运算符 (+, -, *, /) 分别计算 nums[i] op nums[j]（除法时跳过除数接近 0 的情况），将结果追加进 nxt 后递归调用 dfs(nxt)，一旦成功立即返回 true。
#
# 【图示推演】
# 示例：cards = [4, 1, 8, 7]
# 选 (8, 4) 做 '-' -> 得 4，剩余 [1, 7, 4]
# 选 (7, 1) 做 '-' -> 得 6，剩余 [4, 6]
# 选 (4, 6) 做 '*' -> 得 24，剩余 [24] -> |24 - 24| < 1e-6 -> 返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(1)，输入规模固定为 4 张牌，总状态数至多 4*3*4 * 3*2*4 * 2*1*4 = 9216 种分支。
# - 空间复杂度：O(1)，递归深度最多为 3 层，每层新建的列表长度不超过 4。
# ============================================================================

class Solution:
    def judgePoint24(self, cards: list[int]) -> bool:
        def dfs(nums: list[float]):
            n = len(nums)
            # 递归基：唯一剩余值与 24 的差值在 1e-6 以内即成功
            if n == 1:
                if abs(nums[0] - 24) < 1e-6:
                    return True
                return False
            ok = False
            # 枚举有序操作数对 (i, j) 与其余元素组成子序列 nxt
            for i in range(n):
                for j in range(n):
                    if i != j:
                        nxt = [nums[k] for k in range(n) if k != i and k != j]
                        for op in ops:
                            match op:
                                case "/":
                                    # 过滤除数为 0 的分支，对其余四种运算结果递归搜索
                                    if nums[j] == 0:
                                        continue
                                    ok |= dfs(nxt + [nums[i] / nums[j]])
                                case "*":
                                    ok |= dfs(nxt + [nums[i] * nums[j]])
                                case "+":
                                    ok |= dfs(nxt + [nums[i] + nums[j]])
                                case "-":
                                    ok |= dfs(nxt + [nums[i] - nums[j]])
                            if ok:
                                return True
            return ok

        ops = ("+", "-", "*", "/")
        nums = [float(x) for x in cards]
        return dfs(nums)
