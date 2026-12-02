# ============================================================================
# 752. 打开转盘锁 - 方法一：朴素 BFS
# 【算法思路】
# 将四位转盘锁的每个状态看作图中的一个节点，每次将任意一位数字加 1 或减 1（0 与 9 环形相连）可视为向 8 个相邻状态连边，求从 「0000」 到 target 的最少旋转次数即无权图最短路问题。
# 使用广度优先搜索（BFS）按层扩展状态：先将所有死亡数字 deadends 放入哈希集合 s 中充当已访问标记，若起点 「0000」 在 s 中则直接无解返回 -1，若目标即 「0000」 则返回 0。每层扩展时步数加 1，首次到达 target 时即得到最小旋转次数。
# 【图示推演】
# 以 deadends = [「8888」], target = 「0009」 为例：
# 第 0 层队列：[「0000」]，已访问 = {「8888」, 「0000」}
# 第 1 层扩展 「0000」 的 8 个邻居：
#   「9000」, 「1000」, 「0900」, 「0100」, 「0090」, 「0010」, 「0009」, 「0001」
#   命中 target = 「0009」，返回层数 ans = 1。
# 【复杂度分析】
# 时间复杂度：O(b^d * d^2 + m * d)，其中 b = 10 为进制，d = 4 为拨轮位数，m 为 deadends 长度。
# 空间复杂度：O(b^d * d + m * d)，哈希集合与队列最多存储 10^4 个长度为 4 的状态字符串。
# ============================================================================

class Solution:
    def openLock(self, deadends: list[str], target: str) -> int:
        def next(s):
            res = []
            s = list(s)
            for i in range(4):
                c = s[i]
                # 将第 i 位拨轮向下拨动一格（0 -> 9）
                s[i] = '9' if c == '0' else str(int(c) - 1)
                res.append(''.join(s))
                s[i] = '0' if c == '9' else str(int(c) + 1)
                res.append(''.join(s))
                s[i] = c
            return res

        if target == '0000':
            return 0
        s = set(deadends)
        if '0000' in s:
            return -1
        q = deque(['0000'])
        s.add('0000')
        ans = 0
        while q:
            # 进入下一层搜索，旋转次数加 1
            ans += 1
            for _ in range(len(q)):
                p = q.popleft()
                for t in next(p):
                    if t == target:
                        return ans
                    # 未访问且不在死亡集合中的状态入队
                    if t not in s:
                        q.append(t)
                        s.add(t)
        return -1
