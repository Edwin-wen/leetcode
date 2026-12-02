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

use std::collections::{HashMap, HashSet};

impl Solution {
    pub fn find_smallest_region(
        regions: Vec<Vec<String>>,
        region1: String,
        region2: String,
    ) -> String {
        let mut g: HashMap<String, String> = HashMap::new();

        for r in &regions {
            let x = &r[0];
            for y in &r[1..] {
                // 建立子区域到父区域的映射表 g
                g.insert(y.clone(), x.clone());
            }
        }

        let mut s: HashSet<String> = HashSet::new();
        let mut x = Some(region1);
        // 从 region1 向上遍历至根，将路径节点全部加入集合 s
        while let Some(region) = x {
            s.insert(region.clone());
            x = g.get(&region).cloned();
        }

        let mut x = Some(region2);
        while let Some(region) = x {
            // 从 region2 向上追溯，首次在 s 中命中即返回
            if s.contains(&region) {
                return region;
            }
            x = g.get(&region).cloned();
        }

        String::new()
    }
}
