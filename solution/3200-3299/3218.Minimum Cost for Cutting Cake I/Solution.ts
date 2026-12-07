// ============================================================================
// 3218. 切蛋糕的最小总开销 I - 方法一：贪心 + 双指针
// 【算法思路】
// 每次横切需要切穿当前所有的竖直分段（共 v 块），开销为 horizontalCut[i] * v，并使水平分段数 h 加一；每次纵切需要切穿当前所有的水平分段（共 h 块），开销为 verticalCut[j] * h，并使 v 加一。
// 越晚切所乘的块数越多，因此按贪心策略应当优先切单价更高的切割线：将两数组降序排列后用双指针每次选择当前更大的开销进行切割。
// 【图示推演】
// 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
// 1) V[0]=5 > H[0]=3 -> 纵切：ans += 5*1 = 5, v=2
// 2) H[0]=3 -> 横切：ans += 3*2 = 11, h=2
// 3) H[1]=1 -> 横切：ans += 1*2 = 13, h=3，返回 13。
// 【复杂度分析】
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
// ============================================================================

function minimumCost(m: number, n: number, horizontalCut: number[], verticalCut: number[]): number {
    // 按降序排列横切与纵切开销
    horizontalCut.sort((a, b) => b - a);
    verticalCut.sort((a, b) => b - a);
    let ans = 0;
    let [i, j] = [0, 0];
    let [h, v] = [1, 1];
    while (i < m - 1 || j < n - 1) {
        // 双指针贪心选取当前开销更大的一刀
        if (j === n - 1 || (i < m - 1 && horizontalCut[i] > verticalCut[j])) {
            // 横切需切过 v 块，累加费用并令 h 自增
            ans += horizontalCut[i] * v;
            h++;
            i++;
        } else {
            ans += verticalCut[j] * h;
            v++;
            j++;
        }
    }
    return ans;
}
