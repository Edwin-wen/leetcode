// ============================================================================
// 346. 数据流中的移动平均值 - 方法一：循环数组
//
// 【题目描述】
// 给定一个整数数据流和一个窗口大小，根据该滑动窗口的大小，计算其所有整数的移动平均值。
//
// 实现 MovingAverage 类：
//
// - MovingAverage(int size) 用窗口大小 size 初始化对象。
//
// - double next(int val) 计算并返回数据流中最后 size 个值的移动平均值。
//
// 示例：
//
// 输入：
// ["MovingAverage", "next", "next", "next", "next"]
// [[3], [1], [10], [3], [5]]
// 输出：
// [null, 1.0, 5.5, 4.66667, 6.0]
//
// 解释：
// MovingAverage movingAverage = new MovingAverage(3);
// movingAverage.next(1); // 返回 1.0 = 1 / 1
// movingAverage.next(10); // 返回 5.5 = (1 + 10) / 2
// movingAverage.next(3); // 返回 4.66667 = (1 + 10 + 3) / 3
// movingAverage.next(5); // 返回 6.0 = (10 + 3 + 5) / 3
//
// 提示：
//
// - 1
//
// - -10^5
//
// - 最多调用 next 方法 10^4 次
//
// 【算法思路】
// 维护长度为 size 的定长数组 data、当前窗口元素总和 s 以及累计插入次数 cnt。
// 每次调用 next(val) 时，新元素应当写入循环下标 i = cnt % size（恰好覆盖最早进入窗口的旧元素 data[i]）。
// 直接更新窗口和 s += val - data[i]，写入 data[i] = val 并递增 cnt；当前窗口实际有效元素个数为 min(cnt, size)，据此在 O(1) 时间内返回平均值。
//
// 【图示推演】
// 以 size = 3, 依次输入 [1, 10, 3, 5] 为例：
//   初始: data=[0,0,0], s=0, cnt=0
//   next(1) : i=0, s=0+1-0=1,   data=[1,0,0],  cnt=1 -> 1/1 = 1.0
//   next(10): i=1, s=1+10-0=11, data=[1,10,0], cnt=2 -> 11/2 = 5.5
//   next(3) : i=2, s=11+3-0=14, data=[1,10,3], cnt=3 -> 14/3 = 4.667
//   next(5) : i=0, s=14+5-1=18, data=[5,10,3], cnt=4 -> 18/3 = 6.0
//
// 【复杂度分析】
// 时间复杂度：每次 next() 调用为 O(1)。
// 空间复杂度：O(size)，用于循环数组缓存窗口元素。
// ============================================================================

class MovingAverage {
    private s: number = 0;
    private cnt: number = 0;
    private data: number[];

    constructor(size: number) {
        this.data = Array(size).fill(0);
    }

    next(val: number): number {
        // 取模确定循环槽位下标
        const i = this.cnt % this.data.length;
        // 加新减旧维护窗口总和
        this.s += val - this.data[i];
        this.data[i] = val;
        this.cnt++;
        // 除以有效窗口长度得出移动平均值
        return this.s / Math.min(this.cnt, this.data.length);
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * var obj = new MovingAverage(size)
 * var param_1 = obj.next(val)
 */
