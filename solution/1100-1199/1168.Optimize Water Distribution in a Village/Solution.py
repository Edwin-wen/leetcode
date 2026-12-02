# ============================================================================
# 1168. 水资源分配优化 - 方法一：Kruskal 算法（最小生成树）
# 【算法思路】
# 引入虚拟水源节点 0，将每栋房子 i 自建水井的成本 wells[i-1] 转化为一条连接 0 与 i、权值为 wells[i-1] 的无向边。
# 至此问题等价于求包含 n + 1 个节点的无向图的最小生成树：将所有边按费用升序排序，用并查集执行 Kruskal 算法，每成功合并两个连通分量即累加边权，合并 n 次后全部连通。
# 【图示推演】
# 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
#   加虚点边后排序: (0,1,1), (1,2,1), (2,3,1), (0,2,2), (0,3,2)
#   1. 选 (0,1,1) 合并 {0,1}, ans=1, 剩余 n=2
#   2. 选 (1,2,1) 合并 {0,1,2}, ans=2, 剩余 n=1
#   3. 选 (2,3,1) 合并 {0,1,2,3}, ans=3, 剩余 n=0 -> 返回 3。
# 【复杂度分析】
# 时间复杂度：O((m + n) log(m + n))，m 为管道数，排序为主导；空间复杂度：O(m + n)。
# ============================================================================

class Solution:
    def minCostToSupplyWater(
        self, n: int, wells: list[int], pipes: list[list[int]]
    ) -> int:
        def find(x: int) -> int:
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        for i, w in enumerate(wells, 1):
            # 添加虚拟节点 0 到各房子的建井边
            pipes.append([0, i, w])
        # 按边权升序排序
        pipes.sort(key=lambda x: x[2])
        p = list(range(n + 1))
        ans = 0
        for a, b, c in pipes:
            pa, pb = find(a), find(b)
            if pa != pb:
                # 合并不同连通分量并累加费用，满 n 条边即返回
                p[pa] = pb
                n -= 1
                ans += c
                if n == 0:
                    return ans
