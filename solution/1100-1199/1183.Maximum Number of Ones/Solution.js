// ============================================================================
// 1183. 矩阵中 1 的最大数量 - 方法一：统计等效位置 + 贪心
// 【算法思路】
// 令 x = sideLength，最优方案一定是以左上角 x × x 子阵为基本图案周期平铺整个矩阵：若选定模位置 (r, c)，则所有满足 (i % x, j % x) == (r, c) 的格子都可同时置 1。
// 每个 x × x 子阵最多包含 maxOnes 个 1，因此统计 x^2 个模位置在 width × height 矩阵中的出现次数 cnt[k]，降序排序后贪心取前 maxOnes 个之和即可。
// 【图示推演】
// 以 width = 3, height = 3, sideLength = 2, maxOnes = 1 为例：
//   各模位置 (i%2, j%2) 出现次数：
//     (0,0): 4 次  (0,1): 2 次
//     (1,0): 2 次  (1,1): 1 次
//   降序取前 maxOnes = 1 个 -> 4。
// 【复杂度分析】
// 时间复杂度：O(width * height + x^2 log x)，x = sideLength；空间复杂度：O(x^2)。
// ============================================================================

/**
 * @param {number} width
 * @param {number} height
 * @param {number} sideLength
 * @param {number} maxOnes
 * @return {number}
 */
var maximumNumberOfOnes = function (width, height, sideLength, maxOnes) {
    const x = sideLength;
    const cnt = new Array(x * x).fill(0);
    for (let i = 0; i < width; ++i) {
        for (let j = 0; j < height; ++j) {
            // 计算坐标 (i, j) 对应的等效模位置编号并累加频次
            const k = (i % x) * x + (j % x);
            ++cnt[k];
        }
    }
    // 按频次降序排序
    cnt.sort((a, b) => b - a);
    // 贪心取前 maxOnes 个最大频次之和
    return cnt.slice(0, maxOnes).reduce((a, b) => a + b, 0);
};
