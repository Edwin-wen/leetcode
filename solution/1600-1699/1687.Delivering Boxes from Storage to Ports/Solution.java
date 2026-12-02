// clang-format off
// ============================================================================
// 1687. 从仓库到码头运输箱子 - 方法一：动态规划
//
// 【算法思路】
// 设 f[i] 表示运送完前 i 个箱子并返回仓库的最少行程数，ws[i] 为前 i 个箱子的重量前缀和，cs[i] 为前 i+1 个箱子中相邻码头不同的次数前缀和。
// 若最后一趟运送第 j+1 到第 i 个箱子，往返仓库需 2 趟，码头间切换需 cs[i-1] - cs[j] 趟。
// 枚举合法分界点 j ∈ [max(0, i-maxBoxes), i-1] 且满足 ws[i] - ws[j] <= maxWeight，转移 f[i] = min(f[i], f[j] + cs[i-1] - cs[j] + 2)。
//
// 【图示推演】
// 以 boxes = [[1,1],[2,1],[1,1]], maxBoxes = 3, maxWeight = 3 为例：
//   ws = [0, 1, 2, 3]，cs = [0, 1, 2]
//   f[0]=0 -> f[1]=f[0]+0-0+2=2 -> f[2]=min(f[0]+1+2, f[1]+0+2)=3
//   f[3]=min(f[0]+2+2, f[1]+1+2, f[2]+0+2) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n * maxBoxes)，最坏 O(n^2)，仅作朴素 DP 基线。
// 空间复杂度：O(n)，前缀和与 DP 数组空间。
// ============================================================================
// clang-format on

class Solution {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.length;
        long[] ws = new long[n + 1];
        int[] cs = new int[n];
        for (int i = 0; i < n; ++i) {
            int p = boxes[i][0], w = boxes[i][1];
            // 预处理重量前缀和 ws 与码头切换前缀和 cs
            ws[i + 1] = ws[i] + w;
            if (i < n - 1) {
                cs[i + 1] = cs[i] + (p != boxes[i + 1][0] ? 1 : 0);
            }
        }
        int[] f = new int[n + 1];
        Arrays.fill(f, 1 << 30);
        f[0] = 0;
        // 检查重量约束后枚举上一趟分界点 j
        for (int i = 1; i <= n; ++i) {
            for (int j = Math.max(0, i - maxBoxes); j < i; ++j) {
                if (ws[i] - ws[j] <= maxWeight) {
                    // 转移计算运送前 i 个箱子的最少行程
                    f[i] = Math.min(f[i], f[j] + cs[i - 1] - cs[j] + 2);
                }
            }
        }
        return f[n];
    }
}
