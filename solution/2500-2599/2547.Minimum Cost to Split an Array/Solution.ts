// ============================================================================
// 2547. 拆分数组的最小代价 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i) 表示将后缀子数组 nums[i..n-1] 拆分的最小总代价，边界 dfs(n) = 0。
// 在 dfs(i) 中，枚举当前第一段的右端点 j（i <= j < n），同时用数组或哈希表 cnt 统计
// nums[i..j] 中各元素出现次数，并用 one 动态维护恰好出现一次的元素个数：
//   - 某元素次数由 0 变为 1 时，one 加 1；由 1 变为 2 时，one 减 1。
// 当前段修剪后的长度为 (j - i + 1) - one，重要性为 k + (j - i + 1) - one，
// 转移为 dfs(i) = min_j(k + j - i + 1 - one + dfs(j + 1))，并用数组 f 记忆化。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 2, 1], k = 2 为例，追踪 dfs(0) 枚举右端点 j：
//   j=0 [1]:         one=1, 本段代价 = 2+1-1 = 2 -> 2 + dfs(1)
//   j=1 [1,2]:       one=2, 本段代价 = 2+2-2 = 2 -> 2 + dfs(2)
//   j=2 [1,2,1]:     one=1, 本段代价 = 2+3-1 = 4 -> 4 + dfs(3)
//   其中 dfs(2) 对 [1,2,1] 整段代价为 4，故 dfs(0) = 2 + 4 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为 nums 长度，共有 O(n) 个状态，每个状态枚举 O(n) 个右端点。
// 空间复杂度：O(n)，记忆化数组、计数数组与递归栈均占用 O(n) 空间。
// ============================================================================

function minCost(nums: number[], k: number): number {
    const n = nums.length;
    const f = new Array(n).fill(0);
    const dfs = (i: number) => {
        if (i >= n) {
            return 0;
        }
        // 命中记忆化结果直接返回
        if (f[i]) {
            return f[i];
        }
        const cnt = new Array(n).fill(0);
        let one = 0;
        let ans = 1 << 30;
        for (let j = i; j < n; ++j) {
            const x = ++cnt[nums[j]];
            // 增量维护子数组 nums[i..j] 中仅出现一次的元素数量
            if (x == 1) {
                ++one;
            } else if (x == 2) {
                --one;
            }
            // 枚举切分点 j 并取总代价最小值
            ans = Math.min(ans, k + j - i + 1 - one + dfs(j + 1));
        }
        f[i] = ans;
        return f[i];
    };
    return dfs(0);
}
