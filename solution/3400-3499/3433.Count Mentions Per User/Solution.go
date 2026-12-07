// ============================================================================
// 3433. 统计用户被提及情况 - 方法一：排序 + 模拟
//
// 【算法思路】
// 先将所有事件按时间戳升序排序；时间戳相同时，因为状态变更需先于消息生效，利用 「OFFLINE」 与 「MESSAGE」 第 3 个字符 ('F' < 'S') 使 OFFLINE 排在 MESSAGE 之前。
// 维护数组 online_t[i] 记录用户 i 下一次在线的时刻（初始为 0），并用懒标记 lazy 统一累计 ALL 事件次数，避免每次 ALL 都遍历全部用户。
// 顺序模拟：OFFLINE 更新 online_t[uid] = cur + 60；ALL 令 lazy++；HERE 遍历所有满足 online_t[i] <= cur 的在线用户加一；具名提及解析 id 后逐个加一；最后将 lazy 统一加到每个用户。
//
// 【图示推演】
// 排序与模拟流程:
//   events 按 (int(timestamp), etype[2]) 排序 -> 同刻 OFFLINE 先于 MESSAGE
//   OFFLINE(t, u) -> online_t[u] = t + 60
//   MESSAGE(t, ALL) -> lazy += 1（末尾统一叠加）
//   MESSAGE(t, HERE) -> 对所有 online_t[i] <= t 的用户 ans[i] += 1
//   MESSAGE(t, id...) -> 解析每个 id 累加 ans[uid] += 1
//
// 【复杂度分析】
// 时间复杂度：O(m log m + m * n + L)，其中 m 为事件数，n 为用户数，L 为提及字符串总长度。
// 空间复杂度：O(n)，用于存储结果数组与在线时间数组。
// ============================================================================

func countMentions(numberOfUsers int, events [][]string) []int {
	// 按时间戳升序排序，同刻使 OFFLINE 优先于 MESSAGE
	sort.Slice(events, func(i, j int) bool {
		x, _ := strconv.Atoi(events[i][1])
		y, _ := strconv.Atoi(events[j][1])
		if x == y {
			return events[i][0][2] < events[j][0][2]
		}
		return x < y
	})

	ans := make([]int, numberOfUsers)
	onlineT := make([]int, numberOfUsers)
	lazy := 0

	for _, e := range events {
		etype := e[0]
		cur, _ := strconv.Atoi(e[1])
		s := e[2]

		if etype[0] == 'O' {
			userID, _ := strconv.Atoi(s)
			// 离线事件：记录该用户重新上线时刻为 cur + 60
			onlineT[userID] = cur + 60
		} else if s[0] == 'A' {
			// ALL 提及使用懒标记累加，末尾统一加到所有用户
			lazy++
		} else if s[0] == 'H' {
			for i := 0; i < numberOfUsers; i++ {
				// HERE 提及：遍历并累加当前已上线用户的提及次数
				if onlineT[i] <= cur {
					ans[i]++
				}
			}
		} else {
			mentions := strings.Split(s, " ")
			for _, m := range mentions {
				userID, _ := strconv.Atoi(m[2:])
				ans[userID]++
			}
		}
	}

	if lazy > 0 {
		for i := 0; i < numberOfUsers; i++ {
			ans[i] += lazy
		}
	}

	return ans
}
