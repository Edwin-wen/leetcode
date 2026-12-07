// clang-format off
// ============================================================================
// 4024. 最近的可用无人机 - 方法一：遍历
// 【算法思路】
// 遍历每架无人机，计算其与目标坐标的曼哈顿距离 d = |x - tx| + |y - ty|。
// 仅当 d <= range 时无人机可达；维护最小距离 mn 与对应下标 ans，且只在 d < mn 时更新，从而在距离并列时自动保留较小下标。
// 【图示推演】
// 示例 drones = [[0,0,8],[2,2,9]], target = [3,4]：
//   i=0: (0,0,r=8) -> d = |0-3|+|0-4| = 7 <= 8，更新 mn=7, ans=0
//   i=1: (2,2,r=9) -> d = |2-3|+|2-4| = 3 <= 9 且 3 < 7，更新 mn=3, ans=1
//   遍历结束，返回 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为无人机数量，单次线性遍历完成。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        // 初始化答案为 -1，最小距离为整型最大值
        int ans = -1;
        int mn = Integer.MAX_VALUE;
        int tx = target[0], ty = target[1];

        for (int i = 0; i < drones.length; i++) {
            int x = drones[i][0];
            int y = drones[i][1];
            int r = drones[i][2];

            // 计算曼哈顿距离 d = |x-tx| + |y-ty|
            int d = Math.abs(x - tx) + Math.abs(y - ty);

            // 可达且距离严格更小时更新，自动保留较小下标
            if (d <= r && mn > d) {
                ans = i;
                mn = d;
            }
        }

        return ans;
    }
}