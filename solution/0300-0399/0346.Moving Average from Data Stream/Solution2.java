// clang-format off
// ============================================================================
// 346. 数据流中的移动平均值 - 方法二：队列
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
// 用双端队列（或普通 FIFO 队列）按顺序保存窗口内的最近至多 size 个数字，并用变量 s 维护队列元素总和。
// 调用 next(val) 时，若队列长度已达到 size，则弹出队首最旧元素并将其从总和 s 中减去；随后将 val 入队并累加至 s，返回 s / len(q) 即可。
//
// 【图示推演】
// 以 size = 3, 依次输入 [1, 10, 3, 5] 为例：
//   next(1) : q=[1],       s=1  -> 1/1 = 1.0
//   next(10): q=[1,10],    s=11 -> 11/2 = 5.5
//   next(3) : q=[1,10,3],  s=14 -> 14/3 = 4.667
//   next(5) : 队满弹出 1 -> q=[10,3,5], s=14-1+5=18 -> 18/3 = 6.0
//
// 【复杂度分析】
// 时间复杂度：每次 next() 调用为 O(1)（基于链式╱环形队列；若用动态数组模拟头部删除则为 O(size)）。
// 空间复杂度：O(size)，队列最多保留 size 个元素。
// ============================================================================
// clang-format on

class MovingAverage {
    private Deque<Integer> q = new ArrayDeque<>();
    private int n;
    private int s;

    public MovingAverage(int size) {
        n = size;
    }

    public double next(int val) {
        // 队列满 n 个元素时淘汰队首并更新总和
        if (q.size() == n) {
            // 队首出队并扣减其值
            s -= q.pollFirst();
        }
        q.offer(val);
        s += val;
        // 返回窗口平均值
        return s * 1.0 / q.size();
    }
}

/**
 * Your MovingAverage object will be instantiated and called as such:
 * MovingAverage obj = new MovingAverage(size);
 * double param_1 = obj.next(val);
 */