// clang-format off
// ============================================================================
// 1117. H2O 生成 - 方法一：多线程 + 信号量
// 【题目描述】
// 现在有两种线程，氧 oxygen 和氢 hydrogen，你的目标是组织这两种线程来产生水分子。
//
// 存在一个屏障（barrier）使得每个线程必须等候直到一个完整水分子能够被产生出来。
//
// 氢和氧线程会被分别给予 releaseHydrogen 和 releaseOxygen 方法来允许它们突破屏障。
//
// 这些线程应该三三成组突破屏障并能立即组合产生一个水分子。
//
// 你必须保证产生一个水分子所需线程的结合必须发生在下一个水分子产生之前。
//
// 换句话说:
//
// - 如果一个氧线程到达屏障时没有氢线程到达，它必须等候直到两个氢线程到达。
//
// - 如果一个氢线程到达屏障时没有其它线程到达，它必须等候直到一个氧线程和另一个氢线程到达。
//
// 书写满足这些限制条件的氢、氧线程同步代码。
//
// 示例 1:
//
// 输入: water = "HOH"
// 输出: "HHO"
// 解释: "HOH" 和 "OHH" 依然都是有效解。
//
// 示例 2:
//
// 输入: water = "OOHHHH"
// 输出: "HHOHHO"
// 解释: "HOHHHO", "OHHHHO", "HHOHOH", "HOHHOH", "OHHHOH", "HHOOHH", "HOHOHH" 和 "OHHOHH" 依然都是有效解。
//
// 提示：
//
// - 3 * n == water.length
//
// - 1 <= n <= 20
//
// - water[i] == 'O' or 'H'
//
// - 输入字符串 water 中的 'H' 总数将会是 2 * n 。
//
// - 输入字符串 water 中的 'O' 总数将会是 n 。
//
// 【算法思路】
// 水分子由 2 个氢原子和 1 个氧原子组成，使用两个信号量 h（初值 2）和 o（初值 0）控制每轮最多放行两个氢线程。
// 当两个氢线程都释放完成后，唤醒氧线程释放 1 个氧原子，随后氧线程补充 2 个氢信号量许可，进入下一个水分子的生成周期。
// 【图示推演】
// 初始状态：h = 2, o = 0
// H 线程 1: wait(h) [2->1] -> 输出 H
// H 线程 2: wait(h) [1->0] -> 输出 H -> 触发氧许可 post(o)
// O 线程 1: wait(o)        -> 输出 O -> 补回 2 个氢许可 post(h) x2
// 每 3 个原子恰好构成一组 H2O，不跨组混杂
// 【复杂度分析】
// 时间复杂度：O(n)，n 为水分子个数。
// 空间复杂度：O(1)，仅使用常量级同步原语。
//
// 【语言实现说明】
// Java 版本利用 Semaphore.acquire(2) 批量获取特性：每个氢线程释放 1 个 o 许可，氧线程一次性获取 2 个 o 许可，无需额外计数器。
// ============================================================================
// clang-format on

class H2O {
    // h 初值为 2 允许两个氢并发进入，o 初值为 0
    private Semaphore h = new Semaphore(2);
    private Semaphore o = new Semaphore(0);

    public H2O() {
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        h.acquire();
        // releaseHydrogen.run() outputs "H". Do not change or remove this line.
        releaseHydrogen.run();
        // 每个氢输出后释放 1 个 o 许可
        o.release();
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        // 氧线程需凑齐 2 个 o 许可才输出 O
        o.acquire(2);
        // releaseOxygen.run() outputs "O". Do not change or remove this line.
        releaseOxygen.run();
        // 氧输出后一次性补回 2 个 h 许可
        h.release(2);
    }
}