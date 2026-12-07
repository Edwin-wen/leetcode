// ============================================================================
// 4027. 电梯请求 III - 方法一：状态压缩 DP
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

function elevatorRequests(n: number, start: number, requests: number[][]): number {
    const m = requests.length;
    const f: number[][] = Array.from({ length: 1 << m }, () => Array(m).fill(0));

    for (let i = 0; i < 1 << m; i++) {
        for (let j = 0; j < m; j++) {
            if (((i >> j) & 1) === 1) {
                f[i][j] = Infinity;

                // 移除当前请求 j 得到前驱状态掩码 i0
                const i0 = i ^ (1 << j);

                if (i0 === 0) {
                    const d = Math.abs(start - requests[j][1]);

                    // 集合仅含 j 时从起始楼层出发并受 arrival[j] 下界限制
                    f[i][j] = Math.min(f[i][j], Math.max(d, requests[j][0]));
                } else {
                    for (let j0 = 0; j0 < m; j0++) {
                        if (j0 !== j && ((i >> j0) & 1) === 1) {
                            const d = Math.abs(requests[j0][1] - requests[j][1]);

                            // 枚举上一个请求 j0，更新处理完集合 i 且停在 j 的最短时间
                            f[i][j] = Math.min(f[i][j], Math.max(f[i0][j0] + d, requests[j][0]));
                        }
                    }
                }
            }
        }
    }

    const full = (1 << m) - 1;
    let ans = Infinity;

    for (let j = 0; j < m; j++) {
        ans = Math.min(ans, f[full][j]);
    }

    return ans;
}
