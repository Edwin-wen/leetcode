// clang-format off
// ============================================================================
// 2809. 使数组和小于等于 x 的最少时间 - 方法一：排序 + 动态规划
//
// 【算法思路】
// 对同一位置多次清零只有最后一次有效，因此至多操作 n 次。若第 j 秒清零位置 i，其贡献的减量为 nums1[i] + nums2[i] * j。
// 由排序不等式，应将 nums2 较大的元素放在更靠后的秒数清零，故先按 nums2 升序排序。
// 定义 f[i][j] 表示在前 i 个元素中选 j 个进行操作能获得的最大总减量，转移方程 f[i][j] = max(f[i-1][j], f[i-1][j-1] + a + b * j)。最后枚举最小秒数 j 满足 s1 + s2 * j - f[n][j] <= x。
//
// 【图示推演】
// nums1 = [1, 2, 3], nums2 = [1, 2, 3], x = 4 (s1 = 6, s2 = 6)
// 按 nums2 升序已排好: (1,1), (2,2), (3,3)
// DP 得最大减量: f[3][0]=0, f[3][1]=6, f[3][2]=13, f[3][3]=20
// 检查剩余和 s1 + s2*j - f[3][j]:
//   j=0: 6 > 4 | j=1: 6 > 4 | j=2: 5 > 4 | j=3: 24-20 = 4 <= 4 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int minimumTime(List<Integer> nums1, List<Integer> nums2, int x) {
        int n = nums1.size();
        int[][] f = new int[n + 1][n + 1];
        int[][] nums = new int[n][0];
        for (int i = 0; i < n; ++i) {
            nums[i] = new int[] {nums1.get(i), nums2.get(i)};
        }
        // 按 nums2 升序排序，使增长率大的元素尽量靠后清零
        Arrays.sort(nums, Comparator.comparingInt(a -> a[1]));
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j <= n; ++j) {
                f[i][j] = f[i - 1][j];
                if (j > 0) {
                    int a = nums[i - 1][0], b = nums[i - 1][1];
                    // 决策是否对第 i 个元素在第 j 秒执行清零操作
                    f[i][j] = Math.max(f[i][j], f[i - 1][j - 1] + a + b * j);
                }
            }
        }
        int s1 = 0, s2 = 0;
        for (int v : nums1) {
            s1 += v;
        }
        for (int v : nums2) {
            s2 += v;
        }

        for (int j = 0; j <= n; ++j) {
            // 检查第 j 秒的最小可能数组和是否不超过 x
            if (s1 + s2 * j - f[n][j] <= x) {
                return j;
            }
        }
        return -1;
    }
}