// clang-format off
// ============================================================================
// 1547. 切棍子的最小成本 - 方法二：动态规划（逆序左端点枚举）
//
// 【算法思路】
// 1. 与方法一相同，将 0 与 n 加入 cuts 并排序，定义 f[i][j] 为切完区间 (cuts[i], cuts[j]) 内所有点的最小成本。
// 2. 为了保证计算 f[i][j] 时子区间 f[i][k] 与 f[k][j]（i < k < j）均已算出，外层逆序枚举左端点 i，内层正序枚举右端点 j >= i + 2。
// 3. 枚举中间切点 k ∈ (i, j)，更新 f[i][j] = min(f[i][k] + f[k][j] + cuts[j] - cuts[i])，最终返回 f[0][m - 1]。
//
// 【图示推演】
// 排序加端点 cuts = [0, 1, 3, 4, 5, 7], m = 6
// i = 3: j = 5 -> f[3][5] = 3
// i = 2: j = 4 -> f[2][4] = 2; j = 5 -> f[2][5] = 6
// i = 1: j = 3 -> 3; j = 4 -> 6; j = 5 -> 12
// i = 0: j = 2 -> 3; j = 3 -> 7; j = 4 -> 10; j = 5 -> f[0][5] = 16
//
// 【复杂度分析】
// - 时间复杂度：O(m^3)，其中 m = cuts.length + 2。
// - 空间复杂度：O(m^2)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int minCost(int n, int[] cuts) {
        List<Integer> nums = new ArrayList<>();
        for (int x : cuts) {
            nums.add(x);
        }
        nums.add(0);
        nums.add(n);
        // 将木棍两端 0 和 n 并入切点并升序排序
        Collections.sort(nums);
        int m = nums.size();
        int[][] f = new int[m][m];
        // 逆序枚举左端点 i、正序枚举右端点 j，保证子区间已算出
        for (int i = m - 1; i >= 0; --i) {
            for (int j = i + 2; j < m; ++j) {
                f[i][j] = 1 << 30;
                for (int k = i + 1; k < j; ++k) {
                    // 枚举切点 k，累加左右子区间最小成本与当前木棍长度
                    f[i][j] = Math.min(f[i][j], f[i][k] + f[k][j] + nums.get(j) - nums.get(i));
                }
            }
        }
        return f[0][m - 1];
    }
}