// clang-format off
// ============================================================================
// 1116. 打印零与奇偶数 - 方法一：多线程 + 信号量
// 【题目描述】
// 现有函数 printNumber 可以用一个整数参数调用，并输出该整数到控制台。
//
// - 例如，调用 printNumber(7) 将会输出 7 到控制台。
//
// 给你类 ZeroEvenOdd 的一个实例，该类中有三个函数：zero、even 和 odd 。ZeroEvenOdd 的相同实例将会传递给三个不同线程：
//
// - 线程 A：调用 zero() ，只输出 0
//
// - 线程 B：调用 even() ，只输出偶数
//
// - 线程 C：调用 odd() ，只输出奇数
//
// 修改给出的类，以输出序列 "010203040506..." ，其中序列的长度必须为 2n 。
//
// 实现 ZeroEvenOdd 类：
//
// - ZeroEvenOdd(int n) 用数字 n 初始化对象，表示需要输出的数。
//
// - void zero(printNumber) 调用 printNumber 以输出一个 0 。
//
// - void even(printNumber) 调用printNumber 以输出偶数。
//
// - void odd(printNumber) 调用 printNumber 以输出奇数。
//
// 示例 1：
//
// 输入：n = 2
// 输出："0102"
// 解释：三条线程异步执行，其中一个调用 zero()，另一个线程调用 even()，最后一个线程调用odd()。正确的输出为 "0102"。
//
// 示例 2：
//
// 输入：n = 5
// 输出："0102030405"
//
// 提示：
//
// - 1 <= n <= 1000
//
// 【算法思路】
// 使用三个信号量 z、e、o 协调三个线程的执行顺序，初始许可数分别为 z=1、e=0、o=0，确保 zero 线程率先打印 0。
// zero 线程循环 n 次，每次获取 z 许可打印 0 后，按轮次奇偶释放 o（偶数轮唤醒奇数）或 e（奇数轮唤醒偶数）；odd 与 even 打印完对应数字后均释放 z，将控制权交还 zero。
// 【图示推演】
// 示例：n = 4，初始 z=1, e=0, o=0
// i=0: zero 获 z 打印 0 -> 放 o -> odd  获 o 打印 1 -> 放 z
// i=1: zero 获 z 打印 0 -> 放 e -> even 获 e 打印 2 -> 放 z
// i=2: zero 获 z 打印 0 -> 放 o -> odd  获 o 打印 3 -> 放 z
// i=3: zero 获 z 打印 0 -> 放 e -> even 获 e 打印 4 -> 放 z
// 最终输出序列：01020304
// 【复杂度分析】
// 时间复杂度：O(n)，共输出 2n 个数字。
// 空间复杂度：O(1)，仅使用三个信号量。
// ============================================================================
// clang-format on

class ZeroEvenOdd {
    private int n;
    // 三个信号量初值分别为 z=1, e=0, o=0
    private Semaphore z = new Semaphore(1);
    private Semaphore e = new Semaphore(0);
    private Semaphore o = new Semaphore(0);

    public ZeroEvenOdd(int n) {
        this.n = n;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        for (int i = 0; i < n; ++i) {
            // 获取 z 许可后打印 0
            z.acquire(1);
            printNumber.accept(0);
            // 按轮次奇偶分别释放 o 或 e
            if (i % 2 == 0) {
                o.release(1);
            } else {
                e.release(1);
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        for (int i = 2; i <= n; i += 2) {
            e.acquire(1);
            printNumber.accept(i);
            // 打印偶数后释放 z 许可
            z.release(1);
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i += 2) {
            o.acquire(1);
            printNumber.accept(i);
            // 打印奇数后释放 z 许可
            z.release(1);
        }
    }
}