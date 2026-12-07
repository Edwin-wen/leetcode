// ============================================================================
// 2069. 模拟行走机器人 II - 方法一：分类讨论
// 【题目描述】
// 给你一个在 XY 平面上的 width x height 的网格图，左下角 的格子为 (0, 0) ，右上角 的格子为 (width - 1, height - 1) 。网格图中相邻格子为四个基本方向之一（"North"，"East"，"South" 和 "West"）。一个机器人 初始 在格子 (0, 0) ，方向为 "East" 。
//
// 机器人可以根据指令移动指定的 步数 。每一步，它可以执行以下操作。
//
// - 沿着当前方向尝试 往前一步 。
//
// - 如果机器人下一步将到达的格子 超出了边界 ，机器人会 逆时针 转 90 度，然后再尝试往前一步。
//
// 如果机器人完成了指令要求的移动步数，它将停止移动并等待下一个指令。
//
// 请你实现 Robot 类：
//
// - Robot(int width, int height) 初始化一个 width x height 的网格图，机器人初始在 (0, 0) ，方向朝 "East" 。
//
// - void step(int num) 给机器人下达前进 num 步的指令。
//
// - int[] getPos() 返回机器人当前所处的格子位置，用一个长度为 2 的数组 [x, y] 表示。
//
// - String getDir() 返回当前机器人的朝向，为 "North" ，"East" ，"South" 或者 "West" 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["Robot", "step", "step", "getPos", "getDir", "step", "step", "step", "getPos", "getDir"]
// [[6, 3], [2], [2], [], [], [2], [1], [4], [], []]
// 输出：
// [null, null, null, [4, 0], "East", null, null, null, [1, 2], "West"]
//
// 解释：
// Robot robot = new Robot(6, 3); // 初始化网格图，机器人在 (0, 0) ，朝东。
// robot.step(2); // 机器人朝东移动 2 步，到达 (2, 0) ，并朝东。
// robot.step(2); // 机器人朝东移动 2 步，到达 (4, 0) ，并朝东。
// robot.getPos(); // 返回 [4, 0]
// robot.getDir(); // 返回 "East"
// robot.step(2); // 朝东移动 1 步到达 (5, 0) ，并朝东。
//  // 下一步继续往东移动将出界，所以逆时针转变方向朝北。
//  // 然后，往北移动 1 步到达 (5, 1) ，并朝北。
// robot.step(1); // 朝北移动 1 步到达 (5, 2) ，并朝 北 （不是朝西）。
// robot.step(4); // 下一步继续往北移动将出界，所以逆时针转变方向朝西。
//  // 然后，移动 4 步到 (1, 2) ，并朝西。
// robot.getPos(); // 返回 [1, 2]
// robot.getDir(); // 返回 "West"
//
// 提示：
//
// - 2 <= width, height <= 100
//
// - 1 <= num <= 10^5
//
// - step ，getPos 和 getDir 总共 调用次数不超过 10^4 次。
//
// 【算法思路】
// 机器人只在 width x height 网格的外圈边界上逆时针循环移动，记 mx = width - 1, my = height - 1，
// 一圈总步数（周长）为 p = 2 * mx + 2 * my。每次 step(num) 只需将累计步数 cur = (cur + num) % p 并标记 moved = true。
// 查询位置和朝向时，根据 cur 落在四条边中的哪一段直接计算坐标与方向：
// 特别地，未移动过时在 (0, 0) 朝向 East；若已移动过且 cur == 0（回到原点），则是从西边向下走回原点，朝向为 South。
// 【图示推演】
// 以 width = 6, height = 3 为例: mx = 5, my = 2, 周长 p = 14
// 下边 (East):  d ∈ [0, 5]   -> 坐标 (d, 0)，d=0 且已移动时朝 South
// 右边 (North): d ∈ (5, 7]   -> 坐标 (5, d-5)
// 上边 (West):  d ∈ (7, 12]  -> 坐标 (5-(d-7), 2)
// 左边 (South): d ∈ (12, 14) -> 坐标 (0, 2-(d-12))
// 【复杂度分析】
// 时间复杂度：初始化、step、getPos、getDir 均为 O(1)。
// 空间复杂度：O(1)，仅维护常数个状态变量。
// ============================================================================

class Robot {
    private mx: number;
    private my: number;
    private p: number;
    private cur: number;
    private moved: boolean;

    constructor(width: number, height: number) {
        this.mx = width - 1;
        this.my = height - 1;
        // 计算外圈循环周期 p = 2 * mx + 2 * my
        this.p = 2 * this.mx + 2 * this.my;
        this.cur = 0;
        this.moved = false;
    }

    step(num: number): void {
        this.moved = true;
        // 标记已移动并将累计步数对周期 p 取模
        this.cur = (this.cur + num) % this.p;
    }

    getPos(): number[] {
        const d = this.cur;
        const mx = this.mx,
            my = this.my;

        // 按四条边界区间将一维位置 d 转换为 [x, y] 坐标
        if (0 <= d && d <= mx) {
            return [d, 0];
        }
        if (mx < d && d <= mx + my) {
            return [mx, d - mx];
        }
        if (mx + my < d && d <= 2 * mx + my) {
            return [mx - (d - (mx + my)), my];
        }
        return [0, my - (d - (2 * mx + my))];
    }

    getDir(): string {
        const d = this.cur;
        const mx = this.mx,
            my = this.my;

        // 特判未移动过朝 East，移动后 d == 0 时朝 South
        if (!this.moved) {
            return 'East';
        }
        if (1 <= d && d <= mx) {
            return 'East';
        } else if (mx < d && d <= mx + my) {
            return 'North';
        } else if (mx + my < d && d <= 2 * mx + my) {
            return 'West';
        }
        return 'South';
    }
}

/**
 * Your Robot object will be instantiated and called as such:
 * var obj = new Robot(width, height)
 * obj.step(num)
 * var param_2 = obj.getPos()
 * var param_3 = obj.getDir()
 */
