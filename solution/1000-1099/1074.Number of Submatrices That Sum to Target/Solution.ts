// ============================================================================
// 1074. 元素和为目标值的子矩阵数量 - 方法一：固定上下边界 + 一维前缀和哈希
//
// 【题目描述】
// 给出矩阵 matrix 和目标值 target，返回元素总和等于目标值的非空子矩阵的数量。
//
// 子矩阵 x1, y1, x2, y2 是满足 x1 <= x <= x2 且 y1 <= y <= y2 的所有单元 matrix[x][y] 的集合。
//
// 如果 (x1, y1, x2, y2) 和 (x1', y1', x2', y2') 两个子矩阵中部分坐标不同（如：x1 != x1'），那么这两个子矩阵也不同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：matrix = [[0,1,0],[1,1,1],[0,1,0]], target = 0
// 输出：4
// 解释：四个只含 0 的 1x1 子矩阵。
//
// 示例 2：
//
// 输入：matrix = [[1,-1],[-1,1]], target = 0
// 输出：5
// 解释：两个 1x2 子矩阵，加上两个 2x1 子矩阵，再加上一个 2x2 子矩阵。
//
// 示例 3：
//
// 输入：matrix = [[904]], target = 0
// 输出：0
//
// 提示：
//
// - 1 <= matrix.length <= 100
//
// - 1 <= matrix[0].length <= 100
//
// - -1000 <= matrix[i][j] <= 1000
//
// - -10^8 <= target <= 10^8
//
// 【算法思路】
// 枚举子矩阵的上边界行 i 与下边界行 j（0 <= i <= j < m），维护长度为 n 的列和数组 col，其中 col[k] 表示第 k 列在行区间 [i..j] 内的元素之和。
// 此时「上下界为 [i..j]、和为 target 的子矩阵个数」就降维转化为「一维数组 col 中和为 target 的连续子数组个数」。
// 借助辅助函数 f(col, target)：用哈希表 d 记录前缀和出现次数（初值 d[0] = 1），遍历时累计 d[s - target] 并更新 d[s] 即可。
//
// 【图示推演】
// matrix = [[1, -1], [-1, 1]], target = 0
// i=0, j=0: col=[1, -1] -> 前缀和 0(初始), 1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([1,-1])
// i=0, j=1: col=[0, 0]  -> 前缀和 0(初始), 0(命中1), 0(命中2) -> 计 3 个 ([0], [0], [0,0])
// i=1, j=1: col=[-1, 1] -> 前缀和 0(初始), -1, 0 -> 命中 s=0 时 d[0]=1 -> 计 1 个 ([-1,1])
// 总计 1 + 3 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n)，枚举上下边界对 O(m^2)，每次压缩列和与一维哈希均为 O(n)；空间复杂度：O(n)。
// ============================================================================

function numSubmatrixSumTarget(matrix: number[][], target: number): number {
    const m = matrix.length;
    const n = matrix[0].length;
    let ans = 0;
    for (let i = 0; i < m; ++i) {
        const col: number[] = new Array(n).fill(0);
        for (let j = i; j < m; ++j) {
            for (let k = 0; k < n; ++k) {
                // 把当前下界第 j 行的各列元素累加进列和数组 col
                col[k] += matrix[j][k];
            }
            ans += f(col, target);
        }
    }
    return ans;
}

function f(nums: number[], target: number): number {
    const d: Map<number, number> = new Map();
    d.set(0, 1);
    let cnt = 0;
    let s = 0;
    for (const x of nums) {
        s += x;
        // 累加此前出现过的前缀和 s - target 的次数
        if (d.has(s - target)) {
            cnt += d.get(s - target)!;
        }
        // 记录当前前缀和 s 的出现频次供后续位置查询
        d.set(s, (d.get(s) || 0) + 1);
    }
    return cnt;
}
