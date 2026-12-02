// ============================================================================
// 1229. 安排会议日程 - 方法一：排序 + 双指针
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

function minAvailableDuration(slots1: number[][], slots2: number[][], duration: number): number[] {
    // 将两人的空闲时间表按开始时间升序排序
    slots1.sort((a, b) => a[0] - b[0]);
    slots2.sort((a, b) => a[0] - b[0]);
    const [m, n] = [slots1.length, slots2.length];
    let [i, j] = [0, 0];
    while (i < m && j < n) {
        const [start1, end1] = slots1[i];
        const [start2, end2] = slots2[j];
        // 计算当前两段区间的交集范围 [start, end]
        const start = Math.max(start1, start2);
        const end = Math.min(end1, end2);
        // 若交集长度满足会议时长，返回最早可行时段
        if (end - start >= duration) {
            return [start, start + duration];
        }
        // 结束时间更早的区间无后续价值，移动其指针
        if (end1 < end2) {
            i++;
        } else {
            j++;
        }
    }
    return [];
}
