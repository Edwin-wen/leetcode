# ============================================================================
# 489. 扫地机器人 - 方法一：深度优先搜索（DFS 回溯）
#
# 【算法思路】
# 未知房间大小与障碍分布，以机器人初始位置为相对原点 (0, 0)、朝上为方向 0，维护已访问坐标集合 vis，清扫当前格并标记已访问。
# 顺时针尝试上、右、下、左四个方向：若目标格未访问且 robot.move() 成功，则递归进入并随后右转两次、前进一步、再右转两次恢复原位与原朝向；每次尝试后右转 90 度切换下一方向。
#
# 【图示推演】
# 方向编码：0=上(-1,0), 1=右(0,1), 2=下(1,0), 3=左(0,-1)
# 在 (0,0) 朝向 0：清理并标记 (0,0)
# k=0 试方向 0 走入 (-1,0) -> 递归清理完毕 -> 掉头(turnRight*2) -> move 回 (0,0) -> 掉头(turnRight*2) 恢复朝向 0
# 随后 turnRight() 转至方向 1，继续尝试右侧格子，直到 4 个方向全部回溯完成
#
# 【复杂度分析】
# 时间复杂度 O(n - m)，空间复杂度 O(n - m)，其中 n 为网格总格数、m 为障碍物格数（每个空单元格最多访问一次，四向探测常数倍开销）。
# ============================================================================

# """
# This is the robot's control interface.
# You should not implement it, or speculate about its implementation
# """
# class Robot:
#    def move(self):
#        """
#        Returns true if the cell in front is open and robot moves into the cell.
#        Returns false if the cell in front is blocked and robot stays in the current cell.
#        :rtype bool
#        """
#
#    def turnLeft(self):
#        """
#        Robot will stay in the same cell after calling turnLeft/turnRight.
#        Each turn will be 90 degrees.
#        :rtype void
#        """
#
#    def turnRight(self):
#        """
#        Robot will stay in the same cell after calling turnLeft/turnRight.
#        Each turn will be 90 degrees.
#        :rtype void
#        """
#
#    def clean(self):
#        """
#        Clean the current cell.
#        :rtype void
#        """


class Solution:
    def cleanRoom(self, robot):
        """
        :type robot: Robot
        :rtype: None
        """

        def dfs(i, j, d):
            # 标记当前相对坐标已访问并调用 clean 清扫
            vis.add((i, j))
            robot.clean()
            for k in range(4):
                nd = (d + k) % 4
                x, y = i + dirs[nd], j + dirs[nd + 1]
                # 若新坐标未访问且前方通路，则移动进入并递归搜索
                if (x, y) not in vis and robot.move():
                    dfs(x, y, nd)
                    # 通过两次右转、退回一步、再两次右转还原现场
                    robot.turnRight()
                    robot.turnRight()
                    robot.move()
                    robot.turnRight()
                    robot.turnRight()
                # 顺时针右转 90 度尝试下一方向
                robot.turnRight()

        dirs = (-1, 0, 1, 0, -1)
        vis = set()
        dfs(0, 0, 0)
