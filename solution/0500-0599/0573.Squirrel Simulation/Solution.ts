// ============================================================================
// 573. 松鼠模拟 - 方法一：数学（枚举首颗坚果）
//
// 【算法思路】
// 除第一颗坚果外，其余每颗坚果都必须从树出发拾取再送回树下，往返贡献两倍树距。
// 若所有坚果往返树的总距离为 s，选某颗坚果作为首颗时可省去一趟该坚果到树的距离 a、改走松鼠到该坚果的距离 b，
// 因此总步数为 s - a + b，枚举所有坚果取 s - a + b 的最小值即可。
//
// 【图示推演】
//   tree=(2,2), squirrel=(4,4), nuts=[[3,0],[2,5]]
//   树距之和 = 3 + 3 = 6 -> 基准往返总长 s = 12
//   先摘 [3,0]: a=3, b=5 -> 总步数 = 12 - 3 + 5 = 14
//   先摘 [2,5]: a=3, b=3 -> 总步数 = 12 - 3 + 3 = 12  => 最小为 12
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为坚果数量。
// ============================================================================

function minDistance(
    height: number,
    width: number,
    tree: number[],
    squirrel: number[],
    nuts: number[][],
): number {
    const [tr, tc] = tree;
    const [sr, sc] = squirrel;
    // 累加全部坚果到树的往返距离得到基准值 s
    const s = nuts.reduce((acc, [r, c]) => acc + (Math.abs(tr - r) + Math.abs(tc - c)) * 2, 0);
    let ans = Infinity;
    // 枚举首颗坚果，用松鼠距离 b 替换该坚果的一趟树距 a
    for (const [r, c] of nuts) {
        const a = Math.abs(tr - r) + Math.abs(tc - c);
        const b = Math.abs(sr - r) + Math.abs(sc - c);
        // 更新最小总步数
        ans = Math.min(ans, s - a + b);
    }
    return ans;
}
