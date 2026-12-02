// clang-format off
// ============================================================================
// 1117. H2O 生成 - 方法一：多线程 + 信号量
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
// ============================================================================
// clang-format on

#include <semaphore.h>

class H2O {
private:
    sem_t h, o;
    int st;

public:
    H2O() {
        // 初始化氢许可为 2，氧许可为 0，已输出氢计数 st=0
        sem_init(&h, 0, 2);
        sem_init(&o, 0, 0);
        st = 0;
    }

    void hydrogen(function<void()> releaseHydrogen) {
        // 获取一个氢许可后输出 H
        sem_wait(&h);
        // releaseHydrogen() outputs "H". Do not change or remove this line.
        releaseHydrogen();
        ++st;
        // 凑齐 2 个氢原子后释放氧许可
        if (st == 2) {
            sem_post(&o);
        }
    }

    void oxygen(function<void()> releaseOxygen) {
        // 等待氧许可后输出 O，重置计数并补回 2 个氢许可
        sem_wait(&o);
        // releaseOxygen() outputs "O". Do not change or remove this line.
        releaseOxygen();
        st = 0;
        sem_post(&h);
        sem_post(&h);
    }
};