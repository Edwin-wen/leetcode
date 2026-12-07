// clang-format off
// ============================================================================
// 489. 扫地机器人 - 方法一：深度优先搜索（DFS 回溯）
//
// 【题目描述】
// 房间中的某个位置上有一个机器人，你需要控制它清扫房间。房间被建模为一个 m x n 的二进制网格，其中 0 表示单元格中有障碍物，1 表示空单元格。
//
// 机器人从一个未知的空单元格开始出发，并且你无法访问网格，但你可以使用给定的 API Robot 控制机器人。
//
// 你的任务是使用机器人清扫整个房间（即清理房间中的每个空单元格）。机器人具有四个给定的API，可以前进、向左转或向右转。每次转弯 90 度。
//
// 当机器人试图移动到一个存在障碍物的单元格时，它的碰撞传感器会检测到障碍物，并停留在当前单元格。
//
// 设计一个算法，使用下述 API 清扫整个房间：
//
// interface Robot {
//  // 若下一个单元格为空，则返回 true ，并移动至该单元格。
//  // 若下一个单元格为障碍物，则返回 false ，并停留在当前单元格。
// boolean move();
//
//  // 在调用 turnLeft/turnRight 后机器人会停留在当前单元格。
//  // 每次转弯 90 度。
// void turnLeft();
// void turnRight();
//
//  // 清理当前单元格。
// void clean();
// }
//
// 注意 扫地机器人的初始方向向上。你可以假定网格的四周都被墙包围。
//
// 自定义测试：
//
// 输入只用于初始化房间和机器人的位置。你需要「盲解」这个问题。换而言之，你必须在对房间和机器人位置一无所知的情况下，只使用 4 个给出的 API 解决问题。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：room = [[1,1,1,1,1,0,1,1],[1,1,1,1,1,0,1,1],[1,0,1,1,1,1,1,1],[0,0,0,1,0,0,0,0],[1,1,1,1,1,1,1,1]], row = 1, col = 3
// 输出：Robot cleaned all rooms.
// 解释：
// 房间内的所有单元格用 0 或 1 填充。
// 0 表示障碍物，1 表示可以通过。
// 机器人从 row=1, col=3 的初始位置出发。
// 在左上角的一行以下，三列以右。
//
// 示例 2：
//
// 输入：room = [[1]], row = 0, col = 0
// 输出：Robot cleaned all rooms.
//
// 提示：
//
// - m == room.length
//
// - n == room[i].length
//
// - 1 <= m <= 100
//
// - 1 <= n <= 200
//
// - room[i][j] 为 0 或 1.
//
// - 0 <= row < m
//
// - 0 <= col < n
//
// - room[row][col] == 1
//
// - 所有空单元格都可以从起始位置出发访问到。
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
// clang-format on

/**
 * // This is the robot's control interface.
 * // You should not implement it, or speculate about its implementation
 * class Robot {
 *   public:
 *     // Returns true if the cell in front is open and robot moves into the cell.
 *     // Returns false if the cell in front is blocked and robot stays in the current cell.
 *     bool move();
 *
 *     // Robot will stay in the same cell after calling turnLeft/turnRight.
 *     // Each turn will be 90 degrees.
 *     void turnLeft();
 *     void turnRight();
 *
 *     // Clean the current cell.
 *     void clean();
 * };
 */

class Solution {
public:
    void cleanRoom(Robot& robot) {
        int dirs[5] = {-1, 0, 1, 0, -1};
        set<pair<int, int>> vis;
        function<void(int, int, int)> dfs = [&](int i, int j, int d) {
            // 清扫当前格并记录相对坐标，防止重复探索
            robot.clean();
            vis.insert({i, j});
            for (int k = 0; k < 4; ++k) {
                int nd = (d + k) % 4;
                int x = i + dirs[nd], y = j + dirs[nd + 1];
                // 仅当目标格未访问且前方无障碍移动成功时递归深入
                if (!vis.count({x, y}) && robot.move()) {
                    dfs(x, y, nd);
                    // 回溯复位：先原地掉头 180 度退回父格，再掉头 180 度恢复原朝向
                    robot.turnRight();
                    robot.turnRight();
                    robot.move();
                    robot.turnRight();
                    robot.turnRight();
                }
                // 顺时针右转 90 度，准备探测下一个方向
                robot.turnRight();
            }
        };
        dfs(0, 0, 0);
    }
};