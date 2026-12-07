# ============================================================================
# 3367. 移除边之后的权重最大和 - 方法二：树形 DP + 显式栈
# 【算法思路】
# 当树退化为长度为 n <= 10^5 的链时，递归 DFS 可能导致调用栈溢出。改用显式栈模拟后序遍历，栈帧记录 (节点 u, 父节点 fa, 状态 state)。
# state=0 表示首次进入节点，先压回 (u, fa, 1) 再压入所有子节点；state=1 表示子树已结算完毕，收集孩子边正增量 w + reserve[v] - keep[v] 并降序贪心选取前 k-1 或 k 条，更新 reserve[u] 与 keep[u]。
# 【图示推演】
# 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
# 1. 压入 (0,-1,0) -> 弹出后压入 (0,-1,1), (1,0,0), (2,0,0)
# 2. 展开节点 2 -> 结算叶子 3, 4 后回到 (2,0,1): 增量 [12, 6] -> reserve[2]=12, keep[2]=18
# 3. 结算节点 1 -> reserve[1]=0, keep[1]=0
# 4. 回到 (0,-1,1): s=18, 增量 [4] (边(0,2)增量为 -4 忽略) -> keep[0]=22, reserve[0]=22
# 【复杂度分析】
# 时间复杂度：O(n log n)，所有节点排序增量列表的总开销为 O(n log n)。空间复杂度：O(n)。
# ============================================================================

class Solution:
    def maximizeSumOfWeights(self, edges: list[list[int]], k: int) -> int:
        n = len(edges) + 1
        g: list[list[Tuple[int, int]]] = [[] for _ in range(n)]
        for u, v, w in edges:
            g[u].append((v, w))
            g[v].append((u, w))
        # keep/reserve 分别记录不连父边与预留父边时的最大权和
        keep = [0] * n
        reserve = [0] * n
        stk = [(0, -1, 0)]
        while stk:
            u, fa, state = stk.pop()
            # state==0 压入结算标记 1 并展开子节点
            if state == 0:
                stk.append((u, fa, 1))
                for v, _ in g[u]:
                    if v != fa:
                        stk.append((v, u, 0))
            else:
                s = 0
                t = []
                for v, w in g[u]:
                    if v == fa:
                        continue
                    a, b = keep[v], reserve[v]
                    s += a
                    # 计算保留孩子边的净增量，正值加入候选列表
                    if (d := (w + b - a)) > 0:
                        t.append(d)
                t.sort(reverse=True)
                # 分别贪心累加前 k 条与前 k-1 条正增量
                keep[u] = s + sum(t[:k])
                reserve[u] = s + sum(t[: k - 1])
        return max(keep[0], reserve[0])
