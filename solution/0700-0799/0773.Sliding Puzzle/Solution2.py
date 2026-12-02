# ============================================================================
# 773. 滑动谜题 - 方法二：A* 算法
#
# 【算法思路】
# 滑动谜题中空格左右移动不改变非零数字序列的逆序对数，而上下移动（跨 2 格）使逆序对数奇偶性保持不变（因目标 「123450」 逆序数为 0），故若初始非零序列逆序对数为奇数则无解，可直接剪枝返回 -1。
# 对于可达状态，使用 A* 启发式搜索：以「已走步数 g + 曼哈顿距离估价 h」作为小根堆优先级，其中 h 为数字 1~5 当前坐标到目标坐标的曼哈顿距离之和（可采纳且一致的启发函数）。
# 每次从优先队列取出总估价最小的状态并更新邻居最短距离 dist，目标状态首次出队时的 dist 即为最少步数。
#
# 【图示推演】
# 示例：board = [[4, 1, 2], [5, 0, 3]]
# 非零序列 「41253」 逆序对数 = 3(4>1,2,3) + 1(5>3) = 4（偶数，有解）
# 初始估价 f(「412503」) = |0-1|+|0-0| + ... = 5，入堆 (0+5, 「412503」)
# 按 g + f 优先扩展更接近 「123450」 的方向，第 5 步出队 「123450」 返回 5
#
# 【复杂度分析】
# - 时间复杂度：O((mn)! * log((mn)!) * mn)，其中 m = 2, n = 3，实际借助启发函数剪枝远小于上界。
# - 空间复杂度：O((mn)! * mn)，用于优先队列和状态最短路哈希表 dist。
# ============================================================================

class Solution:
    def slidingPuzzle(self, board: list[list[int]]) -> int:
        m, n = 2, 3
        seq = []
        start, end = '', '123450'
        for i in range(m):
            for j in range(n):
                if board[i][j] != 0:
                    seq.append(board[i][j])
                start += str(board[i][j])

        # 检查非零序列逆序对数是否为偶数，奇数逆序数无法通过合法滑动还原
        def check(seq):
            n = len(seq)
            cnt = sum(seq[i] > seq[j] for i in range(n) for j in range(i, n))
            return cnt % 2 == 0

        # 启发函数 f：计算 1~5 五块数字当前坐标到目标坐标的曼哈顿距离总和
        def f(s):
            ans = 0
            for i in range(m * n):
                if s[i] != '0':
                    num = ord(s[i]) - ord('1')
                    ans += abs(i // n - num // n) + abs(i % n - num % n)
            return ans

        if not check(seq):
            return -1
        q = [(f(start), start)]
        dist = {start: 0}
        # A* 主循环：每次弹出估价函数 f + g 最小的状态进行扩展
        while q:
            _, state = heappop(q)
            if state == end:
                return dist[state]
            p1 = state.index('0')
            i, j = p1 // n, p1 % n
            s = list(state)
            for a, b in [[0, -1], [0, 1], [1, 0], [-1, 0]]:
                x, y = i + a, j + b
                if 0 <= x < m and 0 <= y < n:
                    p2 = x * n + y
                    s[p1], s[p2] = s[p2], s[p1]
                    next = ''.join(s)
                    s[p1], s[p2] = s[p2], s[p1]
                    # 若发现更短路径则松弛更新 dist 并重新入堆
                    if next not in dist or dist[next] > dist[state] + 1:
                        dist[next] = dist[state] + 1
                        heappush(q, (dist[next] + f(next), next))
        return -1
