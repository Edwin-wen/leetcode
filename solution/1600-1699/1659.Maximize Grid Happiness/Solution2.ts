// ============================================================================
// 1659. 最大化网格幸福感 - 方法二：轮廓线记忆化搜索
//
// 【题目描述】
// 给你四个整数 m、n、introvertsCount 和 extrovertsCount 。有一个 m x n 网格，和两种类型的人：内向的人和外向的人。总共有 introvertsCount 个内向的人和 extrovertsCount 个外向的人。
//
// 请你决定网格中应当居住多少人，并为每个人分配一个网格单元。 注意，不必 让所有人都生活在网格中。
//
// 每个人的 幸福感 计算如下：
//
// - 内向的人 开始 时有 120 个幸福感，但每存在一个邻居（内向的或外向的）他都会 失去 30 个幸福感。
//
// - 外向的人 开始 时有 40 个幸福感，每存在一个邻居（内向的或外向的）他都会 得到 20 个幸福感。
//
// 邻居是指居住在一个人所在单元的上、下、左、右四个直接相邻的单元中的其他人。
//
// 网格幸福感 是每个人幸福感的 总和 。 返回 最大可能的网格幸福感 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
// 输出：240
// 解释：假设网格坐标 (row, column) 从 1 开始编号。
// 将内向的人放置在单元 (1,1) ，将外向的人放置在单元 (1,3) 和 (2,3) 。
// - 位于 (1,1) 的内向的人的幸福感：120（初始幸福感）- (0 * 30)（0 位邻居）= 120
// - 位于 (1,3) 的外向的人的幸福感：40（初始幸福感）+ (1 * 20)（1 位邻居）= 60
// - 位于 (2,3) 的外向的人的幸福感：40（初始幸福感）+ (1 * 20)（1 位邻居）= 60
// 网格幸福感为：120 + 60 + 60 = 240
// 上图展示该示例对应网格中每个人的幸福感。内向的人在浅绿色单元中，而外向的人在浅紫色单元中。
//
// 示例 2：
//
// 输入：m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
// 输出：260
// 解释：将内向的人放置在单元 (1,1) 和 (3,1) ，将外向的人放置在单元 (2,1) 。
// - 位于 (1,1) 的内向的人的幸福感：120（初始幸福感）- (1 * 30)（1 位邻居）= 90
// - 位于 (2,1) 的外向的人的幸福感：40（初始幸福感）+ (2 * 20)（2 位邻居）= 80
// - 位于 (3,1) 的内向的人的幸福感：120（初始幸福感）- (1 * 30)（1 位邻居）= 90
// 网格幸福感为 90 + 80 + 90 = 260
//
// 示例 3：
//
// 输入：m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
// 输出：240
//
// 提示：
//
// - 1
//
// - 0
//
// 【算法思路】
// 按格子逐个搜索 pos = 0 .. m*n - 1，用长度为 n 的三进制数 pre 维护最近 n 个已填格子的状态（轮廓线）。
// 当前格 pos 的上方邻居状态为 up = pre / 3^(n-1)，左侧邻居状态为 left = pre % 3（第 0 列时为 0）。
// 枚举当前格填 0/1/2，滚动更新轮廓线 cur = (pre % 3^(n-1)) * 3 + i，累加自身幸福感与 h[up][i] + h[left][i] 后递归。
//
// 【图示推演】
//   假设 n = 3，轮廓线 pre 保存最近 3 格 [up, ..., left]：
//     当前格 pos 填 i 后，弹出最高位 up，低位左移并拼入 i -> cur = (pre % 3^(n-1)) * 3 + i
//     本步增量 = 自身(0/120/40) + h[up][i] + h[left][i]
//     递归求解 dfs(pos + 1, cur, nic, nec) 并取最大值
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 3^n * ic * ec)，每个状态仅需枚举 3 种填法。
// 空间复杂度：O(m * n * 3^n * ic * ec)，记忆化搜索状态表空间。
// ============================================================================

function getMaxGridHappiness(
    m: number,
    n: number,
    introvertsCount: number,
    extrovertsCount: number,
): number {
    const p = 3 ** (n - 1);
    const h: number[][] = [
        [0, 0, 0],
        [0, -60, -10],
        [0, -10, 40],
    ];
    const memo: number[][][][] = Array(m * n)
        .fill(0)
        .map(() =>
            Array(p * 3)
                .fill(0)
                .map(() =>
                    Array(introvertsCount + 1)
                        .fill(0)
                        .map(() => Array(extrovertsCount + 1).fill(-1)),
                ),
        );
    const dfs = (pos: number, pre: number, ic: number, ec: number): number => {
        if (pos === m * n || (ic === 0 && ec === 0)) {
            return 0;
        }
        if (memo[pos][pre][ic][ec] !== -1) {
            return memo[pos][pre][ic][ec];
        }
        let ans = 0;
        // 轮廓线最高位为上方邻居状态 up
        const up = Math.floor(pre / p);
        // 轮廓线最低位为左侧邻居状态 left（第 0 列无左邻）
        const left = pos % n == 0 ? 0 : pre % 3;
        for (let i = 0; i < 3; ++i) {
            if ((i === 1 && ic === 0) || (i === 2 && ec === 0)) {
                continue;
            }
            // 滚动更新轮廓线，弹出 up 并拼入当前格状态 i
            const cur = (pre % p) * 3 + i;
            // 计算当前格与上、左邻居的幸福感修正
            const a = h[up][i] + h[left][i];
            const nic = i === 1 ? ic - 1 : ic;
            const nec = i === 2 ? ec - 1 : ec;
            const b = dfs(pos + 1, cur, nic, nec);
            const c = i === 1 ? 120 : i === 2 ? 40 : 0;
            ans = Math.max(ans, a + b + c);
        }
        return (memo[pos][pre][ic][ec] = ans);
    };
    return dfs(0, 0, introvertsCount, extrovertsCount);
}
