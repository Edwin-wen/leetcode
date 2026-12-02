// ============================================================================
// 1314. 矩阵区域和 - 方法一：二维前缀和
// 【算法思路】
// 预处理 (m + 1) x (n + 1) 的二维前缀和数组 s，其中 s[i][j] 表示矩阵左上角 (0, 0) 到 (i-1, j-1) 的子矩阵元素和。
// 对每个位置 (i, j)，将其邻域边界裁剪到矩阵范围内得到 [x1, x2] x [y1, y2]，利用二维容斥公式 O(1) 计算该子矩阵和。
// 【图示推演】
// 二维前缀和容斥计算区域 [x1..x2, y1..y2]：
//   (0,0) -------- (0,y1) -------- (0,y2+1)
//     |     +s[x1][y1]  |   -s[x1][y2+1]  |
//   (x1,0) ------- (x1,y1) ------- (x1,y2+1)
//     |   -s[x2+1][y1]  |   [目标区域]    |
//   (x2+1,0) ----- (x2+1,y1) ----- (x2+1,y2+1)
// 【复杂度分析】
// 时间复杂度：O(mn)，预处理二维前缀和与填充答案矩阵均只需遍历一次。
// 空间复杂度：O(mn)，用于存储二维前缀和数组 s。
// ============================================================================

function matrixBlockSum(mat: number[][], k: number): number[][] {
    const m: number = mat.length;
    const n: number = mat[0].length;

    const s: number[][] = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            // 递推构建二维前缀和数组 s
            s[i + 1][j + 1] = s[i][j + 1] + s[i + 1][j] - s[i][j] + mat[i][j];
        }
    }

    const ans: number[][] = Array.from({ length: m }, () => Array(n).fill(0));
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            // 将查询区域边界裁剪至矩阵范围内
            const x1: number = Math.max(i - k, 0);
            const y1: number = Math.max(j - k, 0);
            const x2: number = Math.min(m - 1, i + k);
            const y2: number = Math.min(n - 1, j + k);
            // 通过二维前缀和容斥公式 O(1) 求区域和
            ans[i][j] = s[x2 + 1][y2 + 1] - s[x1][y2 + 1] - s[x2 + 1][y1] + s[x1][y1];
        }
    }

    return ans;
}
