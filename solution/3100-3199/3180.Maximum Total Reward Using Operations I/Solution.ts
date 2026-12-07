// ============================================================================
// 3180. 执行操作可获得的最大总奖励 I - 方法一：排序 + 记忆化搜索 + 二分查找
//
// 【题目描述】
// 给你一个整数数组 rewardValues，长度为 n，代表奖励的值。
//
// 最初，你的总奖励 x 为 0，所有下标都是 未标记 的。你可以执行以下操作 任意次 ：
//
// - 从区间 [0, n - 1] 中选择一个 未标记 的下标 i。
//
// - 如果 rewardValues[i] 大于 你当前的总奖励 x，则将 rewardValues[i] 加到 x 上（即 x = x + rewardValues[i]），并 标记 下标 i。
//
// 以整数形式返回执行最优操作能够获得的 最大 总奖励。
//
// 示例 1：
//
// 输入：rewardValues = [1,1,3,3]
//
// 输出：4
//
// 解释：
//
// 依次标记下标 0 和 2，总奖励为 4，这是可获得的最大值。
//
// 示例 2：
//
// 输入：rewardValues = [1,6,4,3,2]
//
// 输出：11
//
// 解释：
//
// 依次标记下标 0、2 和 1。总奖励为 11，这是可获得的最大值。
//
// 提示：
//
// - 1 <= rewardValues.length <= 2000
//
// - 1 <= rewardValues[i] <= 2000
//
// 【算法思路】
// 每次只能选择严格大于当前总奖励 x 的元素，因此将 rewardValues 升序排序后，所有可选元素必然位于某个后缀区间内。
// 定义 dfs(x) 表示当前总奖励为 x 时，后续还能额外获得的最大奖励和。
// 通过二分查找定位第一个严格大于 x 的下标 i，枚举其后所有元素 v，取 max(v + dfs(x + v))，并借助记忆化数组 f 避免重复计算（总奖励上界小于 2 * max(rewardValues)）。
//
// 【图示推演】
// 以 rewardValues = [1, 1, 3, 3] 为例：
//   dfs(0): 大于 0 的元素有 [1, 1, 3, 3]
//     选 1 -> 1 + dfs(1): 大于 1 的元素有 [3, 3] -> 选 3 得 3 + dfs(4) = 3，总计 4
//     选 3 -> 3 + dfs(3): 无大于 3 的元素 -> 得 3
//   最终 dfs(0) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n * (log n + M))，空间复杂度：O(M)，其中 M = 2 * max(rewardValues)。
// ============================================================================

function maxTotalReward(rewardValues: number[]): number {
    // 升序排序，使大于当前总奖励的元素位于连续后缀
    rewardValues.sort((a, b) => a - b);
    const search = (x: number): number => {
        let [l, r] = [0, rewardValues.length];
        while (l < r) {
            const mid = (l + r) >> 1;
            // 二分查找第一个严格大于 x 的下标
            if (rewardValues[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const f: number[] = Array(rewardValues.at(-1)! << 1).fill(-1);
    const dfs = (x: number): number => {
        if (f[x] !== -1) {
            return f[x];
        }
        let ans = 0;
        for (let i = search(x); i < rewardValues.length; ++i) {
            // 枚举合法奖励值并递归更新当前状态最优解
            ans = Math.max(ans, rewardValues[i] + dfs(x + rewardValues[i]));
        }
        return (f[x] = ans);
    };
    return dfs(0);
}
