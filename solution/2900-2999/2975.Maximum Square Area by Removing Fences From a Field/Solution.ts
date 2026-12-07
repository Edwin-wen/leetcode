// ============================================================================
// 2975. 移除栅栏得到的正方形田地的最大面积 - 方法一：枚举
//
// 【算法思路】
// 保留任意两条水平栅栏（含边界 1 和 m）与任意两条垂直栅栏（含边界 1 和 n），若两水平栅栏间距等于两垂直栅栏间距 h，则可围成边长为 h 的正方形。
// 由于栅栏数量 <= 600，分别将水平栅栏与垂直栅栏补上边界并排序，双重循环枚举所有两两间距，存入集合 hs 与 vs。
// 求两集合交集中的最大边长 ans：若存在公共边长则返回 ans^2 mod (10^9 + 7)，否则返回 -1。
//
// 【图示推演】
// 以 m = 4, n = 3, hFences = [2, 3], vFences = [2] 为例：
//   水平坐标：[1, 2, 3, 4] -> 两两间距集合 hs = {1, 2, 3}
//   垂直坐标：[1, 2, 3]    -> 两两间距集合 vs = {1, 2}
//   交集 hs ∩ vs = {1, 2} -> 最大边长 ans = 2 -> 最大面积 = 2 * 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(h^2 + v^2)，h、v 分别为水平与垂直栅栏数量，枚举所有间距并求交集。
// 空间复杂度：O(h^2 + v^2)，哈希集合存储所有可能间距。
// ============================================================================

function maximizeSquareArea(m: number, n: number, hFences: number[], vFences: number[]): number {
    const f = (nums: number[], k: number): Set<number> => {
        // 补上外围边界 1 和 k 并排序
        nums.push(1, k);
        nums.sort((a, b) => a - b);
        const s: Set<number> = new Set();
        for (let i = 0; i < nums.length; ++i) {
            for (let j = 0; j < i; ++j) {
                // 枚举任意两条栅栏间距存入集合
                s.add(nums[i] - nums[j]);
            }
        }
        return s;
    };
    const hs = f(hFences, m);
    const vs = f(vFences, n);
    let ans = 0;
    for (const h of hs) {
        // 在水平与垂直间距交集中更新最大边长，最后用 BigInt 平方取模
        if (vs.has(h)) {
            ans = Math.max(ans, h);
        }
    }
    return ans ? Number(BigInt(ans) ** 2n % 1000000007n) : -1;
}
