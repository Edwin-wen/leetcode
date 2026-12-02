# ============================================================================
# 2508. 添加边使所有节点度数都为偶数 - 方法一：分类讨论
# 【算法思路】
# 根据握手引理，无向图中奇数度节点的数量必为偶数。每添加一条边至多改变两个节点的度数奇偶性，因此至多添加两条边时，奇数度节点列表 vs 的长度只能为 0、2 或 4。
# 先用邻接集合建图并收集所有奇数度节点 vs：
# 1. |vs| == 0：无需加边，直接返回 true。
# 2. |vs| == 2（记为 a, b）：若 a 与 b 未直接相连，直接连边 (a, b)；否则枚举第三个节点 c，若 c 与 a、b 均未相连，则连两条边 (a, c) 和 (b, c)（c 的度数加 2 仍为偶数）。
# 3. |vs| == 4（记为 a, b, c, d）：枚举三种两两配对方式 (a,b)+(c,d)、(a,c)+(b,d)、(a,d)+(b,c)，只要存在一种配对的两条边均不在原图中即可。
# 【图示推演】
# 以 n = 4, edges = [[1,2],[3,4]] 为例：
#   各点度数：deg[1]=1, deg[2]=1, deg[3]=1, deg[4]=1 -> vs = [1, 2, 3, 4]
#   |vs| == 4，检查三种配对：
#   ├─ (1,2) 与 (3,4)：均已存在，不可行
#   └─ (1,3) 与 (2,4)：均不存在，加这两条边后所有点度数变为 2 -> 返回 true。
# 【复杂度分析】
# 时间复杂度：O(n + m)，建图与遍历均为线性；空间复杂度：O(n + m)，存储邻接集合。
# ============================================================================

class Solution:
    def isPossible(self, n: int, edges: list[list[int]]) -> bool:
        # 用邻接集合存储无向图，便于 O(1) 判断两点是否相连
        g = defaultdict(set)
        for a, b in edges:
            g[a].add(b)
            g[b].add(a)
        # 收集所有度数为奇数的节点
        vs = [i for i, v in g.items() if len(v) & 1]
        if len(vs) == 0:
            return True
        if len(vs) == 2:
            a, b = vs
            # 2 个奇数度节点若未相连，直接连一条边即可
            if a not in g[b]:
                return True
            # 否则寻找与 a、b 均无连边的第三点 c 作为中转
            return any(a not in g[c] and c not in g[b] for c in range(1, n + 1))
        if len(vs) == 4:
            a, b, c, d = vs
            # 4 个奇数度节点时，枚举三种两两配对方案
            if a not in g[b] and c not in g[d]:
                return True
            if a not in g[c] and b not in g[d]:
                return True
            if a not in g[d] and b not in g[c]:
                return True
            return False
        return False
