# ============================================================================
# 3249. 统计好节点的数目 - 方法二：显式栈
# 【算法思路】
# 为避免链状树导致递归栈溢出，使用显式栈模拟后序遍历，栈中元素为 (节点 a, 父节点 fa, 状态 state)。
# 首次访问（state = 0）时先将 (a, fa, 1) 压栈作为离开标记，再将所有子节点以 state = 0 压栈；再次弹出（state = 1）时各子节点子树大小已存于 sz 中，比较是否全相等并累加答案与写回 sz[a]。
# 【图示推演】
# 入栈: (0, -1, 0) -> 弹出转压 (0, -1, 1) 与子节点 (1, 0, 0), (2, 0, 0)
# 子节点先完成离开态 state=1，计算并写入 sz[1], sz[2]
# 最后弹出 (0, -1, 1)，读取 sz[1] 与 sz[2] 判定好节点并写入 sz[0]
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树的节点数。
# ============================================================================

class Solution:
    def countGoodNodes(self, edges: list[list[int]]) -> int:
        n = len(edges) + 1
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        ans = 0
        sz = [0] * n
        stk = [(0, -1, 0)]
        while stk:
            a, fa, state = stk.pop()
            if state == 0:
                # 进入节点时先压入离开标记 state=1，再压入所有子节点
                stk.append((a, fa, 1))
                for b in g[a]:
                    if b != fa:
                        stk.append((b, a, 0))
            else:
                pre = -1
                cnt = ok = 1
                for b in g[a]:
                    if b != fa:
                        cur = sz[b]
                        cnt += cur
                        if pre < 0:
                            pre = cur
                        # 离开节点时比较各子节点子树大小是否完全一致
                        elif pre != cur:
                            ok = 0
                ans += ok
                # 记录当前节点子树大小供父节点后续读取
                sz[a] = cnt
        return ans
