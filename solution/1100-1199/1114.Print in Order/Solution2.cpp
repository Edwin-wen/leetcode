// clang-format off
// ============================================================================
// 1114. 按序打印 - 方法二：三信号量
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