// clang-format off
// ============================================================================
// 2188. 完成比赛的最少时间 - 方法一：预处理 + 动态规划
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
public:
    int minimumFinishTime(vector<vector<int>>& tires, int changeTime, int numLaps) {
        // cost[i] 记录同一条轮胎连续跑 i 圈的最小耗时（最多 17 圈）
        int cost[18];
        memset(cost, 0x3f, sizeof(cost));
        for (auto& e : tires) {
            int f = e[0], r = e[1];
            int s = 0;
            long long t = f;
            // 当单圈耗时超过换胎再跑一圈的代价时停止枚举
            for (int i = 1; t <= changeTime + f; ++i) {
                s += t;
                cost[i] = min(cost[i], s);
                t *= r;
            }
        }
        int f[numLaps + 1];
        memset(f, 0x3f, sizeof(f));
        // 初始化 f[0] = -changeTime，抵消第一段不需要换胎的耗时
        f[0] = -changeTime;
        for (int i = 1; i <= numLaps; ++i) {
            for (int j = 1; j < min(18, i + 1); ++j) {
                // 枚举最后一段连续跑 j 圈进行状态转移
                f[i] = min(f[i], f[i - j] + cost[j]);
            }
            f[i] += changeTime;
        }
        return f[numLaps];
    }
};