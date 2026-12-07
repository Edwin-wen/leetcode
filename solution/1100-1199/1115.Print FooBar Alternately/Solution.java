// clang-format off
// ============================================================================
// 1115. 交替打印 FooBar - 方法一：多线程 + 信号量
// 【题目描述】
// 给你一个类：
//
// class FooBar {
// public void foo() {
// for (int i = 0; i < n; i++) {
// print("foo");
// }
// }
//
// public void bar() {
// for (int i = 0; i < n; i++) {
// print("bar");
// }
// }
// }
//
// 两个不同的线程将会共用一个 FooBar 实例：
//
// - 线程 A 将会调用 foo() 方法，而
//
// - 线程 B 将会调用 bar() 方法
//
// 请设计修改程序，以确保 "foobar" 被输出 n 次。
//
// 示例 1：
//
// 输入：n = 1
// 输出："foobar"
// 解释：这里有两个线程被异步启动。其中一个调用 foo() 方法, 另一个调用 bar() 方法，"foobar" 将被输出一次。
//
// 示例 2：
//
// 输入：n = 2
// 输出："foobarfoobar"
// 解释："foobar" 将被输出两次。
//
// 提示：
//
// - 1 <= n <= 1000
//
// 【算法思路】
// 使用两个信号量 f 和 b 控制两线程严格交替执行，初始值分别设为 1 和 0，确保 foo 线程先获得许可。
// 每次循环中，foo 先获取 f、打印 「foo」、再释放 b；bar 先获取 b、打印 「bar」、再释放 f，循环 n 次即可精确输出 n 遍 「foobar」。
// 【图示推演】
// 初始信号量：f = 1, b = 0
// 第 i 轮：
//   foo 线程: wait(f) [1->0] -> print(「foo」) -> post(b) [0->1]
//   bar 线程: wait(b) [1->0] -> print(「bar」) -> post(f) [0->1]
// 循环 n 轮，严格交替输出 「foobar」 * n
// 【复杂度分析】
// 时间复杂度：O(n)，两线程各循环 n 次。
// 空间复杂度：O(1)，仅使用两个信号量。
// ============================================================================
// clang-format on

class FooBar {
    private int n;
    // f 初始为 1、b 初始为 0，保证 foo 优先执行
    private Semaphore f = new Semaphore(1);
    private Semaphore b = new Semaphore(0);

    public FooBar(int n) {
        this.n = n;
    }

    public void foo(Runnable printFoo) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            // 等待 f 许可后打印 foo
            f.acquire(1);
            // printFoo.run() outputs "foo". Do not change or remove this line.
            printFoo.run();
            // 释放 b 许可通知 bar 执行
            b.release(1);
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            // 等待 b 许可后打印 bar
            b.acquire(1);
            // printBar.run() outputs "bar". Do not change or remove this line.
            printBar.run();
            // 释放 f 许可通知下一轮 foo 执行
            f.release(1);
        }
    }
}