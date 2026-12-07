// ============================================================================
// 1184. 公交站间的距离 - 方法一：模拟
// 【题目描述】
// 环形公交路线上有 n 个站，按次序从 0 到 n - 1 进行编号。我们已知每一对相邻公交站之间的距离，distance[i] 表示编号为 i 的车站和编号为 (i + 1) % n 的车站之间的距离。
//
// 环线上的公交车都可以按顺时针和逆时针的方向行驶。
//
// 返回乘客从出发点 start 到目的地 destination 之间的最短距离。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：distance = [1,2,3,4], start = 0, destination = 1
// 输出：1
// 解释：公交站 0 和 1 之间的距离是 1 或 9，最小值是 1。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：distance = [1,2,3,4], start = 0, destination = 2
// 输出：3
// 解释：公交站 0 和 2 之间的距离是 3 或 7，最小值是 3。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：distance = [1,2,3,4], start = 0, destination = 3
// 输出：4
// 解释：公交站 0 和 3 之间的距离是 6 或 4，最小值是 4。
//
// 提示：
//
// - 1 <= n <= 10^4
//
// - distance.length == n
//
// - 0 <= start, destination < n
//
// - 0 <= distance[i] <= 10^4
//
// 【算法思路】
// 环形公交路线总长为 s = Σ distance[i]，任意两站之间只有顺时针与逆时针两条路径，且两者之和恒等于 s。
// 从 start 沿顺时针（下标每次 +1 取模 n）走到 destination，累计路径长 t，则另一方向路径长为 s - t，返回 min(t, s - t)。
// 【图示推演】
// 以 distance = [1, 2, 3, 4], start = 0, destination = 3 为例：
//   总长 s = 1 + 2 + 3 + 4 = 10
//   顺时针 0 -> 1 -> 2 -> 3: t = 1 + 2 + 3 = 6
//   逆时针距离 = s - t = 10 - 6 = 4 -> 返回 min(6, 4) = 4。
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn distance_between_bus_stops(distance: Vec<i32>, start: i32, destination: i32) -> i32 {
        // 计算环形公交路线总长 s
        let s: i32 = distance.iter().sum();
        let mut t = 0;
        let n = distance.len();
        let mut start = start as usize;
        let destination = destination as usize;

        while start != destination {
            // 沿顺时针累加从 start 到 destination 的距离 t
            t += distance[start];
            start = (start + 1) % n;
        }

        // 返回顺时针 t 与逆时针 s - t 的较小值
        t.min(s - t)
    }
}
