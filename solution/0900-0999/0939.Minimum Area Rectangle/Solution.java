// clang-format off
// ============================================================================
// 939. 最小面积矩形 - 方法一：哈希表 + 排序 + 枚举
//
// 【算法思路】
// 平行于坐标轴的矩形由两条垂直线 x1 < x2 上的同一对纵坐标 (y1, y2) 唯一确定。
// 先将所有点按横坐标 x 分组存入映射 d[x] 中，并对 x 从小到大排序（或直接用有序映射）。
// 按 x 升序扫描每条垂直线：先将当前垂直线上的所有 y 值排序，再两重循环枚举所有有序点对 (y1, y2)（满足 y1 < y2）。
// 用哈希表 pos 记录点对 (y1, y2) 最近一次出现的横坐标：若此前已出现过于 x1，则当前可构成面积为 (x - x1) * (y2 - y1) 的矩形并更新最小值；随后将 pos[(y1, y2)] 更新为当前 x（更靠右的垂直线能让后续矩形宽度更小）。
//
// 【图示推演】
// 以 points = [[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]] 为例：
// 按 x 分组：d[1]=[1,3], d[3]=[1,3], d[4]=[1,3]
//   x=1：点对 (1,3) 未出现 ──> pos[(1,3)] = 1
//   x=3：点对 (1,3) 曾出现于 x1=1 ──> 面积 = (3-1)*(3-1) = 4, ans=4；更新 pos[(1,3)] = 3
//   x=4：点对 (1,3) 最近出现于 x1=3 ──> 面积 = (4-3)*(3-1) = 2, ans=2；更新 pos[(1,3)] = 4
// 最终返回最小面积 2。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个点对在不同 x 上的枚举总次数不超过 O(n^2)（若单列全聚集则不超过 n(n-1)/2 对）；空间复杂度：O(n^2)，哈希表 pos 最多记录 O(n^2) 个不同的纵坐标点对。
//
// 【语言实现说明】
// Java 使用 TreeMap 自动对横坐标排序，并利用坐标上限 40000 将 (y1, y2) 编码为 y1 * 40001 + y2 作为 HashMap 的整数键。
// ============================================================================
// clang-format on

class Solution {
    public int minAreaRect(int[][] points) {
        // 利用 TreeMap 按横坐标 x 升序分组收集所有纵坐标
        TreeMap<Integer, List<Integer>> d = new TreeMap<>();
        for (var p : points) {
            int x = p[0], y = p[1];
            d.computeIfAbsent(x, k -> new ArrayList<>()).add(y);
        }
        Map<Integer, Integer> pos = new HashMap<>();
        int ans = 1 << 30;
        for (var e : d.entrySet()) {
            int x = e.getKey();
            var ys = e.getValue();
            // 排序当前竖线的纵坐标并枚举所有 (y1, y2) 组合
            Collections.sort(ys);
            int n = ys.size();
            for (int i = 0; i < n; ++i) {
                int y1 = ys.get(i);
                for (int j = i + 1; j < n; ++j) {
                    int y2 = ys.get(j);
                    int p = y1 * 40001 + y2;
                    // 用最近一次出现的横坐标计算最小面积并更新映射
                    if (pos.containsKey(p)) {
                        ans = Math.min(ans, (x - pos.get(p)) * (y2 - y1));
                    }
                    pos.put(p, x);
                }
            }
        }
        return ans == 1 << 30 ? 0 : ans;
    }
}