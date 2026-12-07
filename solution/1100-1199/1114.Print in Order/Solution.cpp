// clang-format off
// ============================================================================
// 1114. 按序打印 - 方法一：多线程 + 锁或信号量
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