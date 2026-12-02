// ============================================================================
// 628. 三个数的最大乘积 - 方法二：一次遍历
//
// 【算法思路】
// 方法一的乘积候选式仅依赖最小的两个数 (mi1 <= mi2) 与最大的三个数 (mx1 >= mx2 >= mx3)。
// 因此无需对整个数组排序，只需线性扫描一次维护这五个极值，最终直接返回 max(mi1 * mi2 * mx1, mx1 * mx2 * mx3)。
//
// 【图示推演】
// nums = [-10, -5, 1, 2, 3]
//   扫描维护五极值: mi1=-10, mi2=-5; mx1=3, mx2=2, mx3=1
//   比较 mi1*mi2*mx1 = 150 与 mx1*mx2*mx3 = 6
//   输出 150
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================

function maximumProduct(nums: number[]): number {
    const inf = 1 << 30;
    let mi1 = inf,
        mi2 = inf;
    let mx1 = -inf,
        mx2 = -inf,
        mx3 = -inf;
    for (const x of nums) {
        // 线性扫描并顺次刷新最小两数 mi1, mi2
        if (x < mi1) {
            mi2 = mi1;
            mi1 = x;
        } else if (x < mi2) {
            mi2 = x;
        }
        // 顺次刷新最大三数 mx1, mx2, mx3
        if (x > mx1) {
            mx3 = mx2;
            mx2 = mx1;
            mx1 = x;
        } else if (x > mx2) {
            mx3 = mx2;
            mx2 = x;
        } else if (x > mx3) {
            mx3 = x;
        }
    }
    // 返回两个极值乘积组合中的较大者
    return Math.max(mi1 * mi2 * mx1, mx1 * mx2 * mx3);
}
