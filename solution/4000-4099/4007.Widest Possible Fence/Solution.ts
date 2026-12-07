// ============================================================================
// 4007. 栅栏的最宽宽度 - 方法一：计数 + 枚举
// 【算法思路】
// 先用哈希表 cnt 统计每种高度木板的数量。对于固定目标高度 h，能凑出的木板来自三类互不重叠的来源：原高度 h 的木板 cnt[h] 块、两块高度 h/2 的木板组合 floor(cnt[h/2]/2) 块、以及满足 x+y=h (x<y) 的配对 min(cnt[x], cnt[y]) 块。
// 枚举每种高度 x 及其与更大高度 y 的配对，将贡献累加到目标高度表 t 中，最终取 t 中的最大值即可。
// 【图示推演】
// planks = [1,3,2,5,7,5,4,2,1] -> cnt = {1:2, 2:2, 3:1, 4:1, 5:2, 7:1}
// 高度 5 的来源累加:
//   直接使用 5: +cnt[5] = 2
//   配对 (1, 4): +min(cnt[1], cnt[4]) = min(2, 1) = 1
//   配对 (2, 3): +min(cnt[2], cnt[3]) = min(2, 1) = 1
// 总计 t[5] = 4，为所有高度中的最大值
// 【复杂度分析】
// 时间复杂度 O(n + m^2)，空间复杂度 O(m)，n 为木板数，m 为不同高度数。
// ============================================================================

function maximumWidth(planks: number[]): number {
    const cnt = new Map<number, number>();
    for (const x of planks) {
        cnt.set(x, (cnt.get(x) ?? 0) + 1);
    }

    const t = new Map<number, number>();
    let ans = 0;

    for (const [x, v1] of cnt) {
        // 直接使用高度为 x 的木板
        t.set(x, (t.get(x) ?? 0) + v1);
        ans = Math.max(ans, t.get(x)!);

        // 两块同高度 x 的木板两两组合为高度 2x
        t.set(x * 2, (t.get(x * 2) ?? 0) + Math.floor(v1 / 2));
        ans = Math.max(ans, t.get(x * 2)!);

        for (const [y, v2] of cnt) {
            if (y > x) {
                const key = x + y;
                // 高度 x 与 y (y>x) 组合，避免重复计数
                t.set(key, (t.get(key) ?? 0) + Math.min(v1, v2));
                ans = Math.max(ans, t.get(key)!);
            }
        }
    }

    return ans;
}
