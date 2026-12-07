// ============================================================================
// 2661. 找出叠涂元素 - 方法一：哈希表 + 数组计数
// 【算法思路】
// 先遍历矩阵 mat，用哈希表 idx 记录每个数字对应的坐标 (i, j)，同时维护每行已涂色计数 row[m] 与每列已涂色计数 col[n]。
// 按顺序遍历 arr[k]，查表得到其位置 (i, j) 并将 row[i] 和 col[j] 各自加 1。
// 一旦出现 row[i] == n（整行涂满）或 col[j] == m（整列涂满），当前下标 k 即为答案。
// 【图示推演】
// arr = [1, 3, 4, 2], mat = [[1, 4], [2, 3]] (m=2, n=2)：
//   k=0 (1 -> (0,0)): row=[1,0], col=[1,0]
//   k=1 (3 -> (1,1)): row=[1,1], col=[1,1]
//   k=2 (4 -> (0,1)): row=[2,1], col=[1,2] -> 第 0 行与第 1 列均涂满 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，预处理矩阵与遍历 arr 均为线性。
// 空间复杂度：O(m * n)，哈希表存储全部元素坐标。
// ============================================================================

function firstCompleteIndex(arr: number[], mat: number[][]): number {
    const m = mat.length;
    const n = mat[0].length;
    const idx: Map<number, number[]> = new Map();
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 预处理数值到矩阵坐标的映射
            idx.set(mat[i][j], [i, j]);
        }
    }
    const row: number[] = Array(m).fill(0);
    const col: number[] = Array(n).fill(0);
    for (let k = 0; ; ++k) {
        const [i, j] = idx.get(arr[k])!;
        // 累加当前元素所在行和列的已涂色数
        ++row[i];
        ++col[j];
        // 整行或整列涂满时返回下标 k
        if (row[i] === n || col[j] === m) {
            return k;
        }
    }
}
