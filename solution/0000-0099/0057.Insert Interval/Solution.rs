// ============================================================================
// 57. 插入区间 - 方法一：排序 + 区间合并
//
// 【算法思路】
// 直接把新区间 newInterval 追加到 intervals 末尾，问题即化归为「56. 合并区间」。
// 将所有区间按左端点升序排列后，从左向右线性扫描，用结果列表末尾区间与当前区间比对：不重叠则直接追加，重叠则将末尾右端点更新为二者较大值。
//
// 【图示推演】
// 以 intervals = [[1,3], [6,9]], newInterval = [2,5] 为例：
// 追加并按左端排序 -> [[1,3], [2,5], [6,9]]
// 放入 [1,3] -> 读入 [2,5] 与 [1,3] 重叠，末尾更新为 [1,5]
// 读入 [6,9] 与 [1,5] 断开（5 < 6），直接追加 -> 返回 [[1,5], [6,9]]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：追加后重新排序耗时 O(n log n)，合并扫描耗时 O(n)。
// 空间复杂度 O(n)：构造合并后的区间集合与排序辅助空间。
// ============================================================================

impl Solution {
    pub fn insert(intervals: Vec<Vec<i32>>, new_interval: Vec<i32>) -> Vec<Vec<i32>> {
        let mut merged_intervals = intervals.clone();
        // 将新区间放入拷贝向量，转化为全量排序合并
        merged_intervals.push(vec![new_interval[0], new_interval[1]]);
        // sort by elem[0]
        // 按左端点排序保证重叠区间必然相邻
        merged_intervals.sort_by_key(|elem| elem[0]);
        // merge interval
        let mut result = vec![];

        for interval in merged_intervals {
            if result.is_empty() {
                result.push(interval);
                continue;
            }

            let last_elem = result.last_mut().unwrap();
            // 当前区间起点严格大于末尾右界时无交集，否则拉大末尾右界
            if interval[0] > last_elem[1] {
                result.push(interval);
            } else {
                last_elem[1] = last_elem[1].max(interval[1]);
            }
        }
        result
    }
}
