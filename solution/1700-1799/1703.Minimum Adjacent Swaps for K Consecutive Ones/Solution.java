// clang-format off
// ============================================================================
// 1703. 得到连续 K 个 1 的最少相邻交换次数 - 方法一：前缀和 + 中位数枚举
// 【算法思路】
// 将所有 1 的下标收集到数组 arr 并预处理其前缀和 s。将连续 k 个 1 聚拢到相邻位置时，以这 k 个 1 的中位数 arr[i] 为锚点不动，左右两侧向中位数靠拢的总移动次数最小。
// 设左侧（含中位数）有 x = (k + 1) / 2 个 1，右侧有 y = k - x 个 1；利用等差数列求和与前缀和 s 可在 O(1) 内算出左侧代价 a 与右侧代价 b，枚举所有中位数取 min(a + b)。
// 【图示推演】
// 以 nums = [1, 0, 0, 1, 0, 1], k = 2 为例：
// arr = [0, 3, 5], x = 1, y = 1
// 枚举中位数 i = 0 (j = 0): 右侧 3 移到 1 -> 代价 = 3 - 1 = 2
// 枚举中位数 i = 1 (j = 3): 右侧 5 移到 4 -> 代价 = 5 - 4 = 1
// 最小交换次数 = 1
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(m)，其中 n 为数组长度，m 为 1 的个数。
// ============================================================================
// clang-format on

class Solution {
    public int minMoves(int[] nums, int k) {
        List<Integer> arr = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] != 0) {
                // 收集所有 1 的下标
                arr.add(i);
            }
        }
        int m = arr.size();
        long[] s = new long[m + 1];
        for (int i = 0; i < m; ++i) {
            s[i + 1] = s[i] + arr.get(i);
        }
        long ans = 1L << 60;
        int x = (k + 1) / 2;
        int y = k - x;
        for (int i = x - 1; i < m - y; ++i) {
            int j = arr.get(i);
            long ls = s[i + 1] - s[i + 1 - x];
            long rs = s[i + 1 + y] - s[i + 1];
            // 利用等差数列求和与前缀和计算左侧聚拢代价
            long a = (j + j - x + 1L) * x / 2 - ls;
            // 利用等差数列求和与前缀和计算右侧聚拢代价
            long b = rs - (j + 1L + j + y) * y / 2;
            ans = Math.min(ans, a + b);
        }
        return (int) ans;
    }
}