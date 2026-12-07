// clang-format off
// ============================================================================
// 4027. 电梯请求 III - 方法一：状态压缩 DP
// 【题目描述】
// 给你一个整数 n 表示一栋建筑的楼层数，楼层编号从 0 到 n - 1 。
//
// 同时给你一个整数 start ，表示电梯的起始楼层，以及一个二维整数数组 requests ，其中 requests[i] = [arrival_i, floor_i] 表示在时间 arrival_i 发出了一个前往楼层 floor_i 的请求。
//
// 在时间 0 ，电梯在楼层 start 。
//
// 每一秒钟，电梯可以 向上 移动一层、向下 移动一层，或者 停留 在当前楼层。
//
// 一个请求 只能 在其到达时间或之后被处理；从请求到达时起，只要电梯在任意时刻位于该请求对应的楼层，该请求就会被 立即 处理。
//
// 返回处理所有请求所需的 最短 时间。
//
// 示例 1：
//
// 输入： n = 9, start = 0, requests = [[0,8],[6,5]]
//
// 输出： 9
//
// 解释：
//
// - 从楼层 0（start）移动到楼层 5（requests[1][1]）需要 5 秒，在时间 5 到达。由于 requests[1][0] = 6，等待到时间 6 再处理该请求。
//
// - 从楼层 5 移动到楼层 8（requests[0][1]）需要 3 秒，在时间 9 处理该请求。
//
// 因此，所有请求都在时间 9 被处理完。
//
// 示例 2：
//
// 输入： n = 8, start = 5, requests = [[1,7],[7,3]]
//
// 输出： 7
//
// 解释：
//
// - 从楼层 5（start）移动到楼层 7（requests[0][1]）需要 2 秒，在时间 2 到达。由于 requests[0][0] = 1 已经过去，因此楼层 7 的请求在时间 2 被处理。
//
// - 从楼层 7 移动到楼层 3（requests[1][1]）需要 4 秒，在时间 6 到达。由于 requests[1][0] = 7，等待到时间 7 。
//
// 因此，所有请求都在时间 7 被处理完。
//
// 示例 3：
//
// 输入： n = 7, start = 3, requests = [[0,5],[0,1],[6,3]]
//
// 输出： 8
//
// 解释：
//
// - 从楼层 3（start）移动到楼层 5（requests[0][1]）需要 2 秒，在时间 2 处理该请求。
//
// - 从楼层 5 移动到楼层 1（requests[1][1]）需要 4 秒，在时间 6 处理该请求。
//
// - 从楼层 1 移动到楼层 3（requests[2][1]）需要 2 秒，在时间 8 到达。该请求在 requests[2][0] = 6 时到达，因此楼层 3 的请求在时间 8 被处理。
//
// 因此，所有请求都在时间 8 被处理完。
//
// 提示：
//
// - 1 <= n <= 10^9
//
// - 1 <= requests.length <= 16
//
// - requests[i] == [arrival_i, floor_i]
//
// - 0 <= arrival_i <= 10^9
//
// - 0 <= start, floor_i <= n - 1
//
// 【算法思路】
// 请求数量 m <= 16，可将已处理的请求集合压缩为二进制掩码 i，转化为带到达时间下界的旅行商问题。
// 定义 f[i][j] 表示处理完集合 i 且最后一个处理请求 j 时的最早完成时刻。
// 若 i 仅含 j，则从 start 出发耗时 max(|start - floor_j|, arrival_j)；否则枚举前一个请求 j0，用 max(f[i^(1<<j)][j0] + |floor_j0 - floor_j|, arrival_j) 转移。
// 【图示推演】
// 示例 start = 0, requests = [[0,8], [6,5]] (请求0: t=0,f=8；请求1: t=6,f=5)：
//   单元素状态：
//     f[01][0] = max(|0-8|, 0) = 8；f[10][1] = max(|0-5|, 6) = 6
//   全集状态 i = 11：
//     f[11][0] = max(f[10][1]+|5-8|, 0) = max(6+3, 0) = 9
//     f[11][1] = max(f[01][0]+|8-5|, 6) = max(8+3, 6) = 11 -> 答案 min(9,11) = 9
// 【复杂度分析】
// 时间复杂度：O(m^2 * 2^m)，枚举状态、当前请求与前驱请求。
// 空间复杂度：O(m * 2^m)，用于存储状压 DP 状态表 f。
// ============================================================================
// clang-format on

class Solution {
public:
    long long elevatorRequests(int n, int start, vector<vector<int>>& requests) {
        int m = requests.size();

        vector<vector<long long>> f(1 << m, vector<long long>(m, 0));

        for (int i = 0; i < (1 << m); i++) {
            for (int j = 0; j < m; j++) {
                if ((i >> j) & 1) {
                    f[i][j] = LLONG_MAX;
                    // 去掉当前请求 j 得到前驱状态集合 i0
                    int i0 = i ^ (1 << j);

                    if (i0 == 0) {
                        long long d = abs(start - requests[j][1]);

                        // 集合仅含 j 时从起始楼层出发，受到达时间下界约束
                        f[i][j] = min(
                            f[i][j],
                            max(d, (long long) requests[j][0]));
                    } else {
                        for (int j0 = 0; j0 < m; j0++) {
                            if (j0 != j && ((i >> j0) & 1)) {
                                long long d = abs(
                                    requests[j0][1] - requests[j][1]);

                                // 枚举上一个处理的请求 j0，取移动到达与请求到达时间的较大值转移
                                f[i][j] = min(
                                    f[i][j],
                                    max(
                                        f[i0][j0] + d,
                                        (long long) requests[j][0]));
                            }
                        }
                    }
                }
            }
        }

        long long ans = LLONG_MAX;
        for (int j = 0; j < m; j++) {
            ans = min(ans, f[(1 << m) - 1][j]);
        }

        return ans;
    }
};