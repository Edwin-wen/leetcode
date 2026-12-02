# ============================================================================
# 834. 树中距离之和 - 方法二：换根 DP（显式栈迭代）
# 【算法思路】
# 当树退化为长度为 3*10^4 的链时，递归 DFS 可能触发栈溢出；改用显式栈模拟两遍遍历，彻底避免递归深度限制。
# 第一遍用带状态标记 state 的栈模拟后序遍历：state=0 时累加深度到 ans[0]，将自身以 state=1 重新入栈再压入子节点；state=1 时所有子节点 size 已算完，汇总 size[i] = 1 + sum(size[j])。
# 第二遍用显式栈 walk 模拟前序换根，按转移公式 t - size[j] + n - size[j] 将父节点答案推向子节点。
# 【图示推演】
# 以链 0 - 1 - 2 (n = 3) 为例：
#   第一遍后序栈: (0,0)->(0,1),(1,0)->(1,1),(2,0)->(2,1) => ans[0]=3, size=[3,2,1]
#   第二遍换根栈: (0,3) -> 压入 (1, 3-2+1=2) -> 压入 (2, 2-1+2=3)
#   最终 ans = [3, 2, 3]。
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点在两个显式栈中各进出常数次。
# 空间复杂度：O(n)，用于邻接表、size 数组与显式栈。
# ============================================================================

class Solution:
    def sumOfDistancesInTree(self, n: int, edges: list[list[int]]) -> list[int]:
        g = defaultdict(list)
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        ans = [0] * n
        size = [0] * n
        stk = [(0, -1, 0, 0)]
        while stk:
            i, fa, d, state = stk.pop()
            # state=0 首次访问：累加深度并压入 state=1 模拟后序遍历
            if state == 0:
                ans[0] += d
                stk.append((i, fa, d, 1))
                for j in g[i]:
                    if j != fa:
                        stk.append((j, i, d + 1, 0))
            else:
                # state=1 后序阶段：汇总所有子节点的子树大小
                size[i] = 1
                for j in g[i]:
                    if j != fa:
                        size[i] += size[j]
        walk = [(0, -1, ans[0])]
        while walk:
            i, fa, t = walk.pop()
            ans[i] = t
            for j in g[i]:
                if j != fa:
                    # 显式栈前序换根，避免长链递归爆栈
                    walk.append((j, i, t - size[j] + n - size[j]))
        return ans
