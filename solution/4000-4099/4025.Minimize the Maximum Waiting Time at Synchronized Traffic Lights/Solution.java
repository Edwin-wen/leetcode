// clang-format off
// ============================================================================
// 4025. 交通灯的最大等待时间 - 方法一：贪心
// 【算法思路】
// 所有信号灯周期同步且长度为 period，设最长绿灯时长为 mx = max(lights)。
// 对每辆车计算周期内余数 r = arrivalTime[j] % period：若 r < mx，可分配给绿灯最长的灯使等待为 0；若 r >= mx，则无论分配给哪盏灯都已错过绿灯，等待时间均为 period - r。
// 因此最小惩罚值即所有满足 r >= mx 的车辆中 period - r 的最大值（若无则为 0）。
// 【图示推演】
// 示例 period = 8, lights = [2, 3], arrivalTime = [2, 5, 8, 11]：
//   最长绿灯 mx = 3
//   x=2  -> r=2 < 3  -> 分给绿灯 3，等待 0
//   x=5  -> r=5 >= 3 -> 错过所有绿灯，等待 8-5 = 3
//   x=8  -> r=0 < 3  -> 等待 0；x=11 -> r=3 >= 3 -> 等待 8-3 = 5
//   最大等待时间为 max(0, 3, 0, 5) = 5
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n、m 分别为 lights 与 arrivalTime 的长度。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int minPenalty(int period, int[] lights, int[] arrivalTime) {
        int mx = 0;
        // 遍历 lights 求出最长绿灯持续时间 mx
        for (int x : lights) {
            mx = Math.max(mx, x);
        }

        int ans = 0;

        for (int x : arrivalTime) {
            // 计算汽车到达时间对周期 period 的余数
            int r = x % period;

            // r >= mx 时对所有信号灯均需等待 period - r，取最大值
            if (r >= mx) {
                ans = Math.max(ans, period - r);
            }
        }

        return ans;
    }
}