// clang-format off
// ============================================================================
// 1257. 最小公共区域 - 方法一：哈希表
//
// 【题目描述】
// 给你一些区域列表 regions ，每个列表的第一个区域都 直接 包含这个列表内所有其他区域。
//
// 如果一个区域 x 直接包含区域 y，并且区域 y 直接包含区域 z，那么说区域 x 间接 包含区域 z。请注意，区域 x 也 间接 包含所有在 y 中 间接 包含的区域。
//
// 很自然地，如果区域 x 包含区域 y ，那么区域 x 比区域 y 大。同时根据定义，区域 x 包含自身。
//
// 给定两个区域 region1 和 region2 ，找到同时包含这两个区域的 最小 区域。
//
// 数据同样保证最小区域一定存在。
//
// 示例 1：
//
// 输入：
// regions = [["Earth","North America","South America"],
// ["North America","United States","Canada"],
// ["United States","New York","Boston"],
// ["Canada","Ontario","Quebec"],
// ["South America","Brazil"]],
// region1 = "Quebec",
// region2 = "New York"
// 输出："North America"
//
// 示例 2：
//
// 输入：regions = [["Earth", "North America", "South America"],["North America", "United States", "Canada"],["United States", "New York", "Boston"],["Canada", "Ontario", "Quebec"],["South America", "Brazil"]], region1 = "Canada", region2 = "South America"
// 输出："Earth"
//
// 提示：
//
// - 2 <= regions.length <= 10^4
//
// - 2 <= regions[i].length <= 20
//
// - 1 <= regions[i][j].length, region1.length, region2.length <= 20
//
// - region1 != region2
//
// - regions[i][j]，region1 和 region2 由英语字母组成。
//
// - 输入保证存在一个区域直接或间接包含所有其他区域。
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
public:
    string findSmallestRegion(vector<vector<string>>& regions, string region1, string region2) {
        unordered_map<string, string> g;
        for (const auto& r : regions) {
            string x = r[0];
            for (size_t i = 1; i < r.size(); ++i) {
                // 建立子区域到直接父区域的映射表 g
                g[r[i]] = x;
            }
        }
        unordered_set<string> s;
        // 从 region1 沿父指针走到根，记录所有祖先到集合 s
        for (string x = region1; !x.empty(); x = g[x]) {
            s.insert(x);
        }
        string x = region2;
        // 从 region2 向上查找，首次命中集合 s 即为最近公共祖先
        while (!g[x].empty() && s.find(x) == s.end()) {
            x = g[x];
        }
        return x;
    }
};
