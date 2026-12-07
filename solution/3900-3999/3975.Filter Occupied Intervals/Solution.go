// ============================================================================
// 3975. 筛选忙碌区间 - 方法一：区间合并
// 【算法思路】
// 先将所有忙碌区间按左端点升序排序，再合并重叠或相接的区间（由于区间包含整数端点，当 last[1] + 1 >= cur[0] 时即可合并），得到互不重叠且按升序排列的忙碌区间集合 busy。
// 随后遍历 busy 中的每个区间 [s, e]，从中移除空闲区间 [freeStart, freeEnd]：若无交集则完整保留；若有交集，则分别保留左侧剩余部分 [s, freeStart - 1]（当 s < freeStart）和右侧剩余部分 [freeEnd + 1, e]（当 e > freeEnd）。
// 【图示推演】
// 示例：occupiedIntervals = [[2,6],[4,8],[10,10],[10,12],[14,16]], free = [7, 11]
// 1. 排序并合并重叠/相接区间：
//    [2,6] + [4,8] -> [2,8]；[10,10] + [10,12] -> [10,12]；[14,16] 独立
//    得到 busy = [[2,8], [10,12], [14,16]]
// 2. 移除空闲区间 [7, 11]：
//    [2,8]   左侧保留 [2,6]，右侧无剩余 -> [2,6]
//    [10,12] 左侧无剩余，右侧保留 [12,12] -> [12,12]
//    [14,16] 与 [7,11] 无交集 -> [14,16]
// 最终返回 [[2,6], [12,12], [14,16]]。
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组 occupiedIntervals 的长度。
// ============================================================================

func filterOccupiedIntervals(occupiedIntervals [][]int, freeStart int, freeEnd int) [][]int {
    // 按区间左端点升序排序
    sort.Slice(occupiedIntervals, func(i, j int) bool {
        return occupiedIntervals[i][0] < occupiedIntervals[j][0]
    })

    busy := [][]int{occupiedIntervals[0]}

    for i := 1; i < len(occupiedIntervals); i++ {
        cur := occupiedIntervals[i]
        last := &busy[len(busy)-1]

        // 与上一区间不重叠且不相接，开启新的忙碌区间
        if (*last)[1]+1 < cur[0] {
            busy = append(busy, cur)
        } else {
            // 重叠或相接时扩展上一区间的右端点
            if cur[1] > (*last)[1] {
                (*last)[1] = cur[1]
            }
        }
    }

    ans := [][]int{}

    for _, it := range busy {
        s, e := it[0], it[1]

        // 与空闲区间无交集，完整加入结果
        if e < freeStart || s > freeEnd {
            ans = append(ans, []int{s, e})
        } else {
            // 裁剪保留空闲区间左侧的忙碌段
            if s < freeStart {
                ans = append(ans, []int{s, freeStart - 1})
            }
            // 裁剪保留空闲区间右侧的忙碌段
            if e > freeEnd {
                ans = append(ans, []int{freeEnd + 1, e})
            }
        }
    }

    return ans
}