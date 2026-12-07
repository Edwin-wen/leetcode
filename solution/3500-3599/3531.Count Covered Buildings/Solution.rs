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

use std::collections::HashMap;

impl Solution {
    pub fn count_covered_buildings(_n: i32, buildings: Vec<Vec<i32>>) -> i32 {
        let mut g1: HashMap<i32, Vec<i32>> = HashMap::new();
        let mut g2: HashMap<i32, Vec<i32>> = HashMap::new();

        for b in &buildings {
            let x = b[0];
            let y = b[1];
            // 按 x 和 y 分别分组收集同行/同列坐标
            g1.entry(x).or_insert(Vec::new()).push(y);
            g2.entry(y).or_insert(Vec::new()).push(x);
        }

        for v in g1.values_mut() {
            // 对各分组排序以 O(1) 读取极值
            v.sort();
        }
        for v in g2.values_mut() {
            v.sort();
        }

        let mut ans: i32 = 0;

        for b in &buildings {
            let x = b[0];
            let y = b[1];

            let l1 = g1.get(&x).unwrap();
            let l2 = g2.get(&y).unwrap();

            // 当四个方向均存在建筑（严格夹在首尾之间）时计数加 1
            if l2[0] < x && x < l2[l2.len() - 1] && l1[0] < y && y < l1[l1.len() - 1] {
                ans += 1;
            }
        }

        ans
    }
}
