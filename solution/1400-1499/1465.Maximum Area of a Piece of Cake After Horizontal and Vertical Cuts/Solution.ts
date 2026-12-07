// ============================================================================
// 1465. 切割后面积最大的蛋糕 - 方法一：排序
// 【题目描述】
// 矩形蛋糕的高度为 h 且宽度为 w，给你两个整数数组 horizontalCuts 和 verticalCuts，其中：
//
// - horizontalCuts[i] 是从矩形蛋糕顶部到第 i 个水平切口的距离
//
// - verticalCuts[j] 是从矩形蛋糕的左侧到第 j 个竖直切口的距离
//
// 请你按数组 horizontalCuts 和 verticalCuts 中提供的水平和竖直位置切割后，请你找出 面积最大 的那份蛋糕，并返回其 面积 。由于答案可能是一个很大的数字，因此需要将结果 对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：h = 5, w = 4, horizontalCuts = [1,2,4], verticalCuts = [1,3]
// 输出：4
// 解释：上图所示的矩阵蛋糕中，红色线表示水平和竖直方向上的切口。切割蛋糕后，绿色的那份蛋糕面积最大。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：h = 5, w = 4, horizontalCuts = [3,1], verticalCuts = [1]
// 输出：6
// 解释：上图所示的矩阵蛋糕中，红色线表示水平和竖直方向上的切口。切割蛋糕后，绿色和黄色的两份蛋糕面积最大。
//
// 示例 3：
//
// 输入：h = 5, w = 4, horizontalCuts = [3], verticalCuts = [3]
// 输出：9
//
// 提示：
//
// - 2 <= h, w <= 10^9
//
// - 1 <= horizontalCuts.length <= min(h - 1, 10^5)
//
// - 1 <= verticalCuts.length <= min(w - 1, 10^5)
//
// - 1 <= horizontalCuts[i] < h
//
// - 1 <= verticalCuts[i] < w
//
// - 题目数据保证 horizontalCuts 中的所有元素各不相同
//
// - 题目数据保证 verticalCuts 中的所有元素各不相同
//
// 【算法思路】
// 水平切口与竖直切口将蛋糕划分成独立网格，最大块的面积必然等于最大相邻水平间距与最大相邻竖直间距的乘积。
// 分别对水平和竖直切口排序，并补齐边界 0 与 h、w（或单独比较首尾边界差），求得两个方向的最大间隔后相乘并对 10^9 + 7 取模。
// 【图示推演】
// h = 5, w = 4, horizontalCuts = [1, 2, 4], verticalCuts = [1, 3]
// 水平补边界排序: [0, 1, 2, 4, 5] -> 相邻差 [1, 1, 2, 1] -> 最大高 x = 2
// 竖直补边界排序: [0, 1, 3, 4]    -> 相邻差 [1, 2, 1]    -> 最大宽 y = 2
// 最大面积 = (2 * 2) % (10^9 + 7) = 4
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，空间复杂度：O(log m + log n)，其中 m、n 为两数组长度。
// ============================================================================

function maxArea(h: number, w: number, horizontalCuts: number[], verticalCuts: number[]): number {
    const mod = 1e9 + 7;
    // 补齐蛋糕边界 0 和 h 以便统一计算间距
    horizontalCuts.push(0, h);
    verticalCuts.push(0, w);
    horizontalCuts.sort((a, b) => a - b);
    verticalCuts.sort((a, b) => a - b);
    let [x, y] = [0, 0];
    for (let i = 1; i < horizontalCuts.length; i++) {
        x = Math.max(x, horizontalCuts[i] - horizontalCuts[i - 1]);
    }
    for (let i = 1; i < verticalCuts.length; i++) {
        y = Math.max(y, verticalCuts[i] - verticalCuts[i - 1]);
    }
    // 使用 BigInt 防止大整数相乘精度丢失后再取模
    return Number((BigInt(x) * BigInt(y)) % BigInt(mod));
}
