# ============================================================================
# 3493. 属性图 - 方法一：哈希表 + DFS
# 【题目描述】
# 给你一个二维整数数组 properties，其维度为 n x m，以及一个整数 k。
#
# 定义一个函数 intersect(a, b)，它返回数组 a 和 b 中 共有的不同整数的数量 。
#
# 构造一个 无向图，其中每个索引 i 对应 properties[i]。如果且仅当 intersect(properties[i], properties[j]) >= k（其中 i 和 j 的范围为 [0, n - 1] 且 i != j），节点 i 和节点 j 之间有一条边。
#
# 返回结果图中 连通分量 的数量。
#
# 示例 1：
#
# 输入： properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1
#
# 输出： 3
#
# 解释：
#
# 生成的图有 3 个连通分量：
#
# [图示见题面]
#
# 示例 2：
#
# 输入： properties = [[1,2,3],[2,3,4],[4,3,5]], k = 2
#
# 输出： 1
#
# 解释：
#
# 生成的图有 1 个连通分量：
#
# [图示见题面]
#
# 示例 3：
#
# 输入： properties = [[1,1],[1,1]], k = 2
#
# 输出： 2
#
# 解释：
#
# intersect(properties[0], properties[1]) = 1，小于 k。因此在图中 properties[0] 和 properties[1] 之间没有边。
#
# 提示：
#
# - 1 <= n == properties.length <= 100
#
# - 1 <= m == properties[i].length <= 100
#
# - 1 <= properties[i][j] <= 100
#
# - 1 <= k <= m
#
# 【算法思路】
# 先将每个 properties[i] 转换为哈希集合 ss[i] 以去除重复元素，便于准确计算两个属性数组中共有的不同整数个数。
# 枚举所有无序节点对 (i, j)（j < i），统计 ss[i] 与 ss[j] 的交集大小 cnt；若 cnt >= k，则在无向图邻接表 g 中添加双向边 (i, j)。
# 最后使用深度优先搜索（DFS）遍历整张无向图，每从一个未访问节点启动一次 DFS，连通分量计数 ans 加 1。
# 【图示推演】
# 以 properties = [[1,2],[1,1],[3,4],[4,5],[5,6],[7,7]], k = 1 为例：
#   去重集合：s0={1,2}, s1={1}, s2={3,4}, s3={4,5}, s4={5,6}, s5={7}
#   建边 (交集 >= 1)：(0-1), (2-3), (3-4)，节点 5 孤立
#   DFS 遍历连通块：{0,1}, {2,3,4}, {5} -> 共 3 个连通分量。
# 【复杂度分析】
# 时间复杂度：O(n^2 * m)，其中 n 为节点数，m 为每个属性数组长度，两两求交建图耗时 O(n^2 * m)，DFS 耗时 O(n^2)。
# 空间复杂度：O(n * m + n^2)，用于存储去重后的哈希集合数组与无向图邻接表。
# ============================================================================

class Solution:
    def numberOfComponents(self, properties: list[list[int]], k: int) -> int:
        def dfs(i: int) -> None:
            vis[i] = True
            for j in g[i]:
                if not vis[j]:
                    dfs(j)

        n = len(properties)
        # 将每行属性转为集合去重
        ss = list(map(set, properties))
        g = [[] for _ in range(n)]
        for i, s1 in enumerate(ss):
            for j in range(i):
                s2 = ss[j]
                # 若两集合交集大小不少于 k，则在无向图中连接两点
                if len(s1 & s2) >= k:
                    g[i].append(j)
                    g[j].append(i)
        ans = 0
        vis = [False] * n
        for i in range(n):
            # 每次从未访问节点出发 DFS 即发现一个新的连通分量
            if not vis[i]:
                dfs(i)
                ans += 1
        return ans
