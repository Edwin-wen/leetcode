// clang-format off
// ============================================================================
// 1257. 最小公共区域 - 方法一：哈希表
//
// 【算法思路】
// 区域之间的包含关系构成一棵树，每条列表 regions[i] 的首元素是其余所有元素的直接父节点，问题等价于求两节点的最近公共祖先（LCA）。
// 先用哈希表 g 建立「子区域 -> 父区域」的映射。接着从 region1 出发不断沿父指针向上攀升至根节点，将路径上的所有祖先存入哈希集合 s。
// 最后从 region2 出发沿父指针向上攀升，遇到的第一个出现在集合 s 中的区域即为最小公共区域。
//
// 【图示推演】
// Earth -> North America -> {United States -> New York, Canada -> Quebec}
// region1 = Quebec 向上路径存入 s: {Quebec, Canada, North America, Earth}
// region2 = New York 向上: New York(不在) -> United States(不在) -> North America(命中 s) -> 返回
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为所有区域列表中的元素总数，建表与两次向上遍历均为线性。
// 空间复杂度：O(n)，用于存储父指针哈希表 g 与祖先集合 s。
// ============================================================================
// clang-format on

class Solution {
    public String findSmallestRegion(List<List<String>> regions, String region1, String region2) {
        Map<String, String> g = new HashMap<>();
        for (var r : regions) {
            String x = r.get(0);
            for (String y : r.subList(1, r.size())) {
                g.put(y, x);
            // 构建子区域指向父区域的哈希映射 g
            }
        }
        Set<String> s = new HashSet<>();
        // 将 region1 及其所有祖先加入集合 s
        for (String x = region1; x != null; x = g.get(x)) {
            s.add(x);
        }
        String x = region2;
        // 从 region2 向上追溯，首个落在 s 中的节点即为答案
        while (g.get(x) != null && !s.contains(x)) {
            x = g.get(x);
        }
        return x;
    }
}
