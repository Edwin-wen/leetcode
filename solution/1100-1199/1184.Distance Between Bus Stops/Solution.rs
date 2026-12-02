// ============================================================================
// 1184. 公交站间的距离 - 方法一：模拟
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
