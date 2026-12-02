// clang-format off
// ============================================================================
// 2021. 街上最亮的位置 - 方法一：差分 + 有序扫描线
//
// 【算法思路】
// 每盏路灯照亮闭区间 [pos - range, pos + range]，由于坐标范围达 [-10^8, 10^8]，使用差分映射 d 记录离散端点变化：d[l] += 1，d[r + 1] -= 1。
// 按坐标从小到大扫描所有事件点，累加前缀和 s 得到当前位置的亮度；仅当 s 严格大于历史最大亮度 mx 时更新 mx 与 ans，从而自然保证亮度相同时返回最小坐标。
//
// 【图示推演】
// 以 lights = [[-3,2], [1,2], [3,3]] 为例，区间 [-5,-1], [-1,3], [0,6]：
//   差分事件：-5(+1), -1(+1), 0(0), 4(-1), 7(-1)
//   扫描：-5(s=1, mx=1, ans=-5) -> -1(s=2, mx=2, ans=-1) -> 0(s=2 不更新)
//   最终最亮且最左位置 ans = -1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为路灯数量，排序事件点占主导。
// 空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int brightestPosition(int[][] lights) {
        TreeMap<Integer, Integer> d = new TreeMap<>();
        for (var x : lights) {
            int l = x[0] - x[1], r = x[0] + x[1];
            // 用 TreeMap 按坐标有序记录闭区间 [l, r] 的差分增量
            d.merge(l, 1, Integer::sum);
            d.merge(r + 1, -1, Integer::sum);
        }
        int ans = 0, s = 0, mx = 0;
        for (var x : d.entrySet()) {
            int v = x.getValue();
            // 累加前缀和得到当前坐标的实时亮度 s
            s += v;
            // 仅当严格大于 mx 时更新 ans，确保相同最大亮度取最小坐标
            if (mx < s) {
                mx = s;
                ans = x.getKey();
            }
        }
        return ans;
    }
}