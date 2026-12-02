// ============================================================================
// 864. 获取所有钥匙的最短路径 - 方法一：状态压缩 + BFS
// 【算法思路】
// 钥匙数量 k 满足 1 <= k <= 6，可用 k 位二进制掩码 state 表示当前已收集到的钥匙集合，三元组 (i, j, state) 唯一刻画搜索状态。
// 先扫描网格定位起点 「@」 坐标 (si, sj) 并统计总钥匙数 k，将 (si, sj, 0) 入队并标记 vis[si][sj][0] = true。
// BFS 按层向外扩展四个方向：遇墙 「#」 或遇锁但对应二进制位尚未置 1 时跳过；若踩到小写字母钥匙则将其置入新掩码 nxt，未访问过的 (x, y, nxt) 入队。首次出队 state == (1 << k) - 1 时返回步数。
//
// 【图示推演】
// grid = [「@.a..」, 「###.#」, 「b.A.B」], k = 2 (a─>bit0, b─>bit1, 目标 11=3)
// 步 0: (0,0,00) 起点
// 步 2: (0,2,01) 拾得钥匙 「a」
// 步 4: (2,2,01) 持 「a」 通过锁 「A」
// 步 6: (2,0,11) 到达 「b」 拾得全部钥匙 ─> 等价最短步数按层返回
// （注：实际示例 1 从 (0,2) 往左返或绕行，最优 8 步返回）
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 2^k)，网格尺寸 m * n，最多有 2^k 种钥匙组合状态。
// 空间复杂度：O(m * n * 2^k)，用于三维访问数组 vis 与 BFS 队列。
// ============================================================================

func shortestPathAllKeys(grid []string) int {
	m, n := len(grid), len(grid[0])
	var k, si, sj int
	for i, row := range grid {
		for j, c := range row {
			// 统计小写钥匙数目 k 并记录起点 「@」 坐标
			if c >= 'a' && c <= 'z' {
				k++
			} else if c == '@' {
				si, sj = i, j
			}
		}
	}
	type tuple struct{ i, j, state int }
	q := []tuple{tuple{si, sj, 0}}
	vis := map[tuple]bool{tuple{si, sj, 0}: true}
	dirs := []int{-1, 0, 1, 0, -1}
	ans := 0
	for len(q) > 0 {
		for t := len(q); t > 0; t-- {
			p := q[0]
			q = q[1:]
			i, j, state := p.i, p.j, p.state
			// 收集到全部钥匙（低 k 位全为 1），返回当前最短步数
			if state == 1<<k-1 {
				return ans
			}
			for h := 0; h < 4; h++ {
				x, y := i+dirs[h], j+dirs[h+1]
				if x >= 0 && x < m && y >= 0 && y < n {
					c := grid[x][y]
					// 拦截墙壁 「#」 以及缺少对应钥匙的大写门锁
					if c == '#' || (c >= 'A' && c <= 'Z' && (state>>(c-'A')&1 == 0)) {
						continue
					}
					nxt := state
					// 若踏上钥匙格则更新状态掩码的对应二进制位
					if c >= 'a' && c <= 'z' {
						nxt |= 1 << (c - 'a')
					}
					if !vis[tuple{x, y, nxt}] {
						vis[tuple{x, y, nxt}] = true
						q = append(q, tuple{x, y, nxt})
					}
				}
			}
		}
		ans++
	}
	return -1
}
