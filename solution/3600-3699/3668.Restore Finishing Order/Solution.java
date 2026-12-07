// clang-format off
// ============================================================================
// 3668. 重排完成顺序 - 方法一：自定义排序
// 【题目描述】
// 给你一个长度为 n 的整数数组 order 和一个整数数组 friends。
//
// - order 包含从 1 到 n 的每个整数，且 恰好出现一次 ，表示比赛中参赛者按照 完成顺序 的 ID。
//
// - friends 包含你朋友们的 ID，按照 严格递增 的顺序排列。friends 中的每个 ID 都保证出现在 order 数组中。
//
// 请返回一个数组，包含你朋友们的 ID，按照他们的 完成顺序 排列。
//
// 示例 1：
//
// 输入：order = [3,1,2,5,4], friends = [1,3,4]
//
// 输出：[3,1,4]
//
// 解释：
//
// 完成顺序是 [3, 1, 2, 5, 4]。因此，你朋友的完成顺序是 [3, 1, 4]。
//
// 示例 2：
//
// 输入：order = [1,4,5,3,2], friends = [2,5]
//
// 输出：[5,2]
//
// 解释：
//
// 完成顺序是 [1, 4, 5, 3, 2]。因此，你朋友的完成顺序是 [5, 2]。
//
// 提示：
//
// - 1 <= n == order.length <= 100
//
// - order 包含从 1 到 n 的每个整数，且恰好出现一次
//
// - 1 <= friends.length <= min(8, n)
//
// - 1 <= friends[i] <= n
//
// - friends 是严格递增的
//
// 【算法思路】
// 先遍历 order 数组，建立从参赛者 ID 到其完赛名次（下标）的映射数组（或哈希表）d，使得 d[order[i]] = i。
// 随后对 friends 数组按 d[x] 升序自定义排序，即可得到朋友们按实际完成顺序排列的结果。
// 【图示推演】
// 示例 order = [3, 1, 2, 5, 4], friends = [1, 3, 4]：
//   名次映射：d[3]=0, d[1]=1, d[2]=2, d[5]=3, d[4]=4
//   friends 按 d[x] 排序：3(0) < 1(1) < 4(4) -> 返回 [3, 1, 4]
// 【复杂度分析】
// 时间复杂度：O(n + m log m)，其中 n = order.length，m = friends.length；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int n = order.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 记录每个参赛者 ID 在 order 中的完赛名次
            d[order[i]] = i;
        }
        return Arrays.stream(friends)
            .boxed()
            // 按完赛名次升序对 friends 数组排序
            .sorted((a, b) -> d[a] - d[b])
            .mapToInt(Integer::intValue)
            .toArray();
    }
}
