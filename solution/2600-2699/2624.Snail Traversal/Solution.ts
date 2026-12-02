// ============================================================================
// 2624. 蜗牛排序 - 方法一：模拟
// 【算法思路】
// 先校验 rowsCount * colsCount 是否等于原数组长度，不等则输入无效，直接返回空数组。
// 初始化 rowsCount × colsCount 的二维数组，维护当前坐标 (i, j) 与行方向步长 k（初始为 1 表示向下），依次填入元素；当行号越界（i === rowsCount 或 i === -1）时回退一行、翻转方向 k = -k 并右移一列 ++j。
// 【图示推演】
// 以 nums = [1, 2, 3, 4, 5, 6], rowsCount = 2, colsCount = 3 为例：
//   列0(向下 k=+1): (0,0)=1 → (1,0)=2 → i=2 越界 → 回退 i=1, k=-1, j=1
//   列1(向上 k=-1): (1,1)=3 → (0,1)=4 → i=-1 越界 → 回退 i=0, k=+1, j=2
//   列2(向下 k=+1): (0,2)=5 → (1,2)=6 → 结束，结果 [[1,4,5],[2,3,6]]
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组长度，每个元素仅写入一次。
// 空间复杂度：O(1)，除返回结果二维数组外仅使用常数级辅助变量。
// ============================================================================

declare global {
    interface Array<T> {
        snail(rowsCount: number, colsCount: number): number[][];
    }
}

Array.prototype.snail = function (rowsCount: number, colsCount: number): number[][] {
    // 校验行列乘积是否与数组长度一致，不合法直接返回空数组
    if (rowsCount * colsCount !== this.length) {
        return [];
    }
    // 预分配 rowsCount 行、colsCount 列的二维结果矩阵
    const ans: number[][] = Array.from({ length: rowsCount }, () => Array(colsCount));
    // h 遍历原数组，(i, j) 为当前填入坐标，k 控制行移动方向（+1 向下，-1 向上）
    for (let h = 0, i = 0, j = 0, k = 1; h < this.length; ++h) {
        ans[i][j] = this[h];
        i += k;
        // 行坐标越界时回退到边界行、翻转行方向并右移一列
        if (i === rowsCount || i === -1) {
            i -= k;
            k = -k;
            ++j;
        }
    }
    return ans;
};

/**
 * const arr = [1,2,3,4];
 * arr.snail(1,4); // [[1,2,3,4]]
 */
