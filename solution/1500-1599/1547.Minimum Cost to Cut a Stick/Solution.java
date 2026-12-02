// clang-format off
// ============================================================================
// 1547. 切棍子的最小成本 - 方法一：动态规划（区间 DP）
//
// 【算法思路】
// 1. 将木棍两端 0 和 n 加入 cuts 数组并升序排序，得到 m 个端点；区间 [cuts[i], cuts[j]] 的长度即为 cuts[j] - cuts[i]。
// 2. 定义 f[i][j] 表示完成开区间 (cuts[i], cuts[j]) 内所有切割的最小成本；相邻端点间无切点时 f[i][i+1] = 0。
// 3. 按区间跨度 l = j - i 从 2 到 m - 1 递增枚举，对每个区间枚举第一刀切点 k ∈ (i, j)，状态转移：f[i][j] = min(f[i][k] + f[k][j] + cuts[j] - cuts[i])。
//
// 【图示推演】
// n = 7, cuts = [1, 3, 4, 5] -> 排序加端点: [0, 1, 3, 4, 5, 7] (m = 6)
// l = 2: f[0][2]=3, f[1][3]=3, f[2][4]=2, f[3][5]=3
// l = 3: f[0][3]=min(0+3, 3+0)+4=7, f[1][4]=min(0+2, 3+0)+4=6, f[2][5]=min(0+3, 2+0)+4=6
// l = 4: f[0][4]=min(0+6, 3+2, 7+0)+5=10, f[1][5]=min(0+6, 3+3, 6+0)+6=12
// l = 5: f[0][5]=min(0+12, 3+6, 7+3, 10+0)+7 = 9 + 7 = 16
//
// 【复杂度分析】
// - 时间复杂度：O(m^3)，其中 m = cuts.length + 2，三层循环分别枚举跨度、左端点与切点。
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
        // 按区间跨度 l 从小到大枚举，确保子区间先计算
        for (int l = 2; l < m; ++l) {
            for (int i = 0; i + l < m; ++i) {
                int j = i + l;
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