// ============================================================================
// 489. 扫地机器人 - 方法一：深度优先搜索（DFS 回溯）
//
// 【算法思路】
// 未知房间大小与障碍分布，以机器人初始位置为相对原点 (0, 0)、朝上为方向 0，维护已访问坐标集合 vis，清扫当前格并标记已访问。
// 顺时针尝试上、右、下、左四个方向：若目标格未访问且 robot.move() 成功，则递归进入并随后右转两次、前进一步、再右转两次恢复原位与原朝向；每次尝试后右转 90 度切换下一方向。
//
// 【图示推演】
// 方向编码：0=上(-1,0), 1=右(0,1), 2=下(1,0), 3=左(0,-1)
// 在 (0,0) 朝向 0：清理并标记 (0,0)
// k=0 试方向 0 走入 (-1,0) -> 递归清理完毕 -> 掉头(turnRight*2) -> move 回 (0,0) -> 掉头(turnRight*2) 恢复朝向 0
// 随后 turnRight() 转至方向 1，继续尝试右侧格子，直到 4 个方向全部回溯完成
//
// 【复杂度分析】
// 时间复杂度 O(n - m)，空间复杂度 O(n - m)，其中 n 为网格总格数、m 为障碍物格数（每个空单元格最多访问一次，四向探测常数倍开销）。
// ============================================================================

/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * type Robot struct {
 * }
 *
 * // Returns true if the cell in front is open and robot moves into the cell.
 * // Returns false if the cell in front is blocked and robot stays in the current cell.
 * func (robot *Robot) Move() bool {}
 *
 * // Robot will stay in the same cell after calling TurnLeft/TurnRight.
 * // Each turn will be 90 degrees.
 * func (robot *Robot) TurnLeft() {}
 * func (robot *Robot) TurnRight() {}
 *
 * // Clean the current cell.
 * func (robot *Robot) Clean() {}
 */

func cleanRoom(robot *Robot) {
	vis := map[[2]int]bool{}
	dirs := [5]int{-1, 0, 1, 0, -1}
	var dfs func(int, int, int)
	dfs = func(i, j, d int) {
		// 记录当前相对坐标为已访问并清扫该单元格
		vis[[2]int{i, j}] = true
		robot.Clean()
		for k := 0; k < 4; k++ {
			nd := (d + k) % 4
			x, y := i+dirs[nd], j+dirs[nd+1]
			// 未访问且能向前移动时，递归清扫子区域
			if !vis[[2]int{x, y}] && robot.Move() {
				dfs(x, y, nd)
				// 回溯到父格并恢复进入分支前的朝向
				robot.TurnRight()
				robot.TurnRight()
				robot.Move()
				robot.TurnRight()
				robot.TurnRight()
			}
			// 顺时针旋转 90 度切换至下一个待探索方向
			robot.TurnRight()
		}
	}
	dfs(0, 0, 0)
}