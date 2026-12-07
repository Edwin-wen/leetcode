// clang-format off
// ============================================================================
// 3668. 重排完成顺序 - 方法一：自定义排序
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
