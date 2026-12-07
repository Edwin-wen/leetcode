// clang-format off
// ============================================================================
// 1114. 按序打印 - 方法二：三信号量
// 【题目描述】
// 给你一个类：
//
// public class Foo {
// public void first() { print("first"); }
// public void second() { print("second"); }
// public void third() { print("third"); }
// }
//
// 三个不同的线程 A、B、C 将会共用一个 Foo 实例。
//
// - 线程 A 将会调用 first() 方法
//
// - 线程 B 将会调用 second() 方法
//
// - 线程 C 将会调用 third() 方法
//
// 请设计修改程序，以确保 second() 方法在 first() 方法之后被执行，third() 方法在 second() 方法之后被执行。
//
// 提示：
//
// - 尽管输入中的数字似乎暗示了顺序，但是我们并不保证线程在操作系统中的调度顺序。
//
// - 你看到的输入格式主要是为了确保测试的全面性。
//
// 示例 1：
//
// 输入：nums = [1,2,3]
// 输出："firstsecondthird"
// 解释：
// 有三个线程会被异步启动。输入 [1,2,3] 表示线程 A 将会调用 first() 方法，线程 B 将会调用 second() 方法，线程 C 将会调用 third() 方法。正确的输出是 "firstsecondthird"。
//
// 示例 2：
//
// 输入：nums = [1,3,2]
// 输出："firstsecondthird"
// 解释：
// 输入 [1,3,2] 表示线程 A 将会调用 first() 方法，线程 B 将会调用 third() 方法，线程 C 将会调用 second() 方法。正确的输出是 "firstsecondthird"。
//
// 提示：
//
// - nums 是 [1, 2, 3] 的一组排列
//
// 【算法思路】
// 使用三个信号量 a、b、c 控制执行顺序，初始许可数分别为 1、0、0，保证只有 first 能够率先获得许可执行。
// first 获取 a 后打印并释放 b；second 获取 b 后打印并释放 c；third 获取 c 后打印并释放 a，形成严格的环形同步顺序。
// 【图示推演】
// 初始许可：a=1, b=0, c=0
// first():  wait(a) [1->0] -> 打印 「first」  -> post(b) [0->1]
// second(): wait(b) [1->0] -> 打印 「second」 -> post(c) [0->1]
// third():  wait(c) [1->0] -> 打印 「third」  -> post(a) [0->1]
// 【复杂度分析】
// 时间复杂度：O(1)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

#include <semaphore.h>

class Foo {
private:
    sem_t a, b, c;

public:
    Foo() {
        // 初始化信号量 a=1, b=0, c=0
        sem_init(&a, 0, 1);
        sem_init(&b, 0, 0);
        sem_init(&c, 0, 0);
    }

    void first(function<void()> printFirst) {
        // 等待信号量 a 并执行 first
        sem_wait(&a);
        // printFirst() outputs "first". Do not change or remove this line.
        printFirst();
        // 释放信号量 b，允许 second 执行
        sem_post(&b);
    }

    void second(function<void()> printSecond) {
        // 等待信号量 b 并执行 second
        sem_wait(&b);
        // printSecond() outputs "second". Do not change or remove this line.
        printSecond();
        // 释放信号量 c，允许 third 执行
        sem_post(&c);
    }

    void third(function<void()> printThird) {
        // 等待信号量 c 并执行 third
        sem_wait(&c);
        // printThird() outputs "third". Do not change or remove this line.
        printThird();
        sem_post(&a);
    }
};