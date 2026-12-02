// clang-format off
// ============================================================================
// 1114. 按序打印 - 方法一：多线程 + 锁或信号量
// 【算法思路】
// 三个线程可能以任意顺序调用 first、second、third，需通过同步原语建立 first -> second -> third 的单向依赖链。
// 使用两把互斥锁（初始均已加锁）分别阻塞 second 和 third：first 执行完释放第二把锁，second 获取后执行并释放第三把锁，third 获取后执行。
// 【图示推演】
// 初始状态：m2=已锁, m3=已锁
// 线程 A: first()  -> 打印 「first」  -> unlock(m2)
// 线程 B: second() -> lock(m2) [等待A释放] -> 打印 「second」 -> unlock(m3)
// 线程 C: third()  -> lock(m3) [等待B释放] -> 打印 「third」
// 【复杂度分析】
// 时间复杂度：O(1)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Foo {
private:
    mutex m2, m3;

public:
    Foo() {
        // 初始化时锁定 m2 与 m3，阻塞 second 和 third
        m2.lock();
        m3.lock();
    }

    void first(function<void()> printFirst) {
        printFirst();
        // first 执行完毕，解锁 m2 允许 second 执行
        m2.unlock();
    }

    void second(function<void()> printSecond) {
        // 等待 m2 被 first 解锁
        m2.lock();
        printSecond();
        // second 执行完毕，解锁 m3 允许 third 执行
        m3.unlock();
    }

    void third(function<void()> printThird) {
        // 等待 m3 被 second 解锁
        m3.lock();
        printThird();
    }
};