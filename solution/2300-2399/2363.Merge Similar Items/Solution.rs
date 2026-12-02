// ============================================================================
// 2363. 合并相似的物品 - 方法一：哈希表或数组
//
// 【算法思路】
// 物品价值范围不超过 1000，可用定长计数数组 cnt（或哈希表）分别遍历 items1 和 items2，将相同价值 value 对应的重量 weight 累加到 cnt[value]。
// 最后从小到大枚举所有价值，将重量大于 0 的 [value, cnt[value]] 依次加入结果数组，自然满足按价值升序排列的要求。
//
// 【图示推演】
// 示例：items1 = [[1,1], [4,5], [3,8]], items2 = [[3,1], [1,5]]
// 1. 累加 items1：cnt[1]=1, cnt[3]=8, cnt[4]=5
// 2. 累加 items2：cnt[1]=6, cnt[3]=9, cnt[4]=5
// 3. 按价值升序收集非零项：[[1,6], [3,9], [4,5]]
//
// 【复杂度分析】
// 时间复杂度：O(n + m + C)（数组计数）或 O((n + m) log(n + m))（哈希表排序），其中 C = 1000 为最大价值。
// 空间复杂度：O(C) 或 O(n + m)。
// ============================================================================

impl Solution {
    pub fn merge_similar_items(items1: Vec<Vec<i32>>, items2: Vec<Vec<i32>>) -> Vec<Vec<i32>> {
        let mut count = [0; 1001];
        for item in items1.iter() {
            // 累加 items1 中各价值对应的重量
            count[item[0] as usize] += item[1];
        }
        for item in items2.iter() {
            // 累加 items2 中各价值对应的重量
            count[item[0] as usize] += item[1];
        }
        count
            .iter()
            .enumerate()
            .filter_map(|(i, &v)| {
                if v == 0 {
                    return None;
                }
                // 过滤出重量非零的项并按价值升序收集
                Some(vec![i as i32, v])
            })
            .collect()
    }
}
