// clang-format off
// ============================================================================
// 853. 车队 - 方法一：排序
// 【算法思路】
// 车辆无法超车，因此越靠近终点的车越决定前方车队的上限。将车辆下标按起始位置 position 降序排列，从离终点最近的车开始处理。
// 计算第 i 辆车单独到达终点所需时间 t = (target - position[i]) / speed[i]。
// 若 t > pre（前方车队到达时间），说明当前车追不上前方车队，将独立形成一个新车队（ans++，更新 pre = t）；否则它会在到达终点前追上前方车队并同速行驶，不增加车队数。
//
// 【图示推演】
// target = 12, position = [10,8,0,5,3], speed = [2,4,1,1,3]
// 按位置降序: 10(v=2) ─> 8(v=4) ─> 5(v=1) ─> 3(v=3) ─> 0(v=1)
// 到达时间 t:  1.0      1.0      7.0      3.0      12.0
// 扫描判断:   1.0>0 新队(1) │ 1.0<=1 并入 │ 7.0>1 新队(2) │ 3.0<=7 并入 │ 12.0>7 新队(3)
// 最终共形成 3 个车队
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对车辆下标按位置排序。
// 空间复杂度：O(n)，用于存储排序后的下标数组。
// ============================================================================
// clang-format on

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] idx = new Integer[n];
        Arrays.setAll(idx, i -> i);
        // 对索引数组按 position 降序排列，从最靠前的车辆开始处理
        Arrays.sort(idx, (i, j) -> position[j] - position[i]);
        int ans = 0;
        double pre = 0;
        for (int i : idx) {
            // 计算无阻挡情况下到达终点的时间
            double t = 1.0 * (target - position[i]) / speed[i];
            // 若用时大于前方车队瓶颈时间 pre，则独立成队并更新 pre
            if (t > pre) {
                ++ans;
                pre = t;
            }
        }
        return ans;
    }
}