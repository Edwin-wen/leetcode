// ============================================================================
// 2103. 环和杆 - 方法一：位运算状态压缩
//
// 【算法思路】
// 1. 每根杆只需记录红 'R'、绿 'G'、蓝 'B' 三种颜色是否出现过，分别用二进制位 1 (001)、2 (010)、4 (100) 表示。
// 2. 维护长度为 10 的位掩码数组 mask，按步长 2 遍历 rings，对每个颜色位置对 (c, j) 执行 mask[j] |= d[c]。
// 3. 遍历结束后，统计 mask 中值等于 7（二进制 111，集齐三色）的杆的数量即可。
//
// 【图示推演】
// rings = 「B0B6G0R6R0R6G9」
//   B0 -> mask[0] |= 4 (100)   B6 -> mask[6] |= 4 (100)
//   G0 -> mask[0] |= 2 (110)   R6 -> mask[6] |= 1 (101)
//   R0 -> mask[0] |= 1 (111=7) G9 -> mask[9] |= 2 (010)
// 仅 mask[0] == 7 -> 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历字符串 rings。
// 空间复杂度：O(1)，仅使用固定大小的映射表与长度为 10 的掩码数组。
// ============================================================================

function countPoints(rings: string): number {
    const idx = (c: string) => c.charCodeAt(0) - 'A'.charCodeAt(0);
    const d: number[] = Array(26).fill(0);
    d[idx('R')] = 1;
    d[idx('G')] = 2;
    d[idx('B')] = 4;
    const mask: number[] = Array(10).fill(0);
    for (let i = 0; i < rings.length; i += 2) {
        const c = rings[i];
        const j = rings[i + 1].charCodeAt(0) - '0'.charCodeAt(0);
        // 按位或记录第 j 根杆的颜色集合
        mask[j] |= d[idx(c)];
    }
    // 统计集齐三种颜色（掩码为 7）的杆数
    return mask.filter(x => x === 7).length;
}
