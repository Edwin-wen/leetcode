// ============================================================================
// 1326. 灌溉花园的最少水龙头数目 - 方法一：贪心
// 【算法思路】
// 将每个水龙头的覆盖区间 [max(0, i - ranges[i]), i + ranges[i]] 转化为起点数组 last，其中 last[l] 记录所有左端点为 l 的区间能到达的最远右端点。
// 随后转化为经典「跳跃游戏 II」：从左到右扫描 i ∈ [0, n-1]，维护当前能到达的最远位置 mx 和当前已选水龙头的覆盖边界 pre；若 mx <= i 说明存在无法覆盖的断层返回 -1，当走到 pre == i 时必须新开一个水龙头并令 pre = mx。
// 【图示推演】
// 示例：n = 5, ranges = [3, 4, 1, 1, 0, 0]
// 预处理 last: i=0 -> [0,3], i=1 -> [0,5] => last[0] = 5
// 扫描 i=0: mx = max(0, 5) = 5; pre==0 -> ans=1, pre=5
// 后续 i=1..4 均满足 mx=5 > i 且 pre!=i => 最终返回 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n)，预处理 last 数组和贪心扫描各遍历一次。
// 空间复杂度：O(n)，用于存储 last 数组。
// ============================================================================

function minTaps(n: number, ranges: number[]): number {
    const last = new Array(n + 1).fill(0);
    for (let i = 0; i < n + 1; ++i) {
        const l = Math.max(0, i - ranges[i]);
        const r = i + ranges[i];
        // 预处理左端点 l 能到达的最远右端点
        last[l] = Math.max(last[l], r);
    }
    let ans = 0;
    let mx = 0;
    let pre = 0;
    for (let i = 0; i < n; ++i) {
        mx = Math.max(mx, last[i]);
        // 最远覆盖不超过 i，无法继续覆盖
        if (mx <= i) {
            return -1;
        }
        // 到达当前覆盖边界，新开水龙头并更新 pre 为 mx
        if (pre == i) {
            ++ans;
            pre = mx;
        }
    }
    return ans;
}
