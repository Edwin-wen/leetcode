// ============================================================================
// 3279. 活塞占据的最大总区域 - 方法一：差分事件扫描
// 【题目描述】
// 一台旧车的引擎中有一些活塞，我们想要计算活塞 下方 的 最大 区域。
//
// 给定：
//
// - 一个整数 height，表示活塞 最大 可到达的高度。
//
// - 一个整数数组 positions，其中 positions[i] 是活塞 i 的当前位置，等于其 下方 的当前区域。
//
// - 一个字符串 directions，其中 directions[i] 是活塞 i 的当前移动方向，'U' 表示向上，'D' 表示向下。
//
// 每一秒：
//
// - 每个活塞向它的当前方向移动 1 单位。即如果方向向上，positions[i] 增加 1。
//
// - 如果一个活塞到达了其中一个终点，即 positions[i] == 0 或 positions[i] == height，它的方向将会改变。
//
// 返回所有活塞下方的最大可能区域。
//
// 示例 1：
//
// 输入：height = 5, positions = [2,5], directions = "UD"
//
// 输出：7
//
// 解释：
//
// 当前活塞的位置下方区域最大。
//
// 示例 2：
//
// 输入：height = 6, positions = [0,0,6,3], directions = "UUDU"
//
// 输出：15
//
// 解释：
//
// 三秒后，活塞将会位于 [3, 3, 3, 6]，此时下方区域最大。
//
// 提示：
//
// - 1 <= height <= 10^6
//
// - 1 <= positions.length == directions.length <= 10^5
//
// - 0 <= positions[i] <= height
//
// - directions[i] 为 'U' 或 'D'。
//
// 【算法思路】
// 每个活塞在 [0, height] 间以速度 +1 或 -1 周期性往返（周期 2 * height），所有活塞位置之和 res 随时间 t 呈分段线性变化，斜率 diff 为当前向上活塞数减去向下活塞数。
// 斜率只在活塞撞到顶部 height 或底部 0 时发生 +-2 的跳变。将一个完整周期 (0, 2*height] 内每个活塞的两次转向时刻及斜率变化量记录到有序映射 delta 中，按时间顺序扫描所有事件点即可线性更新面积并取最大值。
// 【图示推演】
// 示例: height = 6, positions = [0,0,6,3], directions = 「UUDU」
// t=0: res=9, diff=+2 (3个U, 1个D)
// 事件: t=3(pos=3撞顶 diff-2), t=6(pos=0,0撞顶-4, pos=6撞底+2)...
// 扫到 t=3: res = 9 + (3-0)*2 = 15, 更新 diff=0 -> 当前最大 ans=15
// 后续事件面积均不超过 15，最终返回 15
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为活塞数量。
// ============================================================================

func maxArea(height int, positions []int, directions string) int64 {
	// delta[t] 记录时刻 t 的总速度变化量
	delta := make(map[int]int)
	diff := 0
	var res int64 = 0
	for i, pos := range positions {
		dir := directions[i]
		res += int64(pos)

		if dir == 'U' {
			diff++
			// 向上活塞分别在 height-pos 撞顶、2*height-pos 撞底转向
			delta[height-pos] -= 2
			delta[height*2-pos] += 2
		} else {
			diff--
			// 向下活塞分别在 pos 撞底、height+pos 撞顶转向
			delta[pos] += 2
			delta[height+pos] -= 2
		}
	}
	ans := res
	pre := 0
	keys := make([]int, 0, len(delta))
	for key := range delta {
		keys = append(keys, key)
	}
	// 按事件发生的时间升序排序
	sort.Ints(keys)
	for _, cur := range keys {
		d := delta[cur]
		// 按当前恒定速度 diff 推进到时刻 cur 并更新面积
		res += int64(cur-pre) * int64(diff)
		pre = cur
		diff += d
		ans = max(ans, res)
	}
	return ans
}
