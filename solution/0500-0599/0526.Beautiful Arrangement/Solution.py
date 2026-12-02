# ============================================================================
# 526. 优美的排列 - 方法一：预处理合法候选 + 回溯搜索
#
# 【算法思路】
# 对于第 i 个位置（1 <= i <= n），能填入的数字 j 必须满足 i % j == 0 或 j % i == 0。
# 预先计算每个位置 i 对应的所有合法数字列表 match[i]，然后从位置 1 开始深度优先回溯搜索，配合 vis 数组标记数字 j 是否已被使用。
# 当搜索深度到达 i == n + 1 时，说明 1..n 所有位置均已合法填充，方案数 ans 加 1 并回溯。
#
# 【图示推演】
# 示例：n = 2，预处理 match[1] = [1, 2], match[2] = [1, 2]
# dfs(1) ─┬─ 选 j=1 -> vis[1]=true -> dfs(2): 仅 j=2 未用 -> dfs(3) 命中 ans=1
#         └─ 选 j=2 -> vis[2]=true -> dfs(2): 仅 j=1 未用 -> dfs(3) 命中 ans=2
# 搜索结束，返回 ans = 2
#
# 【复杂度分析】
# - 时间复杂度：O(k)，其中 k 为搜索树中合法部分排列的状态总数，远小于 n!（n <= 15 时可高效通过）。
# - 空间复杂度：O(n^2)，预处理邻接表 match 最多存储 n^2 个候选对，递归栈与 vis 数组占 O(n)。
# ============================================================================

class Solution:
    def countArrangement(self, n: int) -> int:
        def dfs(i):
            nonlocal ans, n
            # 成功填充 1..n 所有位置后累加方案数
            if i == n + 1:
                ans += 1
                return
            # 枚举位置 i 的候选数字，未用则递归深搜并回溯恢复状态
            for j in match[i]:
                if not vis[j]:
                    vis[j] = True
                    dfs(i + 1)
                    vis[j] = False

        ans = 0
        vis = [False] * (n + 1)
        match = defaultdict(list)
        # 预处理每个位置 i 满足双向整除条件的数字列表
        for i in range(1, n + 1):
            for j in range(1, n + 1):
                if j % i == 0 or i % j == 0:
                    match[i].append(j)

        dfs(1)
        return ans
