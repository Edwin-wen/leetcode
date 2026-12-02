# ============================================================================
# 2076. 处理含限制条件的好友请求 - 方法一：并查集
# 【算法思路】
# 使用带路径压缩的并查集维护当前的好友连通分量。按顺序处理每个好友请求 [u, v]：
# 先找到两人的根节点 pu = find(u) 与 pv = find(v)。若 pu == pv，两人已在同一朋友圈，请求直接成功。
# 否则遍历所有限制条件 [x, y]，若其根节点 (px, py) 恰好分别等于 (pu, pv) 或 (pv, pu)，说明合并 u、v 会导致 x、y 间接成为朋友，必须拒绝；
# 若所有限制均未冲突，则接受请求并将 pu 与 pv 合并。
# 【图示推演】
# 示例: n = 3, restrictions = [[0, 1]], requests = [[0, 2], [2, 1]]
# 初始并查集: {0}, {1}, {2}
# 请求 [0, 2]: find(0)=0, find(2)=2，限制 [0,1] 根为 (0,1) 不冲突 -> 合并 {0,2}，ans=[true]
# 请求 [2, 1]: find(2)=2(与0同组), find(1)=1，限制 [0,1] 根为 (2,1) 冲突 -> 拒绝，ans=[true, false]
# 【复杂度分析】
# 时间复杂度：O(q * m * α(n))，其中 q 为请求数，m 为限制数，α 为反阿克曼函数。
# 空间复杂度：O(n)，用于存储并查集父节点数组。
# ============================================================================

class Solution:
    def friendRequests(
        self, n: int, restrictions: list[list[int]], requests: list[list[int]]
    ) -> list[bool]:
        # 带路径压缩的并查集 find 函数
        def find(x: int) -> int:
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        p = list(range(n))
        ans = []
        for u, v in requests:
            pu, pv = find(u), find(v)
            # 若两人已在同一朋友圈则直接返回 True
            if pu == pv:
                ans.append(True)
            else:
                ok = True
                for x, y in restrictions:
                    px, py = find(x), find(y)
                    # 检查合并 pu 与 pv 是否会让受限对 (x, y) 间接相连
                    if (pu == px and pv == py) or (pu == py and pv == px):
                        ok = False
                        break
                ans.append(ok)
                if ok:
                    # 无限制冲突时合并两个集合
                    p[pu] = pv
        return ans
