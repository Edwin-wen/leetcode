// clang-format off
// ============================================================================
// 363. 矩形区域不超过 K 的最大数值和 - 方法一：枚举上下边界 + 前缀和有序集合
//
// 【算法思路】
// 枚举矩形的上边界 i 和下边界 j（0 <= i <= j < m），将上下边界之间的每一列元素累加到一维数组 nums 中，
// 原二维问题随之转化为：求一维数组 nums 中和不超过 k 的最大连续子数组和。
// 遍历 nums 计算前缀和 s：希望找到之前出现过的某个前缀和 t，使得 s - t <= k 且尽可能大，即 t >= s - k 且 t 尽可能小。
// 使用有序集合（TreeSet / Red-Black Tree）维护所有历史前缀和（初始包含 0），
// 对每个 s 二分查找 >= s - k 的最小元素 t，用 s - t 更新全局答案，再将 s 插入集合。
//
// 【图示推演】
// 示例 matrix = [[1, 0, 1], [0, -2, 3]], k = 2：
//   固定上边界 i=0, 下边界 j=1，列压缩得 nums = [1, -2, 4]：
//   初始有序集合 ts = {0}, 前缀和 s = 0
//   x = 1  -> s = 1,  找 >= 1-2=-1 最小元 t=0  -> 候选 1-0=1,  ts={0,1}
//   x = -2 -> s = -1, 找 >= -1-2=-3 最小元 t=-1? 无，t=0 -> 候选 -1-0=-1, ts={-1,0,1}
//   x = 4  -> s = 3,  找 >= 3-2=1 最小元 t=1  -> 候选 3-1=2 <= k, 更新 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * n log n)，其中 m、n 为矩阵行列数；空间复杂度：O(n)，用于列压缩数组和有序集合。
// ============================================================================
// clang-format on

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        final int inf = 1 << 30;
        int ans = -inf;
        // 外层循环枚举矩形上边界 i，内层循环扩展下边界 j
        for (int i = 0; i < m; ++i) {
            int[] nums = new int[n];
            for (int j = i; j < m; ++j) {
                // 累加第 j 行各列元素，维持 [i..j] 行区间内的列和
                for (int h = 0; h < n; ++h) {
                    nums[h] += matrix[j][h];
                }
                int s = 0;
                TreeSet<Integer> ts = new TreeSet<>();
                ts.add(0);
                for (int x : nums) {
                    s += x;
                    // 利用 TreeSet.ceiling 查找最小的大于等于 s - k 的前缀和 y
                    Integer y = ts.ceiling(s - k);
                    if (y != null) {
                        // 用合法子数组和 s - y 更新不超过 k 的最大区域和
                        ans = Math.max(ans, s - y);
                    }
                    ts.add(s);
                }
            }
        }
        return ans;
    }
}