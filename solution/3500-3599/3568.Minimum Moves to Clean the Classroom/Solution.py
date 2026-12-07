# ============================================================================
# 3568. 清理教室的最少移动 - 方法一：状态压缩 BFS
# 【题目描述】
# 给你一个 m x n 的网格图 classroom，其中一个学生志愿者负责清理散布在教室里的垃圾。网格图中的每个单元格是以下字符之一：
#
# - 'S' ：学生的起始位置
#
# - 'L' ：必须收集的垃圾（收集后，该单元格变为空白）
#
# - 'R' ：重置区域，可以将学生的能量恢复到最大值，无论学生当前的能量是多少（可以多次使用）
#
# - 'X' ：学生无法通过的障碍物
#
# - '.' ：空白空间
#
# 同时给你一个整数 energy，表示学生的最大能量容量。学生从起始位置 'S' 开始，带着 energy 的能量出发。
#
# 每次移动到相邻的单元格（上、下、左或右）会消耗 1 单位能量。如果能量为 0，学生此时只有处在 'R' 格子时可以继续移动，此区域会将能量恢复到 最大 能量值 energy。
#
# 返回收集所有垃圾所需的 最少 移动次数，如果无法完成，返回 -1。
#
# 示例 1：
#
# 输入: classroom = ["S.", "XL"], energy = 2
#
# 输出: 2
#
# 解释:
#
# - 学生从单元格 (0, 0) 开始，带着 2 单位的能量。
#
# - 由于单元格 (1, 0) 有一个障碍物 'X'，学生无法直接向下移动。
#
# - 收集所有垃圾的有效移动序列如下：
#
# - 移动 1：从 (0, 0) → (0, 1)，消耗 1 单位能量，剩余 1 单位。
#
# - 移动 2：从 (0, 1) → (1, 1)，收集垃圾 'L'。
#
# - 学生通过 2 次移动收集了所有垃圾。因此，输出为 2。
#
# 示例 2：
#
# 输入: classroom = ["LS", "RL"], energy = 4
#
# 输出: 3
#
# 解释:
#
# - 学生从单元格 (0, 1) 开始，带着 4 单位的能量。
#
# - 收集所有垃圾的有效移动序列如下：
#
# - 移动 1：从 (0, 1) → (0, 0)，收集第一个垃圾 'L'，消耗 1 单位能量，剩余 3 单位。
#
# - 移动 2：从 (0, 0) → (1, 0)，到达 'R' 重置区域，恢复能量为 4。
#
# - 移动 3：从 (1, 0) → (1, 1)，收集第二个垃圾 'L'。
#
# - 学生通过 3 次移动收集了所有垃圾。因此，输出是 3。
#
# 示例 3：
#
# 输入: classroom = ["L.S", "RXL"], energy = 3
#
# 输出: -1
#
# 解释:
#
# 没有有效路径可以收集所有 'L'。
#
# 提示：
#
# - 1 <= m == classroom.length <= 20
#
# - 1 <= n == classroom[i].length <= 20
#
# - classroom[i][j] 是 'S'、'L'、'R'、'X' 或 '.' 之一
#
# - 1 <= energy <= 50
#
# - 网格图中恰好有 一个 'S'。
#
# - 网格图中 最多 有 10 个 'L' 单元格。
#
# 【算法思路】
# 由于垃圾数量 cnt 较小，可用二进制掩码 mask 表示尚未收集的垃圾集合（初始全 1，收集完为 0）。
# 将状态定义为四元组 (i, j, cur_energy, mask)，使用分层 BFS 按步数扩展：遇到障碍 「X」 跳过，遇到重置点 「R」 恢复满能量 energy，否则能量减 1；遇到垃圾 「L」 则将对应位清零。
# 【图示推演】
# 以 classroom = [「S.」, 「XL」], energy = 2 为例（垃圾 (1,1) 编号 0，初始 mask = 1）：
# 步数 0: 状态 (0, 0, e=2, mask=1)
# 步数 1: (0,0) 向右 -> (0, 1, e=1, mask=1)（向下为 「X」 不可达）
# 步数 2: (0,1) 向下 -> (1, 1, e=0, mask=0)，mask == 0 触发返回，最少移动 2 次。
# 【复杂度分析】
# 时间复杂度：O(m · n · energy · 2^cnt)，每个状态最多入队一次。
# 空间复杂度：O(m · n · energy · 2^cnt)，用于四维访问标记数组与 BFS 队列。
# ============================================================================

class Solution:
    def minMoves(self, classroom: list[str], energy: int) -> int:
        m, n = len(classroom), len(classroom[0])
        d = [[0] * n for _ in range(m)]
        x = y = cnt = 0
        for i, row in enumerate(classroom):
            for j, c in enumerate(row):
                if c == "S":
                    x, y = i, j
                elif c == "L":
                    # 为每个垃圾位置分配递增编号
                    d[i][j] = cnt
                    cnt += 1
        if cnt == 0:
            return 0
        # 四维访问表记录已访问的 (行, 列, 能量, 垃圾掩码) 状态
        vis = [
            [[[False] * (1 << cnt) for _ in range(energy + 1)] for _ in range(n)]
            for _ in range(m)
        ]
        # 起点状态入队，初始掩码全 1 表示所有垃圾均未收集
        q = [(x, y, energy, (1 << cnt) - 1)]
        vis[x][y][energy][(1 << cnt) - 1] = True
        dirs = (-1, 0, 1, 0, -1)
        ans = 0
        while q:
            t = q
            q = []
            for i, j, cur_energy, mask in t:
                # 掩码归零说明全部垃圾已清理，返回当前步数
                if mask == 0:
                    return ans
                if cur_energy <= 0:
                    continue
                for k in range(4):
                    x, y = i + dirs[k], j + dirs[k + 1]
                    if 0 <= x < m and 0 <= y < n and classroom[x][y] != "X":
                        nxt_energy = (
                            # 进入重置格 R 恢复满能量，否则能量减 1
                            energy if classroom[x][y] == "R" else cur_energy - 1
                        )
                        nxt_mask = mask
                        if classroom[x][y] == "L":
                            # 进入垃圾格 L 时清除对应掩码位
                            nxt_mask &= ~(1 << d[x][y])
                        if not vis[x][y][nxt_energy][nxt_mask]:
                            vis[x][y][nxt_energy][nxt_mask] = True
                            q.append((x, y, nxt_energy, nxt_mask))
            ans += 1
        return -1
