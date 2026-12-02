// clang-format off
// ============================================================================
// 346. 数据流中的移动平均值 - 方法一：循环数组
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
// clang-format on

class MovingAverage {
    private int s;
    private int cnt;
    private int[] data;

    public MovingAverage(int size) {
        data = new int[size];
    }

    public double next(int val) {
        // 通过取模定位循环缓冲区当前下标
        int i = cnt % data.length;
        // 增量维护窗口和：加上新值减去即将淘汰的旧值
        s += val - data[i];
        data[i] = val;
        ++cnt;
        // 返回当前窗口内的平均值
        return s * 1.0 / Math.min(cnt, data.length);
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */