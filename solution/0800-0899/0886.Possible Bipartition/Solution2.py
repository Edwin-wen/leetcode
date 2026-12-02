# ============================================================================
# 886. 可能的二分法 - 方法二：并查集
#
# 【算法思路】
# 根据二分图的性质：对于任意一个人 i，他不喜欢的所有人 g[i] 必须分在同一组（彼此在同一个并查集集合中），且不能与 i 自己在同一集合中。
# 遍历每个人 i 及其所有讨厌的对象 j：若 find(i) == find(j)，说明两人被迫同组产生冲突，返回 false；否则将 j 与 g[i][0] 合并到同一集合。全部检查无冲突则返回 true。
#
# 【图示推演】
# 示例：n = 3, dislikes = [[1, 2], [1, 3], [2, 3]]（下标转为 0, 1, 2）
# i=0: g[0]=[1, 2] -> 合并 1 和 2（集合 {0}, {1, 2}）
# i=1: g[1]=[0, 2] -> 检查 j=2 时 find(1) == find(2) 冲突！
# 返回 false
#
# 【复杂度分析】
# - 时间复杂度：O(n + m * alpha(n))，其中 alpha 为反阿克曼函数，近似常数。
# - 空间复杂度：O(n + m)，邻接表与并查集父指针数组。
# ============================================================================

class Solution:
    def possibleBipartition(self, n: int, dislikes: list[list[int]]) -> bool:
        def find(x):
            if p[x] != x:
                # 带路径压缩的并查集查找函数
                p[x] = find(p[x])
            return p[x]

        g = defaultdict(list)
        for a, b in dislikes:
            a, b = a - 1, b - 1
            g[a].append(b)
            g[b].append(a)
        p = list(range(n))
        for i in range(n):
            for j in g[i]:
                # 若 i 与讨厌的 j 已同属一集合则发生冲突
                if find(i) == find(j):
                    return False
                # 将 i 讨厌的所有人合并到同一集合
                p[find(j)] = find(g[i][0])
        return True
