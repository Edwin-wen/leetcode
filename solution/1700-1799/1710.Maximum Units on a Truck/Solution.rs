// ============================================================================
// 1710. 卡车上的最大单元数 - 方法一：贪心 + 排序
// 【算法思路】
// 卡车按箱子总数限制容量，为了装载最多单元数，应优先装入单箱单元数最高的箱子。
// 将 boxTypes 按每箱单元数降序排列，依次尽可能多地装入 min(truckSize, a) 个箱子并累加单元数，直到卡车装满。
// 【图示推演】
// 以 boxTypes = [[1, 3], [2, 2], [3, 1]], truckSize = 4 为例：
// 1. 排序后：[[1, 3], [2, 2], [3, 1]]
// 2. 装 1 箱 (3 单元)：ans = 3, 剩容量 3
// 3. 装 2 箱 (2 单元)：ans = 7, 剩容量 1
// 4. 装 1 箱 (1 单元)：ans = 8, 剩容量 0 -> 停止
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(log n)（排序栈空间），n 为箱子类型数。
// ============================================================================

impl Solution {
    pub fn maximum_units(mut box_types: Vec<Vec<i32>>, truck_size: i32) -> i32 {
        // 按每箱单元数降序排序
        box_types.sort_by(|a, b| b[1].cmp(&a[1]));
        let mut sum = 0;
        let mut ans = 0;
        for box_type in box_types.iter() {
            // 若当前类型箱子可全部装下则全装
            if sum + box_type[0] < truck_size {
                sum += box_type[0];
                ans += box_type[0] * box_type[1];
            } else {
                // 否则装满剩余容量并结束
                ans += (truck_size - sum) * box_type[1];
                break;
            }
        }
        ans
    }
}
