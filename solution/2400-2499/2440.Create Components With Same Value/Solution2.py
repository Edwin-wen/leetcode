# ============================================================================
# 2440. 创建价值相同的连通块 - 方法二：枚举 + 显式栈
#
# 【算法思路】
# 与方法一相同，从大到小枚举总权和 s 的因子 k（目标单块权和 t = s / k）。为避免树退化为链时递归过深导致栈溢出，改用显式栈模拟后序遍历。
# 栈中存储三元组 (i, fa, state)：state == 0 表示首次进入，先将 (i, fa, 1) 压回栈底再压入所有子节点；state == 1 表示子节点均已算完，累加点权与子节点剩余和 sz[j]。若 x > t 直接返回 false，若 x == t 则置 sz[i] = 0 表示切开。
#
# 【图示推演】
# 显式栈后序状态流转 (节点 i, 父节点 fa):
#   弹出 (i, fa, 0) -> 压入 (i, fa, 1), 再压入所有子节点 (j, i, 0)
#   弹出 (i, fa, 1) -> x = nums[i] + sum(sz[j])
#     ├─ x > t  -> 失败返回 false
#     ├─ x == t -> sz[i] = 0 (切断与父节点的边)
#     └─ x < t  -> sz[i] = x (留给父节点合并)
#
# 【复杂度分析】
# - 时间复杂度：O(n * d(s))，其中 d(s) 为 s 的因子个数（O(sqrt(s))）。
# - 空间复杂度：O(n)，显式栈、邻接表与 sz 数组均占用 O(n) 空间。
# ============================================================================

class Solution:
    def componentValue(self, nums: list[int], edges: list[list[int]]) -> int:
        def check(t: int) -> bool:
            sz = [0] * n
            stk = [(0, -1, 0)]
            while stk:
                i, fa, state = stk.pop()
                if state == 0:
                    # 首次访问节点时压入离开标记 (i, fa, 1) 与所有子节点
                    stk.append((i, fa, 1))
                    for j in g[i]:
                        if j != fa:
                            stk.append((j, i, 0))
                else:
                    x = nums[i]
                    for j in g[i]:
                        if j != fa:
                            x += sz[j]
                    if x > t:
                        return False
                    # 离开节点时若子树和等于 t 则置 0 表示切开
                    sz[i] = 0 if x == t else x
            return sz[0] == 0

        n = len(nums)
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        s = sum(nums)
        mx = max(nums)
        # 倒序枚举块数 k，首个满足 check(s // k) 的即得最大删边数
        for k in range(min(n, s // mx), 1, -1):
            if s % k == 0 and check(s // k):
                return k - 1
        return 0
