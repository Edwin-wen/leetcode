// ============================================================================
// 749. 隔离病毒 - 方法一：多轮 DFS 连通块分析 + 模拟扩散
//
// 【题目描述】
// 病毒扩散得很快，现在你的任务是尽可能地通过安装防火墙来隔离病毒。
//
// 假设世界由 m x n 的二维矩阵 isInfected 组成， isInfected[i][j] == 0 表示该区域未感染病毒，而 isInfected[i][j] == 1 表示该区域已感染病毒。可以在任意 2 个相邻单元之间的共享边界上安装一个防火墙（并且只有一个防火墙）。
//
// 每天晚上，病毒会从被感染区域向相邻未感染区域扩散，除非被防火墙隔离。现由于资源有限，每天你只能安装一系列防火墙来隔离其中一个被病毒感染的区域（一个区域或连续的一片区域），且该感染区域对未感染区域的威胁最大且 保证唯一 。
//
// 你需要努力使得最后有部分区域不被病毒感染，如果可以成功，那么返回需要使用的防火墙个数; 如果无法实现，则返回在世界被病毒全部感染时已安装的防火墙个数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: isInfected = [[0,1,0,0,0,0,0,1],[0,1,0,0,0,0,0,1],[0,0,0,0,0,0,0,1],[0,0,0,0,0,0,0,0]]
// 输出: 10
// 解释:一共有两块被病毒感染的区域。
// 在第一天，添加 5 墙隔离病毒区域的左侧。病毒传播后的状态是:
// [图示见题面]
// 第二天，在右侧添加 5 个墙来隔离病毒区域。此时病毒已经被完全控制住了。
// [图示见题面]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: isInfected = [[1,1,1],[1,0,1],[1,1,1]]
// 输出: 4
// 解释: 虽然只保存了一个小区域，但却有四面墙。
// 注意，防火墙只建立在两个不同区域的共享边界上。
//
// 示例 3:
//
// 输入: isInfected = [[1,1,1,0,0,0,0,0,0],[1,0,1,0,1,1,1,1,1],[1,1,1,0,0,0,0,0,0]]
// 输出: 13
// 解释: 在隔离右边感染区域后，隔离左边病毒区域只需要 2 个防火墙。
//
// 提示:
//
// - m == isInfected.length
//
// - n == isInfected[i].length
//
// - 1 <= m, n <= 50
//
// - isInfected[i][j] is either 0 or 1
//
// - 在整个描述的过程中，总有一个相邻的病毒区域，它将在下一轮 严格地感染更多未受污染的方块
//
// 【算法思路】
// 按天模拟病毒扩散与围墙隔离过程，用网格状态区分：0 未感染、1 活跃感染、-1 已被防火墙永久隔离。
// 每一天执行以下步骤：
// 1. 通过 DFS 找出所有活跃病毒（值为 1）连通块 areas[t]，同时统计隔离该连通块所需的防火墙数 c[t]（即面向值为 0 邻格的共享边数），以及该块下一晚将感染的去重未感染格子集合 boundaries[t]。
// 2. 若不存在活跃连通块则结束；否则找出 boundaries[idx].size() 最大（威胁最大）的连通块 idx，将 c[idx] 累加到总墙数 ans，并把该连通块格子标记为 -1（已隔离）。
// 3. 其余未被隔离的活跃连通块向四周值为 0 的相邻格子扩散一圈（置为 1），随后进入下一天。
//
// 【图示推演】
// 示例 2: grid = [[1,1,1],[1,0,1],[1,1,1]]
// 第 1 天: 仅 1 个环状活跃连通块，面向中心 0 有 4 条共享边 (c[0]=4, boundaries={(1,1)})
// 选该唯一连通块封墙: ans += 4, 全部 1 改为 -1
// 第 2 天: 无活跃病毒连通块 -> 循环终止，返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n * (m + n))（最多进行 O(m + n) 轮模拟，每轮全图遍历复杂度 O(mn)），空间复杂度 O(mn)。
// ============================================================================

func containVirus(isInfected [][]int) int {
	m, n := len(isInfected), len(isInfected[0])
	ans := 0
	dirs := []int{-1, 0, 1, 0, -1}
	max := func(boundaries []map[int]bool) int {
		idx := 0
		mx := len(boundaries[0])
		for i, v := range boundaries {
			t := len(v)
			if mx < t {
				mx = t
				idx = i
			}
		}
		return idx
	}

	for {
		vis := make([][]bool, m)
		for i := range vis {
			vis[i] = make([]bool, n)
		}
		areas := []map[int]bool{}
		boundaries := []map[int]bool{}
		c := []int{}

		var dfs func(i, j int)
		dfs = func(i, j int) {
			vis[i][j] = true
			idx := len(areas) - 1
			areas[idx][i*n+j] = true
			for k := 0; k < 4; k++ {
				x, y := i+dirs[k], j+dirs[k+1]
				if x >= 0 && x < m && y >= 0 && y < n {
					if isInfected[x][y] == 1 && !vis[x][y] {
						dfs(x, y)
					// 对每个与病毒相邻的 0 格子，增加 1 面防火墙计数并将该格并入威胁集合
					} else if isInfected[x][y] == 0 {
						c[idx]++
						boundaries[idx][x*n+y] = true
					}
				}
			}
		}

		for i, row := range isInfected {
			for j, v := range row {
				if v == 1 && !vis[i][j] {
					areas = append(areas, map[int]bool{})
					boundaries = append(boundaries, map[int]bool{})
					c = append(c, 0)
					dfs(i, j)
				}
			}
		}
		if len(areas) == 0 {
			break
		}
		// 找到待感染边界集合最大的病毒区域索引 idx
		idx := max(boundaries)
		ans += c[idx]
		for t, area := range areas {
			if t == idx {
				for v := range area {
					i, j := v/n, v%n
					// 将该区域全部置为 -1 完成隔离，避免后续继续扩散
					isInfected[i][j] = -1
				}
			} else {
				for v := range area {
					i, j := v/n, v%n
					for k := 0; k < 4; k++ {
						x, y := i+dirs[k], j+dirs[k+1]
						// 未隔离区域向周围安全格扩散，将邻近 0 标记为 1
						if x >= 0 && x < m && y >= 0 && y < n && isInfected[x][y] == 0 {
							isInfected[x][y] = 1
						}
					}
				}
			}
		}

	}
	return ans
}