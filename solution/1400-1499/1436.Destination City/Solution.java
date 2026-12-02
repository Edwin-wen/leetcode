// clang-format off
// ============================================================================
// 1436. 旅行终点站 - 方法一：哈希集合
// 【算法思路】
// 旅行终点站没有任何出边，即它一定不会作为任何一条线路的起点 cityAi 出现。
// 先遍历所有路径将全部起点 cityAi 存入哈希集合 s，再遍历所有终点 cityBi，第一个不在 s 中的城市即为终点站。
// 【图示推演】
// paths = [[「B」,「C」], [「D」,「B」], [「C」,「A」]]
// 第 1 步收集起点集合：s = {「B」, 「D」, 「C」}
// 第 2 步检查终点：「C」在 s 中， 「B」在 s 中， 「A」不在 s 中 -> 返回 「A」
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为路径条数。
// ============================================================================
// clang-format on

class Solution {
    public String destCity(List<List<String>> paths) {
        Set<String> s = new HashSet<>();
        for (var p : paths) {
            // 将所有起点城市存入哈希集合
            s.add(p.get(0));
        }
        for (int i = 0;; ++i) {
            var b = paths.get(i).get(1);
            // 查找不在起点集合中的终点城市
            if (!s.contains(b)) {
                return b;
            }
        }
    }
}
