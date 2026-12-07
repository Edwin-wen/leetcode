// ============================================================================
// 3568. 清理教室的最少移动 - 方法一：状态压缩 BFS
// 【题目描述】
// 给你一个 m x n 的网格图 classroom，其中一个学生志愿者负责清理散布在教室里的垃圾。网格图中的每个单元格是以下字符之一：
//
// - 'S' ：学生的起始位置
//
// - 'L' ：必须收集的垃圾（收集后，该单元格变为空白）
//
// - 'R' ：重置区域，可以将学生的能量恢复到最大值，无论学生当前的能量是多少（可以多次使用）
//
// - 'X' ：学生无法通过的障碍物
//
// - '.' ：空白空间
//
// 同时给你一个整数 energy，表示学生的最大能量容量。学生从起始位置 'S' 开始，带着 energy 的能量出发。
//
// 每次移动到相邻的单元格（上、下、左或右）会消耗 1 单位能量。如果能量为 0，学生此时只有处在 'R' 格子时可以继续移动，此区域会将能量恢复到 最大 能量值 energy。
//
// 返回收集所有垃圾所需的 最少 移动次数，如果无法完成，返回 -1。
//
// 示例 1：
//
// 输入: classroom = ["S.", "XL"], energy = 2
//
// 输出: 2
//
// 解释:
//
// - 学生从单元格 (0, 0) 开始，带着 2 单位的能量。
//
// - 由于单元格 (1, 0) 有一个障碍物 'X'，学生无法直接向下移动。
//
// - 收集所有垃圾的有效移动序列如下：
//
// - 移动 1：从 (0, 0) → (0, 1)，消耗 1 单位能量，剩余 1 单位。
//
// - 移动 2：从 (0, 1) → (1, 1)，收集垃圾 'L'。
//
// - 学生通过 2 次移动收集了所有垃圾。因此，输出为 2。
//
// 示例 2：
//
// 输入: classroom = ["LS", "RL"], energy = 4
//
// 输出: 3
//
// 解释:
//
// - 学生从单元格 (0, 1) 开始，带着 4 单位的能量。
//
// - 收集所有垃圾的有效移动序列如下：
//
// - 移动 1：从 (0, 1) → (0, 0)，收集第一个垃圾 'L'，消耗 1 单位能量，剩余 3 单位。
//
// - 移动 2：从 (0, 0) → (1, 0)，到达 'R' 重置区域，恢复能量为 4。
//
// - 移动 3：从 (1, 0) → (1, 1)，收集第二个垃圾 'L'。
//
// - 学生通过 3 次移动收集了所有垃圾。因此，输出是 3。
//
// 示例 3：
//
// 输入: classroom = ["L.S", "RXL"], energy = 3
//
// 输出: -1
//
// 解释:
//
// 没有有效路径可以收集所有 'L'。
//
// 提示：
//
// - 1 <= m == classroom.length <= 20
//
// - 1 <= n == classroom[i].length <= 20
//
// - classroom[i][j] 是 'S'、'L'、'R'、'X' 或 '.' 之一
//
// - 1 <= energy <= 50
//
// - 网格图中恰好有 一个 'S'。
//
// - 网格图中 最多 有 10 个 'L' 单元格。
//
// 【算法思路】
// 由于垃圾数量 cnt 较小，可用二进制掩码 mask 表示尚未收集的垃圾集合（初始全 1，收集完为 0）。
// 将状态定义为四元组 (i, j, cur_energy, mask)，使用分层 BFS 按步数扩展：遇到障碍 「X」 跳过，遇到重置点 「R」 恢复满能量 energy，否则能量减 1；遇到垃圾 「L」 则将对应位清零。
// 【图示推演】
// 以 classroom = [「S.」, 「XL」], energy = 2 为例（垃圾 (1,1) 编号 0，初始 mask = 1）：
// 步数 0: 状态 (0, 0, e=2, mask=1)
// 步数 1: (0,0) 向右 -> (0, 1, e=1, mask=1)（向下为 「X」 不可达）
// 步数 2: (0,1) 向下 -> (1, 1, e=0, mask=0)，mask == 0 触发返回，最少移动 2 次。
// 【复杂度分析】
// 时间复杂度：O(m · n · energy · 2^cnt)，每个状态最多入队一次。
// 空间复杂度：O(m · n · energy · 2^cnt)，用于四维访问标记数组与 BFS 队列。
// ============================================================================

func minMoves(classroom []string, energy int) int {
	m, n := len(classroom), len(classroom[0])
	d := make([][]int, m)
	for i := range d {
		d[i] = make([]int, n)
	}
	x, y, cnt := 0, 0, 0
	for i := 0; i < m; i++ {
		row := classroom[i]
		for j := 0; j < n; j++ {
			c := row[j]
			if c == 'S' {
				x, y = i, j
			} else if c == 'L' {
				// 记录每个垃圾格对应的位掩码编号
				d[i][j] = cnt
				cnt++
			}
		}
	}
	if cnt == 0 {
		return 0
	}

	// 构建四维访问标记数组避免状态重复入队
	vis := make([][][][]bool, m)
	for i := range vis {
		vis[i] = make([][][]bool, n)
		for j := range vis[i] {
			vis[i][j] = make([][]bool, energy+1)
			for e := range vis[i][j] {
				vis[i][j][e] = make([]bool, 1<<cnt)
			}
		}
	}
	type state struct {
		i, j, curEnergy, mask int
	}
	// 起点以满能量与全 1 垃圾掩码入队
	q := []state{{x, y, energy, (1 << cnt) - 1}}
	vis[x][y][energy][(1<<cnt)-1] = true
	dirs := []int{-1, 0, 1, 0, -1}
	ans := 0

	for len(q) > 0 {
		t := q
		q = []state{}
		for _, s := range t {
			i, j, curEnergy, mask := s.i, s.j, s.curEnergy, s.mask
			// 未收集垃圾掩码为 0 时直接返回当前步数
			if mask == 0 {
				return ans
			}
			if curEnergy <= 0 {
				continue
			}
			for k := 0; k < 4; k++ {
				nx, ny := i+dirs[k], j+dirs[k+1]
				if nx >= 0 && nx < m && ny >= 0 && ny < n && classroom[nx][ny] != 'X' {
					var nxtEnergy int
					// 移动到重置区域 R 恢复满能量，否则能量减 1
					if classroom[nx][ny] == 'R' {
						nxtEnergy = energy
					} else {
						nxtEnergy = curEnergy - 1
					}
					nxtMask := mask
					if classroom[nx][ny] == 'L' {
						// 到达垃圾格 L 时清除对应掩码位
						nxtMask &= ^(1 << d[nx][ny])
					}
					if !vis[nx][ny][nxtEnergy][nxtMask] {
						vis[nx][ny][nxtEnergy][nxtMask] = true
						q = append(q, state{nx, ny, nxtEnergy, nxtMask})
					}
				}
			}
		}
		ans++
	}
	return -1
}
