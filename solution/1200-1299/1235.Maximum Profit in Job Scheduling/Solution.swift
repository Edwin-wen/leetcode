// ============================================================================
// 1235. 规划兼职工作 - 方法二：动态规划 + 二分查找
//
// 【题目描述】
// 你打算利用空闲时间来做兼职工作赚些零花钱。
//
// 这里有 n 份兼职工作，每份工作预计从 startTime[i] 开始到 endTime[i] 结束，报酬为 profit[i]。
//
// 给你一份兼职工作表，包含开始时间 startTime，结束时间 endTime 和预计报酬 profit 三个数组，请你计算并返回可以获得的最大报酬。
//
// 注意，时间上出现重叠的 2 份工作不能同时进行。
//
// 如果你选择的工作在时间 X 结束，那么你可以立刻进行在时间 X 开始的下一份工作。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：startTime = [1,2,3,3], endTime = [3,4,5,6], profit = [50,10,40,70]
// 输出：120
// 解释：
// 我们选出第 1 份和第 4 份工作，
// 时间范围是 [1-3]+[3-6]，共获得报酬 120 = 50 + 70。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：startTime = [1,2,3,4,6], endTime = [3,5,10,6,9], profit = [20,20,100,70,60]
// 输出：150
// 解释：
// 我们选择第 1，4，5 份工作。
// 共获得报酬 150 = 20 + 70 + 60。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：startTime = [1,1,1], endTime = [2,3,4], profit = [5,6,4]
// 输出：6
//
// 提示：
//
// - 1 <= startTime.length == endTime.length == profit.length <= 5 * 10^4
//
// - 1 <= startTime[i] < endTime[i] <= 10^9
//
// - 1 <= profit[i] <= 10^4
//
// 【算法思路】
// 将所有兼职工作按结束时间升序排序，定义 dp[i] 表示前 i 份工作中能获得的最大报酬，初始 dp[0] = 0。
// 遍历第 i 份工作（0-based）：若不做，最大报酬为 dp[i]；若做，在前面已排序的工作中二分查找结束时间 <= startTime[i] 的工作数量 j（即首个 endTime > startTime[i] 的下标），最大报酬为 dp[j] + profit[i]。
// 状态转移方程为 dp[i + 1] = max(dp[i], dp[j] + profit[i])，最终返回 dp[n]。
//
// 【图示推演】
// 按结束时间排序: jobs = [(1,3,50), (2,4,10), (3,5,40), (3,6,70)]
// i=0 (1,3,50): j=0 -> dp[1] = max(0, dp[0]+50) = 50
// i=1 (2,4,10): j=0 -> dp[2] = max(50, dp[0]+10) = 50
// i=2 (3,5,40): j=1 -> dp[3] = max(50, dp[1]+40) = 90
// i=3 (3,6,70): j=1 -> dp[4] = max(90, dp[1]+70) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与每次状态的二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储排序后的工作数组与 dp 数组。
//
// 【语言实现说明】
// Swift 版本采用方法二：按结束时间升序排序，维护前缀最大报酬数组 profits，并对排序后的结束时间二分查找。
// ============================================================================

class Solution {

    func binarySearch<T: Comparable>(inputArr: [T], searchItem: T) -> Int? {
        var lowerIndex = 0
        var upperIndex = inputArr.count - 1

        while lowerIndex < upperIndex {
            let currentIndex = (lowerIndex + upperIndex) / 2
            if inputArr[currentIndex] <= searchItem {
                lowerIndex = currentIndex + 1
            } else {
                upperIndex = currentIndex
            }
        }

        if inputArr[upperIndex] <= searchItem {
            return upperIndex + 1
        }
        return lowerIndex
    }

    func jobScheduling(_ startTime: [Int], _ endTime: [Int], _ profit: [Int]) -> Int {
        let zipList = zip(zip(startTime, endTime), profit)
        var table: [(startTime: Int, endTime: Int, profit: Int, cumsum: Int)] = []

        for ((x, y), z) in zipList {
            table.append((x, y, z, 0))
        }
        // 按结束时间升序排序所有工作
        table.sort(by: { $0.endTime < $1.endTime })
        let sortedEndTime = endTime.sorted()

        var profits: [Int] = [0]
        for iJob in table {
            // 在有序结束时间中二分查找 <= 当前开始时间的工作数量
            let index: Int! = binarySearch(inputArr: sortedEndTime, searchItem: iJob.startTime)
            // 比较不选当前工作与选当前工作衔接前序最优解的报酬
            if profits.last! < profits[index] + iJob.profit {
                profits.append(profits[index] + iJob.profit)
            } else {
                profits.append(profits.last!)
            }
        }
        return profits.last!
    }
}
