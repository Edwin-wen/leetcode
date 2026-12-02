// ============================================================================
// 731. 我的日程安排表 II - 方法一：有序差分 + 前缀和校验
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
