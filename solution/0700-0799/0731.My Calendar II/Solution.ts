// ============================================================================
// 731. 我的日程安排表 II - 方法一：有序差分 + 前缀和校验
//
// 【题目描述】
// 实现一个程序来存放你的日程安排。如果要添加的时间内不会导致三重预订时，则可以存储这个新的日程安排。
//
// 当三个日程安排有一些时间上的交叉时（例如三个日程安排都在同一时间内），就会产生 三重预订。
//
// 事件能够用一对整数 startTime 和 endTime 表示，在一个半开区间的时间 [startTime, endTime) 上预定。实数 x 的范围为 startTime <= x < endTime。
//
// 实现 MyCalendarTwo 类：
//
// - MyCalendarTwo() 初始化日历对象。
//
// - boolean book(int startTime, int endTime) 如果可以将日程安排成功添加到日历中而不会导致三重预订，返回 true。否则，返回 false 并且不要将该日程安排添加到日历中。
//
// 示例 1：
//
// 输入：
// ["MyCalendarTwo", "book", "book", "book", "book", "book", "book"]
// [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
// 输出：
// [null, true, true, true, false, true, true]
//
// 解释：
// MyCalendarTwo myCalendarTwo = new MyCalendarTwo();
// myCalendarTwo.book(10, 20); // 返回 True，能够预定该日程。
// myCalendarTwo.book(50, 60); // 返回 True，能够预定该日程。
// myCalendarTwo.book(10, 40); // 返回 True，该日程能够被重复预定。
// myCalendarTwo.book(5, 15); // 返回 False，该日程导致了三重预定，所以不能预定。
// myCalendarTwo.book(5, 10); // 返回 True，能够预定该日程，因为它不使用已经双重预订的时间 10。
// myCalendarTwo.book(25, 55); // 返回 True，能够预定该日程，因为时间段 [25, 40) 将被第三个日程重复预定，时间段 [40, 50) 将被单独预定，而时间段 [50, 55) 将被第二个日程重复预定。
//
// 提示：
//
// - 0 <= start < end <= 10^9
//
// - 最多调用 book 1000 次。
//
// 【算法思路】
// 把半开区间 [startTime, endTime) 的预订转化为差分事件：起点 startTime 处计数 +1，终点 endTime 处计数 -1。
// 每次尝试预订时先写入差分更新，再按时间点升序扫描所有非零事件做前缀和累加。
// 若中途前缀和 s > 2 说明出现三重预订，立即对 startTime 和 endTime 撤销本次差分修改并返回 false。
//
// 【图示推演】
// 1. book(10, 20): {10:+1, 20:-1} -> 前缀和峰值 1 <= 2 -> true
// 2. book(50, 60): {10:+1, 20:-1, 50:+1, 60:-1} -> 峰值 1 <= 2 -> true
// 3. book(10, 40): {10:+2, 20:-1, 40:-1, 50:+1, 60:-1} -> 峰值 2 <= 2 -> true
// 4. book(5, 15):  试探 {5:+1, 10:+2, 15:-1...} -> 在 10 处前缀和 1+2=3 > 2 -> 回滚返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n^2)（每次 book 扫描当前所有关键点耗时 O(n)），空间复杂度 O(n)，其中 n 为预订次数。
//
// 【语言实现说明】
// TypeScript 中使用 Record<number, number> 充当差分表，依赖非负整数属性按数值升序枚举的特性做前缀和统计，并在回滚时移除计数归零的键。
// ============================================================================

class MyCalendarTwo {
    private tm: Record<number, number> = {};

    constructor() {}

    book(startTime: number, endTime: number): boolean {
        // 在差分表对应起止时间戳分别 +1 与 -1
        this.tm[startTime] = (this.tm[startTime] ?? 0) + 1;
        this.tm[endTime] = (this.tm[endTime] ?? 0) - 1;
        let s = 0;
        for (const v of Object.values(this.tm)) {
            // 累加有序时间点的差分值，判断并发预订数是否超过 2
            s += v;
            if (s > 2) {
                // 发生三重预订时恢复原状并清理计数为 0 的时间戳键
                if (--this.tm[startTime] === 0) {
                    delete this.tm[startTime];
                }
                if (++this.tm[endTime] === 0) {
                    delete this.tm[endTime];
                }
                return false;
            }
        }
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * var obj = new MyCalendarTwo()
 * var param_1 = obj.book(startTime,endTime)
 */
