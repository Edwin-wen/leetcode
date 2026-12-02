# ============================================================================
# 1916. 统计为蚁群构筑房间的不同顺序 - 方法一：树形 DFS + 组合数学
#
# 【算法思路】
# 构筑顺序等价于以 0 为根的有根树的拓扑序数目，根节点必须最先构筑，各子树内部顺序相互独立。
# 合并已有的大小为 merged 的子树序列与大小为 cn 的新子树序列时，只需在 merged + cn 个位置中选出 cn 个位置放置新子树节点，方案数乘以组合数 C(merged + cn, cn)。
# 预处理阶乘及其逆元后，通过后序 DFS 返回每个节点的子树大小，并在合并子节点时累乘组合数取模。
#
# 【图示推演】
# 以 prevRoom = [-1, 0, 0, 1, 2] 为例，树结构为：
#       0
#     ╱   ╲
#    1     2
#    |     |
#    3     4
# 节点 1、2 的子树大小均为 2（各 1 种顺序）；在节点 0 合并两棵大小为 2 的子树：
# merged=2 与 cn=2 合并，ans *= C(2+2, 2) = 6，最终返回 6。
#
# 【复杂度分析】
# 时间复杂度：O(n)，预处理阶乘与逆元以及 DFS 遍历整棵树均为线性时间。
# 空间复杂度：O(n)，用于存储邻接表、阶乘/逆元数组及 DFS 递归栈。
# ============================================================================

class Solution:
    def waysToBuildRooms(self, prevRoom: list[int]) -> int:
        modulo = 10**9 + 7
        ingoing = defaultdict(set)
        outgoing = defaultdict(set)

        for i in range(1, len(prevRoom)):
            ingoing[i].add(prevRoom[i])
            # 构建有向树邻接表 outgoing，记录每个房间的直接后续房间
            outgoing[prevRoom[i]].add(i)
        ans = [1]

        def recurse(i):
            if len(outgoing[i]) == 0:
                return 1

            nodes_in_tree = 0
            for v in outgoing[i]:
                # 递归计算子树 v 的节点总数
                cn = recurse(v)
                if nodes_in_tree != 0:
                    # 交错合并子树顺序，利用内置 math.comb 累乘组合数并取模
                    ans[0] *= comb(nodes_in_tree + cn, cn)
                    ans[0] %= modulo
                nodes_in_tree += cn
            return nodes_in_tree + 1

        recurse(0)
        return ans[0] % modulo
