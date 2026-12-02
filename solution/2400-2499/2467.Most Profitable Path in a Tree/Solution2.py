# ============================================================================
# 2467. 树上最大得分和路径 - 方法二：两次显式栈迭代遍历
# 【算法思路】
# 为避免链状树导致递归深度达到 O(n) 引发栈溢出，改用显式栈进行两次迭代遍历。
# 第一次用显式栈从根节点 0 遍历整棵树，记录每个节点的父节点 parent[j] = i；随后从 bob 沿 parent 一路回溯到 0，直接写入 Bob 的到达时间 ts[x] = t。
# 第二次用显式栈模拟 Alice 从 0 出发的前序遍历，按 t 与 ts[i] 的大小关系累加得分，遇到叶子节点（仅与父节点相连）时更新答案。
# 【图示推演】
# 阶段一: 显式栈从 0 出发构建 parent 数组
# 阶段二: 从 bob 沿 parent 链回溯至 0，写入 ts[x] = 0, 1, 2, ...
# 阶段三: 显式栈 walk 存放状态 (节点 i, 父节点 fa, 时刻 t, 得分 v)
#   弹出 (i, fa, t, v) -> 比较 t 与 ts[i] 更新 v
#   若 i 为叶子 -> ans = max(ans, v); 否则将子节点入栈
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为节点数，每个节点与每条边均只处理常数次。
# 空间复杂度：O(n)，邻接表、父节点数组、时间数组及显式栈空间均为 O(n)。
# ============================================================================

class Solution:
    def mostProfitablePath(
        self, edges: list[list[int]], bob: int, amount: list[int]
    ) -> int:
        n = len(edges) + 1
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        parent = [-1] * n
        seen = [False] * n
        seen[0] = True
        stk = [0]
        while stk:
            i = stk.pop()
            for j in g[i]:
                if not seen[j]:
                    seen[j] = True
                    # 通过显式栈记录父节点，避免递归爆栈
                    parent[j] = i
                    stk.append(j)
        ts = [n] * n
        x, t = bob, 0
        # 从 bob 沿父节点回溯到 0，填充 Bob 到达时间 ts
        while x != -1:
            ts[x] = t
            x = parent[x]
            t += 1
        ans = -inf
        walk = [(0, -1, 0, 0)]
        while walk:
            i, fa, t, v = walk.pop()
            # 比较 t 与 ts[i] 结算当前节点收益
            if t == ts[i]:
                v += amount[i] // 2
            elif t < ts[i]:
                v += amount[i]
            # 到达叶子节点时更新最大净得分
            if len(g[i]) == 1 and g[i][0] == fa:
                ans = max(ans, v)
                continue
            for j in g[i]:
                if j != fa:
                    walk.append((j, i, t + 1, v))
        return ans
