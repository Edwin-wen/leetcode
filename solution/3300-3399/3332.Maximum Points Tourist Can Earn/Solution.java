// clang-format off
// ============================================================================
// 3332. 旅客可以得到的最多点数 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示第 i 天结束时停留在城市 j 可获得的最多点数（i 从 1 到 k，第 0 天表示尚未开始，f[0][j] = 0）。
// 第 i 天到达城市 j 有两种来源：前一天在城市 j 并选择停留，获得 stayScore[i - 1][j]；或前一天在另一城市 h (h != j) 并迁往 j，获得 travelScore[h][j]。
// 枚举天数 i、当前城市 j 与前一天城市 h 取最大值转移，最终答案为 max(f[k][0..n-1])。
// 【图示推演】
// 示例：n = 3, k = 2, stayScore = [[3,4,2],[2,1,2]], travelScore = [[0,2,1],[2,0,4],[3,2,0]]
// 初始第 0 天：f[0] = [0, 0, 0]
// 第 1 天(i=1)：f[1][0]=max(0+3,0+2,0+3)=3, f[1][1]=max(0+2,0+4,0+2)=4, f[1][2]=max(0+1,0+4,0+2)=4
// 第 2 天(i=2)：f[2][2]=max(f[1][0]+1=4, f[1][1]+4=8, f[1][2]+2=6)=8
// 最终答案：max(f[2]) = 8
// 【复杂度分析】
// 时间复杂度：O(k * n^2)，共 k 天，每天枚举当前城市 j 与来源城市 h。
// 空间复杂度：O(k * n)，DP 表 f 的大小。
// ============================================================================
// clang-format on

class Solution {
    public int maxScore(int n, int k, int[][] stayScore, int[][] travelScore) {
        int[][] f = new int[k + 1][n];
        for (var g : f) {
            Arrays.fill(g, Integer.MIN_VALUE);
        }
        // 第 0 天可从任意城市出发，初始点数均为 0
        Arrays.fill(f[0], 0);
        for (int i = 1; i <= k; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int h = 0; h < n; ++h) {
                    // 枚举前一天所在城市 h，按停留或迁往 j 转移最大点数
                    f[i][j] = Math.max(
                        f[i][j], f[i - 1][h] + (j == h ? stayScore[i - 1][j] : travelScore[h][j]));
                }
            }
        }
        // 返回第 k 天结束时各城市的最大点数
        return Arrays.stream(f[k]).max().getAsInt();
    }
}
