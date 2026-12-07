# ============================================================================
# 473. 火柴拼正方形 - 方法二：升序排序 + 状态压缩记忆化搜索
#
# 【题目描述】
# 你将得到一个整数数组 matchsticks ，其中 matchsticks[i] 是第 i 个火柴棒的长度。你要用 所有的火柴棍 拼成一个正方形。你 不能折断 任何一根火柴棒，但你可以把它们连在一起，而且每根火柴棒必须 使用一次 。
#
# 如果你能使这个正方形，则返回 true ，否则返回 false 。
#
# 示例 1:
#
# [图示见题面]
#
# 输入: matchsticks = [1,1,2,2,2]
# 输出: true
# 解释: 能拼成一个边长为2的正方形，每边两根火柴。
#
# 示例 2:
#
# 输入: matchsticks = [3,3,3,3,4]
# 输出: false
# 解释: 不能用所有火柴拼成一个正方形。
#
# 提示:
#
# - 1 <= matchsticks.length <= 15
#
# - 1 <= matchsticks[i] <= 10^8
#
# 【算法思路】
# 记正方形目标边长为 s = sum(matchsticks) / 4，先将火柴升序排列。
# 用二进制掩码 state 表示哪些火柴已被使用，用 t 表示当前正在凑的这条边已累加的长度（范围 [0, s - 1]）。
# 在 dfs(state, t) 中依次尝试未被使用的第 i 根火柴：由于数组已升序，一旦 t + matchsticks[i] > s，后续火柴只会更长，可直接 break 中断循环；若 t + matchsticks[i] <= s，则转移至 (state | (1 << i), (t + matchsticks[i]) % s)，取模恰好在凑满一条边时把 t 归零以开始下一条边，并配合 @cache 记忆化消除重复状态。
#
# 【图示推演】
# 以 matchsticks = [1, 1, 2, 2, 2], s = 2 为例：
# dfs(00000, 0) -> 选 i=0(1): dfs(00001, 1) -> 选 i=1(1): (1+1)%2=0 -> dfs(00011, 0)
# 随后依次选 2, 2, 2 每次刚好凑满 s=2 归零，到达 state = 11111 返回 True。
#
# 【复杂度分析】
# 时间复杂度：O(n * 2^n)，共 2^n 个状态掩码，每个状态最多遍历 n 根火柴。
# 空间复杂度：O(2^n)，用于记忆化缓存已访问状态。
# ============================================================================

class Solution:
    def makesquare(self, matchsticks: list[int]) -> bool:
        @cache
        def dfs(state, t):
            # 所有火柴均已使用且每边均已凑满，成功拼出正方形
            if state == (1 << len(matchsticks)) - 1:
                return True
            for i, v in enumerate(matchsticks):
                if state & (1 << i):
                    continue
                # 由于火柴已升序排列，当前火柴超长则后续更长火柴必然超长，直接 break
                if t + v > s:
                    break
                # 取模 (t + v) % s 实现凑满一条边后自动将当前边累计长度归零
                if dfs(state | (1 << i), (t + v) % s):
                    return True
            return False

        s, mod = divmod(sum(matchsticks), 4)
        matchsticks.sort()
        if mod:
            return False
        return dfs(0, 0)
