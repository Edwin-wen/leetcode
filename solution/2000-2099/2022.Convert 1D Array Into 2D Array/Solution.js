// ============================================================================
// 2022. 将一维数组转变成二维数组 - 方法一：模拟
//
// 【算法思路】
// 首先校验元素总数是否匹配：若 m * n != original.length，则无法构成 m x n 的二维数组，直接返回空数组。
// 否则按行主序将 original 每连续 n 个元素切分（或映射下标 i * n + j）填入第 i 行即可。
//
// 【图示推演】
// 以 original = [1, 2, 3, 4], m = 2, n = 2 为例：
//   校验：2 * 2 == 4 ✓
//   第 0 行：original[0..2) = [1, 2]
//   第 1 行：original[2..4) = [3, 4]  ==> [[1, 2], [3, 4]]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，遍历并写入全部元素。
// 空间复杂度：O(1)（不计返回值所占空间）。
// ============================================================================

/**
 * @param {number[]} original
 * @param {number} m
 * @param {number} n
 * @return {number[][]}
 */
var construct2DArray = function (original, m, n) {
    // 校验原数组长度是否恰好等于 m * n
    if (m * n != original.length) {
        return [];
    }
    const ans = [];
    // 每隔 n 个元素切分一段作为二维数组的一行
    for (let i = 0; i < m * n; i += n) {
        ans.push(original.slice(i, i + n));
    }
    // 返回构造完成的二维数组
    return ans;
};
