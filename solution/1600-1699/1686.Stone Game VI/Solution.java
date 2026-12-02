// clang-format off
// ============================================================================
// 1686. 石子游戏 VI - 方法一：贪心 + 排序
//
// 【算法思路】
// 任选石子 i 时，Alice 拿则相对分差增加 aliceValues[i]，Bob 拿则相对分差减少 bobValues[i]，两者之差为 aliceValues[i] + bobValues[i]。
// 因此每个石子的综合价值为 a[i] + b[i]，双方最优策略都是优先拿综合价值最大的石子。
// 按 a[i] + b[i] 降序排序后，Alice 依次取偶数下标、Bob 取奇数下标，最后比较两人总分返回 1、-1 或 0。
//
// 【图示推演】
// 以 aliceValues = [1, 3], bobValues = [2, 1] 为例：
//   综合价值 (a+b, i)：[(3, 0), (4, 1)] -> 降序为 [(4, 1), (3, 0)]
//   k=0 (Alice 取 i=1)：a += 3 -> a = 3
//   k=1 (Bob 取 i=0)：b += 2 -> b = 2；a > b 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，按综合价值排序耗时 O(n log n)。
// 空间复杂度：O(n)，存储综合价值与下标对。
// ============================================================================
// clang-format on

class Solution {
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        int n = aliceValues.length;
        int[][] vals = new int[n][0];
        for (int i = 0; i < n; ++i) {
            // 保存每个石子的综合价值与原下标
            vals[i] = new int[] {aliceValues[i] + bobValues[i], i};
        }
        // 按综合价值降序排列
        Arrays.sort(vals, (a, b) -> b[0] - a[0]);
        int a = 0, b = 0;
        for (int k = 0; k < n; ++k) {
            int i = vals[k][1];
            // 偶数轮由 Alice 得分，奇数轮由 Bob 得分
            if (k % 2 == 0) {
                a += aliceValues[i];
            } else {
                b += bobValues[i];
            }
        }
        if (a == b) {
            return 0;
        }
        return a > b ? 1 : -1;
    }
}