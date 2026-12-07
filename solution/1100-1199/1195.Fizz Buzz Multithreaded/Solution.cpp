// clang-format off
// ============================================================================
// 1195. 多线程 Fizz Buzz - 方法一：互斥锁 + 原子计数器轮询
// 【题目描述】
// 编写一个可以从 1 到 n 输出代表这个数字的字符串的程序，但是：
//
// - 如果这个数字可以被 3 整除，输出 "fizz"。
//
// - 如果这个数字可以被 5 整除，输出 "buzz"。
//
// - 如果这个数字可以同时被 3 和 5 整除，输出 "fizzbuzz"。
//
// 例如，当 n = 15，输出： 1, 2, fizz, 4, buzz, fizz, 7, 8, fizz, buzz, 11, fizz, 13, 14, fizzbuzz。
//
// 假设有这么一个类：
//
// class FizzBuzz {
// public FizzBuzz(int n) { ... } // constructor
// public void fizz(printFizz) { ... } // only output "fizz"
// public void buzz(printBuzz) { ... } // only output "buzz"
// public void fizzbuzz(printFizzBuzz) { ... } // only output "fizzbuzz"
// public void number(printNumber) { ... } // only output the numbers
// }
//
// 请你实现一个有四个线程的多线程版 FizzBuzz， 同一个 FizzBuzz 实例会被如下四个线程使用：
//
// - 线程A将调用 fizz() 来判断是否能被 3 整除，如果可以，则输出 fizz。
//
// - 线程B将调用 buzz() 来判断是否能被 5 整除，如果可以，则输出 buzz。
//
// - 线程C将调用 fizzbuzz() 来判断是否同时能被 3 和 5 整除，如果可以，则输出 fizzbuzz。
//
// - 线程D将调用 number() 来实现输出既不能被 3 整除也不能被 5 整除的数字。
//
// 提示：
//
// - 本题已经提供了打印字符串的相关方法，如 printFizz() 等，具体方法名请参考答题模板中的注释部分。
//
// 【算法思路】
// 1. 使用原子变量 index 记录当前待输出的数字（从 1 到 n），并用互斥锁 mtx 保护临界区的判断与输出。
// 2. 四个线程在 index <= n 时循环加锁检查当前 index 是否满足各自的整除条件，满足则执行对应打印并将 index 自增。
// 【图示推演】
// index = 1: number 线程加锁命中 (非 3 非 5 倍数) -> 打印 1, index -> 2
// index = 3: fizz 线程加锁命中 (3 的倍数且非 5 倍数) -> 打印 「fizz」, index -> 4
// index = 15: fizzbuzz 线程加锁命中 (15 的倍数) -> 打印 「fizzbuzz」, index -> 16 结束
// 【复杂度分析】
// 时间复杂度：O(n)（存在自旋竞争开销）；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class FizzBuzz {
private:
    std::mutex mtx;
    atomic<int> index;
    int n;

public:
    FizzBuzz(int n) {
        this->n = n;
        index = 1;
    }

    void fizz(function<void()> printFizz) {
        while (index <= n) {
            // 加锁保护对共享计数器 index 的条件判断与输出
            std::lock_guard<std::mutex> lk(mtx);
            // 双重检查 index <= n 且仅能被 3 整除时输出 fizz
            if (0 == index % 3 && 0 != index % 5 && index <= n) {
                printFizz();
                index++;
            }
        }
    }

    void buzz(function<void()> printBuzz) {
        while (index <= n) {
            std::lock_guard<std::mutex> lk(mtx);
            if (0 == index % 5 && 0 != index % 3 && index <= n) {
                printBuzz();
                index++;
            }
        }
    }

    void fizzbuzz(function<void()> printFizzBuzz) {
        while (index <= n) {
            std::lock_guard<std::mutex> lk(mtx);
            // 同时被 3 和 5 整除（即 15 的倍数）时输出 fizzbuzz
            if (0 == index % 15 && index <= n) {
                printFizzBuzz();
                index++;
            }
        }
    }

    void number(function<void(int)> printNumber) {
        while (index <= n) {
            std::lock_guard<std::mutex> lk(mtx);
            // 既不能被 3 也不能被 5 整除时输出数字本身
            if (0 != index % 3 && 0 != index % 5 && index <= n) {
                printNumber(index);
                index++;
            }
        }
    }
};