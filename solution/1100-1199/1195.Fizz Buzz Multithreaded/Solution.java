// clang-format off
// ============================================================================
// 1195. 多线程 Fizz Buzz - 方法一：信号量同步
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
// 1. 维护 4 个信号量：nSema 初始许可为 1（由 number 线程主控调度），其余 fSema、bSema、fbSema 初始许可为 0。
// 2. number 线程依次遍历 i = 1..n，获取 nSema 后根据 i 能否被 3 或 5 整除释放对应线程的信号量；对应线程被唤醒后打印并释放 nSema 交还控制权，若非 3 或 5 的倍数则由 number 线程直接打印并释放 nSema。
// 【图示推演】
// n = 5, 初始 nSema=1, 其余=0
// i=1,2: number 获取 nSema -> 打印数字 -> 释放 nSema
// i=3: number 释放 fSema -> fizz 唤醒打印 「fizz」 -> 释放 nSema
// i=4: number 打印 4; i=5: number 释放 bSema -> buzz 打印 「buzz」 -> 释放 nSema
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class FizzBuzz {
    private int n;

    public FizzBuzz(int n) {
        this.n = n;
    }

    private Semaphore fSema = new Semaphore(0);
    private Semaphore bSema = new Semaphore(0);
    private Semaphore fbSema = new Semaphore(0);
    // nSema 初始为 1，由 number 线程作为主调度器启动
    private Semaphore nSema = new Semaphore(1);

    // printFizz.run() outputs "fizz".
    public void fizz(Runnable printFizz) throws InterruptedException {
        for (int i = 3; i <= n; i = i + 3) {
            if (i % 5 != 0) {
                // 等待 number 线程唤醒，输出 fizz 后归还 nSema
                fSema.acquire();
                printFizz.run();
                nSema.release();
            }
        }
    }

    // printBuzz.run() outputs "buzz".
    public void buzz(Runnable printBuzz) throws InterruptedException {
        for (int i = 5; i <= n; i = i + 5) {
            if (i % 3 != 0) {
                bSema.acquire();
                printBuzz.run();
                nSema.release();
            }
        }
    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        for (int i = 15; i <= n; i = i + 15) {
            fbSema.acquire();
            printFizzBuzz.run();
            nSema.release();
        }
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void number(IntConsumer printNumber) throws InterruptedException {
        for (int i = 1; i <= n; i++) {
            nSema.acquire();
            // 按整除情况唤醒对应线程，否则直接打印数字并自释放 nSema
            if (i % 3 == 0 && i % 5 == 0) {
                fbSema.release();
            } else if (i % 3 == 0) {
                fSema.release();
            } else if (i % 5 == 0) {
                bSema.release();
            } else {
                printNumber.accept(i);
                nSema.release();
            }
        }
    }
}