# ============================================================================
# 864. 获取所有钥匙的最短路径 - 方法一：状态压缩 + BFS
# 【算法思路】
# 钥匙数量 k 满足 1 <= k <= 6，可用 k 位二进制掩码 state 表示当前已收集到的钥匙集合，三元组 (i, j, state) 唯一刻画搜索状态。
# 先扫描网格定位起点 「@」 坐标 (si, sj) 并统计总钥匙数 k，将 (si, sj, 0) 入队并标记 vis[si][sj][0] = true。
# BFS 按层向外扩展四个方向：遇墙 「#」 或遇锁但对应二进制位尚未置 1 时跳过；若踩到小写字母钥匙则将其置入新掩码 nxt，未访问过的 (x, y, nxt) 入队。首次出队 state == (1 << k) - 1 时返回步数。
#
# 【图示推演】
# grid = [「@.a..」, 「###.#」, 「b.A.B」], k = 2 (a─>bit0, b─>bit1, 目标 11=3)
# 步 0: (0,0,00) 起点
# 步 2: (0,2,01) 拾得钥匙 「a」
# 步 4: (2,2,01) 持 「a」 通过锁 「A」
# 步 6: (2,0,11) 到达 「b」 拾得全部钥匙 ─> 等价最短步数按层返回
# （注：实际示例 1 从 (0,2) 往左返或绕行，最优 8 步返回）
#
# 【复杂度分析】
# 时间复杂度：O(m * n * 2^k)，网格尺寸 m * n，最多有 2^k 种钥匙组合状态。
# 空间复杂度：O(m * n * 2^k)，用于三维访问数组 vis 与 BFS 队列。
# ============================================================================

class Solution:
    def shortestPathAllKeys(self, grid: list[str]) -> int:
        m, n = len(grid), len(grid[0])
        # 定位起点坐标 (si, sj) 并统计网格中钥匙总数 k
        si, sj = next((i, j) for i in range(m) for j in range(n) if grid[i][j] == '@')
        k = sum(v.islower() for row in grid for v in row)
        dirs = (-1, 0, 1, 0, -1)
        q = deque([(si, sj, 0)])
        vis = {(si, sj, 0)}
        ans = 0
        while q:
            for _ in range(len(q)):
                i, j, state = q.popleft()
                # 当掩码低 k 位全为 1 时集齐全部钥匙，直接返回步数
                if state == (1 << k) - 1:
                    return ans

                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    nxt = state
                    if 0 <= x < m and 0 <= y < n:
                        c = grid[x][y]
                        if (
                            # 遇到墙体或未解锁的大写字母门则跳过该方向
                            c == '#'
                            or c.isupper()
                            and (state & (1 << (ord(c) - ord('A')))) == 0
                        ):
                            continue
                        # 踩到小写钥匙则将对应位合并至新状态掩码 nxt
                        if c.islower():
                            nxt |= 1 << (ord(c) - ord('a'))
                        if (x, y, nxt) not in vis:
                            vis.add((x, y, nxt))
                            q.append((x, y, nxt))
            ans += 1
        return -1
