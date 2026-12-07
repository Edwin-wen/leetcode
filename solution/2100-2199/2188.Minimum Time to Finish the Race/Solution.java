// clang-format off
// ============================================================================
// 2188. 完成比赛的最少时间 - 方法一：预处理 + 动态规划
// 【题目描述】
// 给你一个下标从 0 开始的二维整数数组 tires ，其中 tires[i] = [f_i, r_i] 表示第 i 种轮胎如果连续使用，第 x 圈需要耗时 f_i * r_i^(x-1) 秒。
//
// - 比方说，如果 f_i = 3 且 r_i = 2 ，且一直使用这种类型的同一条轮胎，那么该轮胎完成第 1 圈赛道耗时 3 秒，完成第 2 圈耗时 3 * 2 = 6 秒，完成第 3 圈耗时 3 * 2^2 = 12 秒，依次类推。
//
// 同时给你一个整数 changeTime 和一个整数 numLaps 。
//
// 比赛总共包含 numLaps 圈，你可以选择 任意 一种轮胎开始比赛。每一种轮胎都有 无数条 。每一圈后，你可以选择耗费 changeTime 秒 换成 任意一种轮胎（也可以换成当前种类的新轮胎）。
//
// 请你返回完成比赛需要耗费的 最少 时间。
//
// 示例 1：
//
// 输入：tires = [[2,3],[3,4]], changeTime = 5, numLaps = 4
// 输出：21
// 解释：
// 第 1 圈：使用轮胎 0 ，耗时 2 秒。
// 第 2 圈：继续使用轮胎 0 ，耗时 2 * 3 = 6 秒。
// 第 3 圈：耗费 5 秒换一条新的轮胎 0 ，然后耗时 2 秒完成这一圈。
// 第 4 圈：继续使用轮胎 0 ，耗时 2 * 3 = 6 秒。
// 总耗时 = 2 + 6 + 5 + 2 + 6 = 21 秒。
// 完成比赛的最少时间为 21 秒。
//
// 示例 2：
//
// 输入：tires = [[1,10],[2,2],[3,4]], changeTime = 6, numLaps = 5
// 输出：25
// 解释：
// 第 1 圈：使用轮胎 1 ，耗时 2 秒。
// 第 2 圈：继续使用轮胎 1 ，耗时 2 * 2 = 4 秒。
// 第 3 圈：耗时 6 秒换一条新的轮胎 1 ，然后耗时 2 秒完成这一圈。
// 第 4 圈：继续使用轮胎 1 ，耗时 2 * 2 = 4 秒。
// 第 5 圈：耗时 6 秒换成轮胎 0 ，然后耗时 1 秒完成这一圈。
// 总耗时 = 2 + 4 + 6 + 2 + 4 + 6 + 1 = 25 秒。
// 完成比赛的最少时间为 25 秒。
//
// 提示：
//
// - 1 <= tires.length <= 10^5
//
// - tires[i].length == 2
//
// - 1 <= f_i, changeTime <= 10^5
//
// - 2 <= r_i <= 10^5
//
// - 1 <= numLaps <= 1000
//
// 【算法思路】
// 连续使用同一条轮胎 (f, r) 跑第 i 圈耗时为 f * r^(i-1)。一旦单圈耗时超过 changeTime + f，就不如换新胎再跑一圈；由于 r >= 2 且 changeTime <= 10^5，单条轮胎最多连续使用 17 圈。
// 先预处理 cost[i] 表示用同一条轮胎连续跑 i 圈（1 <= i <= 17）的最小总耗时。再定义 f[i] 为跑完 i 圈的最小耗时，枚举最后一段连跑的圈数 j，状态转移为 f[i] = min(f[i - j] + cost[j]) + changeTime；初始化 f[0] = -changeTime 以抵消首段无需换胎的开销。
// 【图示推演】
// 以 tires = [[2,3],[3,4]], changeTime = 5, numLaps = 4 为例：
// 预处理 cost：cost[1]=2(胎0), cost[2]=2+6=8(胎0), 第3圈耗时18 > 5+2 停止
// 初始化 f[0] = -5
// f[1] = f[0] + cost[1] + 5 = 2
// f[2] = min(f[1]+cost[1], f[0]+cost[2]) + 5 = min(4, 3) + 5 = 8
// f[3] = min(f[2]+2, f[1]+8) + 5 = 15
// f[4] = min(f[3]+2, f[2]+8) + 5 = 21
// 【复杂度分析】
// 时间复杂度：O((n + numLaps) * log(changeTime))，其中 n 为轮胎种类数，单胎连跑上限约 17 圈。
// 空间复杂度：O(numLaps + log(changeTime))。
// ============================================================================
// clang-format on

class Solution {
    public int minimumFinishTime(int[][] tires, int changeTime, int numLaps) {
        final int inf = 1 << 30;
        // cost[i] 表示同一条轮胎连续跑 i 圈的最小总耗时
        int[] cost = new int[18];
        Arrays.fill(cost, inf);
        for (int[] e : tires) {
            int f = e[0], r = e[1];
            int s = 0, t = f;
            // 若单圈耗时超过 changeTime + f，则换胎更优，终止连跑
            for (int i = 1; t <= changeTime + f; ++i) {
                s += t;
                cost[i] = Math.min(cost[i], s);
                t *= r;
            }
        }
        int[] f = new int[numLaps + 1];
        Arrays.fill(f, inf);
        // f[0] 初始化为 -changeTime 以抵消开局无需换胎的费用
        f[0] = -changeTime;
        for (int i = 1; i <= numLaps; ++i) {
            for (int j = 1; j < Math.min(18, i + 1); ++j) {
                // 枚举最后一段连跑 j 圈，从 f[i - j] 转移
                f[i] = Math.min(f[i], f[i - j] + cost[j]);
            }
            f[i] += changeTime;
        }
        return f[numLaps];
    }
}