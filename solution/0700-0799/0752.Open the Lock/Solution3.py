# ============================================================================
# 752. 打开转盘锁 - 方法三：A* 算法
# 【算法思路】
# 在 BFS 基础上引入启发式估价函数 f(state)，计算当前状态各位数字到 target 对应位的最小环形旋转次数之和。由于忽略了死亡数字限制，f(state) 必然不超过真实剩余步数，满足可采纳性。
# 使用小根堆（优先队列）按 dist[state] + f(state) 从小到大弹出状态；每次松弛邻居时若发现更短路径则更新 dist 并入堆。当 target 首次出堆时，其 dist 即为全局最短旋转次数。
# 【图示推演】
# 以起点 「0000」、目标 「0202」 为例：
#   f(「0000」) = 0 + 2 + 0 + 2 = 4，入堆 (4, 「0000」)
#   弹出 「0000」 后，邻居 「0100」 的 f = 3，总估价 1 + 3 = 4，优先于 「9000」(1 + 5 = 6) 扩展
#   持续沿估价最小的方向推进，直至 「0202」 首次出堆返回 dist[「0202」]。
# 【复杂度分析】
# 时间复杂度：O(b^d * d * log(b^d) + m * d)，最坏情况与堆优化 Dijkstra 同阶，实际因启发函数引导而大幅剪枝。
# 空间复杂度：O(b^d * d + m * d)，用于存储优先队列、距离表 dist 及死亡数字集合。
# ============================================================================

class Solution:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        # 启发式估价函数：四位到目标位的最小环形步数之和
        def f(s):
            ans = 0
            for i in range(4):
                a = ord(s[i]) - ord('0')
                b = ord(target[i]) - ord('0')
                if a > b:
                    a, b = b, a
                ans += min(b - a, a + 10 - b)
            return ans

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        start = '0000'
        q = [(f(start), start)]
        dist = {start: 0}
        while q:
            # 从小根堆弹出总估价 dist + f 最小的状态
            _, state = heappop(q)
            if state == target:
                return dist[state]
            for t in next(state):
                if t in s:
                    continue
                # 松弛邻居状态并按新估价压入优先队列
                if t not in dist or dist[t] > dist[state] + 1:
                    dist[t] = dist[state] + 1
                    heappush(q, (dist[t] + f(t), t))
        return -1
