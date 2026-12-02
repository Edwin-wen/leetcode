// clang-format off
// ============================================================================
// 2136. 全部开花的最早一天 - 方法一：贪心 + 排序
// 【算法思路】
// 每天只能播种一枚种子，所有种子的总播种时间是固定的，且播种结束后各自分别并行生长；为了使最晚开花时间尽可能早，应当优先播种生长时间 growTime 最长的种子。
// 按 growTime 降序排序后依次连续播种，维护累计播种天数 t，每枚种子的开花时间为 t + growTime[i]，取全部种子的最大值即为答案。
// 【图示推演】
// 以 plantTime = [1, 4, 3], growTime = [2, 3, 1] 为例：
//   按 growTime 降序排列种子下标: [1 (g=3, p=4), 0 (g=2, p=1), 2 (g=1, p=3)]
//   种子 1: t = 4, 开花日 = 4 + 3 = 7 -> ans = 7
//   种子 0: t = 5, 开花日 = 5 + 2 = 7 -> ans = 7
//   种子 2: t = 8, 开花日 = 8 + 1 = 9 -> ans = 9
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为种子的数量。
// ============================================================================
// clang-format on

class Solution {
    public int earliestFullBloom(int[] plantTime, int[] growTime) {
        int n = plantTime.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            // 将每枚种子的播种时间与生长时间打包为二元组
            arr[i] = new int[] {plantTime[i], growTime[i]};
        }
        // 按生长时间降序排序，优先播种生长慢的种子
        Arrays.sort(arr, (a, b) -> b[1] - a[1]);
        int ans = 0;
        int t = 0;
        for (int[] e : arr) {
            t += e[0];
            // 累计播种天数 t 并更新最晚开花日期
            ans = Math.max(ans, t + e[1]);
        }
        return ans;
    }
}