// ============================================================================
// 1229. 安排会议日程 - 方法一：排序 + 双指针
//
// 【题目描述】
// 给定两个人的空闲时间表：slots1 和 slots2，以及会议的预计持续时间 duration，请你为他们安排 时间段最早 且合适的会议时间。
//
// 如果没有满足要求的会议时间，就请返回一个 空数组。
//
// 「空闲时间」的格式是 [start, end]，由开始时间 start 和结束时间 end 组成，表示从 start 开始，到 end 结束。
//
// 题目保证数据有效：同一个人的空闲时间不会出现交叠的情况，也就是说，对于同一个人的两个空闲时间 [start1, end1] 和 [start2, end2]，要么 start1 > end2，要么 start2 > end1。
//
// 示例 1：
//
// 输入：slots1 = [[10,50],[60,120],[140,210]], slots2 = [[0,15],[60,70]], duration = 8
// 输出：[60,68]
//
// 示例 2：
//
// 输入：slots1 = [[10,50],[60,120],[140,210]], slots2 = [[0,15],[60,70]], duration = 12
// 输出：[]
//
// 提示：
//
// - 1 <= slots1.length, slots2.length <= 10^4
//
// - slots1[i].length, slots2[i].length == 2
//
// - slots1[i][0] < slots1[i][1]
//
// - slots2[i][0] < slots2[i][1]
//
// - 0 <= slots1[i][j], slots2[i][j] <= 10^9
//
// - 1 <= duration <= 10^6
//
// 【算法思路】
// 将两人的空闲区间分别按开始时间升序排序，使用双指针 i、j 同步扫描两个有序区间列表。
// 当前两段区间的交集为 [max(start1, start2), min(end1, end2)]；若交集长度 >= duration，由于区间按时间递增，该交集起点即为最早可行会议起点，直接返回 [start, start + duration]。
// 否则结束时间较早的区间不可能再与对方后续区间产生更长的有效交集，将对应指针右移一位，继续比较直到找到答案或任一列表遍历结束。
//
// 【图示推演】
// slots1 = [[10,50],[60,120],[140,210]], slots2 = [[0,15],[60,70]], duration = 8
// i=0 [10,50], j=0 [0,15]  -> 交集 [10,15], 长度 5 < 8, end2(15) < end1(50) -> j++
// i=0 [10,50], j=1 [60,70] -> 交集 [60,50], 长度 -10 < 8, end1(50) < end2(70) -> i++
// i=1 [60,120], j=1 [60,70]-> 交集 [60,70], 长度 10 >= 8 -> 返回 [60, 68]
//
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，排序开销占主导，双指针扫描为 O(m + n)。
// 空间复杂度：O(log m + log n)，为排序所需的递归栈空间。
// ============================================================================

impl Solution {
    pub fn min_available_duration(
        mut slots1: Vec<Vec<i32>>,
        mut slots2: Vec<Vec<i32>>,
        duration: i32,
    ) -> Vec<i32> {
        // 按区间开始时间升序排序两人的空闲时间表
        slots1.sort_by_key(|slot| slot[0]);
        slots2.sort_by_key(|slot| slot[0]);

        let (mut i, mut j) = (0, 0);
        let (m, n) = (slots1.len(), slots2.len());

        while i < m && j < n {
            let (start1, end1) = (slots1[i][0], slots1[i][1]);
            let (start2, end2) = (slots2[j][0], slots2[j][1]);

            // 取两段区间的交集起点（较大值）与终点（较小值）
            let start = start1.max(start2);
            let end = end1.min(end2);

            // 交集长度满足 duration，直接返回最早时间段
            if end - start >= duration {
                return vec![start, start + duration];
            }

            // 淘汰结束较早的区间，对应指针前进一位
            if end1 < end2 {
                i += 1;
            } else {
                j += 1;
            }
        }

        vec![]
    }
}
