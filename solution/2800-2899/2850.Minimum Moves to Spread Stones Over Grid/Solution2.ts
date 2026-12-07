// ============================================================================
// 2850. 将石头分散到网格图的最少移动次数 - 方法二：状态压缩动态规划
//
// 【算法思路】
// 收集所有空位（值为 0）坐标放入 left，将每个多余石头（值为 v > 1 时放 v - 1 个坐标）放入 right，两者长度均为 n <= 8。
// 问题转化为 left 与 right 的最小权二分图完美匹配，边权为两点曼哈顿距离 cal(a, b)。
// 用状态压缩 DP：f[i] 表示将 right 中掩码 i 对应的 k 个多余石头匹配给 left 前 k 个空位的最小移动次数。
// 枚举 i 的每个为 1 的位 j，转移 f[i] = min(f[i], f[i ^ (1 << j)] + cal(left[k-1], right[j]))。
//
// 【图示推演】
// 以 grid = [[1,1,0],[1,1,1],[1,2,1]] 为例：
//   left = [(0,2)], right = [(2,1)], n = 1
//   f[0] = 0
//   i=1 (k=1, j=0): f[1] = f[0] + |0-2| + |2-1| = 3 => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^n)，其中 n <= 8 为空位个数。
// 空间复杂度：O(2^n)，用于存储状态压缩 DP 数组 f。
// ============================================================================

function minimumMoves(grid: number[][]): number {
    const left: number[][] = [];
    const right: number[][] = [];
    for (let i = 0; i < 3; ++i) {
        for (let j = 0; j < 3; ++j) {
            // 分别收集空位 left 与多余石头位置 right
            if (grid[i][j] === 0) {
                left.push([i, j]);
            } else {
                for (let k = 1; k < grid[i][j]; ++k) {
                    right.push([i, j]);
                }
            }
        }
    }
    const cal = (a: number[], b: number[]) => {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    };
    const n = left.length;
    const f: number[] = Array(1 << n).fill(1 << 30);
    f[0] = 0;
    for (let i = 0; i < 1 << n; ++i) {
        // 统计掩码 i 中 1 的个数 k
        let k = 0;
        for (let j = 0; j < n; ++j) {
            if ((i >> j) & 1) {
                ++k;
            }
        }
        for (let j = 0; j < n; ++j) {
            if ((i >> j) & 1) {
                // 状压 DP 转移：累加曼哈顿距离代价
                f[i] = Math.min(f[i], f[i ^ (1 << j)] + cal(left[k - 1], right[j]));
            }
        }
    }
    return f[(1 << n) - 1];
}
