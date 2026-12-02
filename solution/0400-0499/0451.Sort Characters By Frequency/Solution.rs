// ============================================================================
// 451. 根据字符出现频率排序 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 先使用哈希表 cnt 统计字符串 s 中每个不同字符出现的次数。
// 提取所有出现过的字符（或键值对），按照它们在 cnt 中记录的出现频次降序排序；由于字符集大小 k 远小于字符串长度 n，对不同字符排序非常高效。
// 按排序后的顺序将每个字符重复其出现次数次，拼接成最终结果字符串。
//
// 【图示推演】
// 以 s = 「tree」 为例：
// 1) 频次统计: {「t」: 1, 「r」: 1, 「e」: 2}
// 2) 按频次降序排列字符: [「e」(2), 「t」(1), 「r」(1)]
// 3) 重复拼接: 「e」*2 + 「t」*1 + 「r」*1 -> 「eetr」（或「eert」）
//
// 【复杂度分析】
// 时间复杂度：O(n + k log k)，其中 n 为字符串长度，k 为不同字符种数（本题至多 62 种）。
// 空间复杂度：O(n + k)，哈希表占用 O(k) 空间，构造结果字符串需要 O(n) 空间。
// ============================================================================

use std::collections::HashMap;
impl Solution {
    pub fn frequency_sort(s: String) -> String {
        let mut cnt = HashMap::new();
        // 遍历字符串统计每个字符的频次到 HashMap
        for c in s.chars() {
            cnt.insert(c, cnt.get(&c).unwrap_or(&0) + 1);
        }
        let mut cs = cnt.into_iter().collect::<Vec<(char, i32)>>();
        // 将键值对转为数组并按频次降序排序
        cs.sort_unstable_by(|(_, a), (_, b)| b.cmp(&a));
        cs.into_iter()
            .map(|(c, v)| vec![c; v as usize].into_iter().collect::<String>())
            .collect()
    }
}
