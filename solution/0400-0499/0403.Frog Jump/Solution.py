# ============================================================================
# 403. 青蛙过河 - 方法一：哈希表 + 记忆化搜索
#
# 【算法思路】
# 使用哈希表 pos 将每块石子的坐标映射到其下标，以便 O(1) 判断落点是否存在石子。
# 定义 dfs(i, k) 表示青蛙当前位于第 i 块石子、上一步跳跃距离为 k 时能否跳到终点 stones[n-1]。
# 转移时枚举下一步步长 j ∈ {k - 1, k, k + 1}（要求 j > 0），若 stones[i] + j 存在对应石子则递归探路，并用数组 f[i][k] 记忆化避免重复计算。
#
# 【图示推演】
# 以 stones = [0, 1, 3, 5, 6, 8, 12, 17] 为例：
#   dfs(0, 0) --j=1--> dfs(1, 1) --j=2--> dfs(2, 2)
#     |-- j=1 -> pos[4] 无石子
#     |-- j=2 -> dfs(3, 2) --j=3--> dfs(5, 3) --j=4--> dfs(6, 4) --j=5--> dfs(7, 5) == 终点 (true)
#   若某状态 (i, k) 全部失败，记录 f[i][k] = false 剪枝。
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，状态 (i, k) 至多有 n^2 个，每个状态最多枚举 3 种步长。
# 空间复杂度：O(n^2)，记忆化表 f 占用 O(n^2) 空间，哈希表与递归栈占用 O(n)。
# ============================================================================

class Solution:
    def canCross(self, stones: list[int]) -> bool:
        # 使用 @cache 自动记忆化状态 (i, k)
        @cache
        def dfs(i, k):
            if i == n - 1:
                return True
            # 尝试下一步步长 j ∈ {k-1, k, k+1}
            for j in range(k - 1, k + 2):
                # 仅当 j > 0 且 stones[i] + j 存在石子时继续深搜
                if j > 0 and stones[i] + j in pos and dfs(pos[stones[i] + j], j):
                    return True
            return False

        n = len(stones)
        pos = {s: i for i, s in enumerate(stones)}
        return dfs(0, 0)
