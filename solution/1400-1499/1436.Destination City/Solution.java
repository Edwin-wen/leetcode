// clang-format off
// ============================================================================
// 1436. 旅行终点站 - 方法一：哈希集合
// 【题目描述】
// 给你一份旅游线路图，该线路图中的旅行线路用数组 paths 表示，其中 paths[i] = [cityA_i, cityB_i] 表示该线路将会从 cityA_i 直接前往 cityB_i 。请你找出这次旅行的终点站，即没有任何可以通往其他城市的线路的城市。
//
// 题目数据保证线路图会形成一条不存在循环的线路，因此恰有一个旅行终点站。
//
// 示例 1：
//
// 输入：paths = [["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]
// 输出："Sao Paulo"
// 解释：从 "London" 出发，最后抵达终点站 "Sao Paulo" 。本次旅行的路线是 "London" -> "New York" -> "Lima" -> "Sao Paulo" 。
//
// 示例 2：
//
// 输入：paths = [["B","C"],["D","B"],["C","A"]]
// 输出："A"
// 解释：所有可能的线路是：
// "D" -> "B" -> "C" -> "A".
// "B" -> "C" -> "A".
// "C" -> "A".
// "A".
// 显然，旅行终点站是 "A" 。
//
// 示例 3：
//
// 输入：paths = [["A","Z"]]
// 输出："Z"
//
// 提示：
//
// - 1 <= paths.length <= 100
//
// - paths[i].length == 2
//
// - 1 <= cityA_i.length, cityB_i.length <= 10
//
// - cityA_i != cityB_i
//
// - 所有字符串均由大小写英文字母和空格字符组成。
//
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
