// ============================================================================
// 3531. 统计被覆盖的建筑 - 方法一：哈希表 + 排序
// 【算法思路】
// 建筑 (x, y) 在上下左右四个方向均有建筑，等价于：在横坐标为 x 的所有建筑中，存在纵坐标比 y 小和比 y 大的建筑；且在纵坐标为 y 的所有建筑中，存在横坐标比 x 小和比 x 大的建筑。
// 使用两个哈希表 g1 和 g2 分别按横坐标 x 和纵坐标 y 分组收集对应的另一维坐标，并对每组列表升序排序。
// 遍历每个建筑 (x, y)，若同时满足 l2[0] < x < l2.back() 且 l1[0] < y < l1.back()，则该建筑四个方向均被覆盖，计数加 1。
// 【图示推演】
// 以 buildings = [[1,2], [2,2], [3,2], [2,1], [2,3]] 为例：
// 1. 分组排序：g1[2] = [1, 2, 3]，g2[2] = [1, 2, 3]
// 2. 检查 (2, 2)：横坐标 1 < 2 < 3 且纵坐标 1 < 2 < 3 -> 满足四方向覆盖，ans = 1
// 3. 其余点均处于同行或同列端点，不满足严格夹在中间 -> 最终返回 1
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为建筑数量，主要开销在于对各分组列表排序。
// 空间复杂度：O(m)，哈希表存储所有建筑坐标。
// ============================================================================

public class Solution {
    public int CountCoveredBuildings(int n, int[][] buildings) {
        var g1 = new Dictionary<int, List<int>>();
        var g2 = new Dictionary<int, List<int>>();

        foreach (var b in buildings) {
            int x = b[0], y = b[1];

            // 按横坐标 x 与纵坐标 y 分别分组记录坐标
            if (!g1.ContainsKey(x)) {
                g1[x] = new List<int>();
            }
            g1[x].Add(y);

            if (!g2.ContainsKey(y)) {
                g2[y] = new List<int>();
            }
            g2[y].Add(x);
        }

        foreach (var kv in g1) {
            // 对各分组列表排序以便 O(1) 获取首尾极值
            kv.Value.Sort();
        }
        foreach (var kv in g2) {
            kv.Value.Sort();
        }

        int ans = 0;

        foreach (var b in buildings) {
            int x = b[0], y = b[1];
            var l1 = g1[x];
            var l2 = g2[y];

            // 判断当前建筑是否在同行和同列均严格处于端点之间
            if (l2[0] < x && x < l2[l2.Count - 1] &&
                l1[0] < y && y < l1[l1.Count - 1]) {
                ans++;
            }
        }

        return ans;
    }
}
