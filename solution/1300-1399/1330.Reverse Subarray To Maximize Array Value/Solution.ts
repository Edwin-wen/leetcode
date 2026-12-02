// ============================================================================
// 1330. 翻转子数组得到最大的数组值 - 方法一：分类讨论 + 枚举
// 【算法思路】
// 记原数组值为 s = sum(|nums[i] - nums[i+1]|)，翻转一段子数组只会改变其左右边界处的至多两条相邻边。
// 分三种情况讨论：翻转前缀（含首元素）、翻转后缀（含末元素）均可 O(n) 枚举另一端；对于内部翻转，将增量展开为 4 种符号组合 (k1, k2) ∈ {(1,-1),(-1,-1),(-1,1),(1,1)} 下 (a_j - b_j) - (a_i + b_i) 的最大值，线性扫描维护 mx 与 mi 即可。
// 【图示推演】
// 示例: nums = [2, 3, 1, 5, 4]
// 原数组值 s = |2-3|+|3-1|+|1-5|+|5-4| = 1+2+4+1 = 8
// 翻转内部 [3,1,5] -> [2, 5, 1, 3, 4]:
// 边界变化: 去掉 |2-3|=1 与 |5-4|=1，新增 |2-5|=3 与 |3-4|=1 -> 增量 = +2 -> ans = 10
// 【复杂度分析】
// 时间复杂度：O(n)，常数次线性遍历数组。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================

function maxValueAfterReverse(nums: number[]): number {
    const n = nums.length;
    let s = 0;
    for (let i = 0; i < n - 1; ++i) {
        // 累加不翻转时的数组值 s
        s += Math.abs(nums[i] - nums[i + 1]);
    }
    let ans = s;
    for (let i = 0; i < n - 1; ++i) {
        const d = Math.abs(nums[i] - nums[i + 1]);
        // 枚举翻转包含首端或末端元素时的增量
        ans = Math.max(ans, s + Math.abs(nums[0] - nums[i + 1]) - d);
        ans = Math.max(ans, s + Math.abs(nums[n - 1] - nums[i]) - d);
    }
    const dirs = [1, -1, -1, 1, 1];
    const inf = 1 << 30;
    for (let k = 0; k < 4; ++k) {
        let mx = -inf;
        let mi = inf;
        for (let i = 0; i < n - 1; ++i) {
            const a = dirs[k] * nums[i] + dirs[k + 1] * nums[i + 1];
            const b = Math.abs(nums[i] - nums[i + 1]);
            // 在 4 种符号组合下分别维护 mx 与 mi 求内部翻转最优增量
            mx = Math.max(mx, a - b);
            mi = Math.min(mi, a + b);
        }
        ans = Math.max(ans, s + Math.max(0, mx - mi));
    }
    return ans;
}
