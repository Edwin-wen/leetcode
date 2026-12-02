// ============================================================================
// 42. 接雨水 - 方法一：动态规划
//
// 【算法思路】
// 根据木桶短板效应，下标 i 处能承接的雨水量等于其左侧最高柱与右侧最高柱的较小值，减去自身高度 height[i]。
// 用 left[i] 记录下标 i 及左侧（含自身）的最高柱高度，right[i] 记录下标 i 及右侧（含自身）的最高柱高度。
// 先通过一次遍历从左向右递推 left、同时从右向左递推 right，再累加每个位置的 min(left[i], right[i]) - height[i] 即为总雨水量。
//
// 【图示推演】
// 以 height = [4, 2, 0, 3, 2, 5] 为例：
// left  = [4, 4, 4, 4, 4, 5]  （从左向右取前缀最大值）
// right = [5, 5, 5, 5, 5, 5]  （从右向左取后缀最大值）
// water = min(left, right) - height = [0, 2, 4, 1, 2, 0]
// 累加总雨水量：0 + 2 + 4 + 1 + 2 + 0 = 9
//
// 【复杂度分析】
// 时间复杂度 O(n)：预处理前后缀最大值与累加结果各线性扫描一次。
// 空间复杂度 O(n)：需要两个长度为 n 的数组分别存储左右最高柱。
// ============================================================================

function trap(height: number[]): number {
    const n = height.length;
    const left: number[] = new Array(n).fill(height[0]);
    const right: number[] = new Array(n).fill(height[n - 1]);
    for (let i = 1; i < n; ++i) {
        // 在一次遍历中同步计算前缀最高柱 left 与后缀最高柱 right
        left[i] = Math.max(left[i - 1], height[i]);
        right[n - i - 1] = Math.max(right[n - i], height[n - i - 1]);
    }
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        // 水位取决于两侧最高柱的最小值，减去当前柱高即为接水量
        ans += Math.min(left[i], right[i]) - height[i];
    }
    return ans;
}
