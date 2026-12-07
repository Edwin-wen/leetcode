// clang-format off
// ============================================================================
// 3567. 子矩阵的最小绝对差 - 方法一：枚举 + 排序
// 【算法思路】
// 枚举每个 k×k 子矩阵的左上角坐标 (i, j)，将子矩阵内全部 k² 个元素收集到一维数组 nums 中。
// 对 nums 升序排序后，任意两个不同元素的最小绝对差必然出现在相邻的不同元素之间；遍历相邻对求最小差值，若所有元素相同则结果为 0。
// 【图示推演】
// 以 grid = [[1, -2, 3], [2, 3, 5]], k = 2 为例：
// 子矩阵 (0, 0): [[1, -2], [2, 3]] -> 排序: [-2, 1, 2, 3] -> 相邻不同差: 3, 1, 1 -> 最小值 1
// 子矩阵 (0, 1): [[-2, 3], [3, 5]] -> 排序: [-2, 3, 3, 5] -> 相邻不同差: 5, 2 -> 最小值 2
// 最终返回 ans = [[1, 2]]。
// 【复杂度分析】
// 时间复杂度：O((m - k + 1)(n - k + 1) · k² log k)，共枚举 (m-k+1)(n-k+1) 个子矩阵，每个排序耗时 O(k² log k)。
// 空间复杂度：O(k²)，用于存储单个子矩阵的元素（不计返回结果数组）。
// ============================================================================
// clang-format on

class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        // 初始化结果二维数组
        int[][] ans = new int[m - k + 1][n - k + 1];
        for (int i = 0; i <= m - k; i++) {
            for (int j = 0; j <= n - k; j++) {
                List<Integer> nums = new ArrayList<>();
                for (int x = i; x < i + k; x++) {
                    for (int y = j; y < j + k; y++) {
                        // 将当前 k×k 子矩阵内的所有元素加入列表
                        nums.add(grid[x][y]);
                    }
                }
                // 升序排序以便扫描相邻不同元素
                Collections.sort(nums);
                int d = Integer.MAX_VALUE;
                for (int t = 1; t < nums.size(); t++) {
                    int a = nums.get(t - 1);
                    int b = nums.get(t);
                    // 跳过相等元素并更新最小绝对差
                    if (a != b) {
                        d = Math.min(d, Math.abs(a - b));
                    }
                }
                // 若子矩阵内元素全部相同则返回 0
                ans[i][j] = (d == Integer.MAX_VALUE) ? 0 : d;
            }
        }
        return ans;
    }
}
