// clang-format off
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
// clang-format on

class Solution {
public:
    int distanceBetweenBusStops(vector<int>& distance, int start, int destination) {
        // 计算环形路线的总距离 s
        int s = accumulate(distance.begin(), distance.end(), 0);
        int t = 0, n = distance.size();
        while (start != destination) {
            // 沿顺时针从 start 走到 destination 累加距离 t
            t += distance[start];
            start = (start + 1) % n;
        }
        return min(t, s - t);
    }
};
