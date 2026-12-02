// clang-format off
// ============================================================================
// 1226. 哲学家进餐 - 方法一：std::scoped_lock 无死锁同时加锁
// 【算法思路】
// 1. 为 5 根叉子各分配一把互斥锁 mutexes_[0..4]，第 i 位哲学家进餐需要同时持有左手叉 i 与右手叉 (i + 1) % 5。
// 2. 使用 C++17 的 std::scoped_lock 同时锁定这两把互斥量（底层采用死锁避免算法），在临界区内依次拿叉、进食、放叉，作用域结束自动解锁，既避免循环等待死锁又允许不相邻哲学家并行进餐。
// 【图示推演】
// 哲学家 0 锁 (fork 0, fork 1)，哲学家 2 锁 (fork 2, fork 3) -> 互不冲突可并发
// 哲学家 1 锁 (fork 1, fork 2) -> scoped_lock 原子化防死锁等待
// 进餐完毕离开作用域 -> RAII 自动释放两把叉子锁
// 【复杂度分析】
// 时间复杂度：O(1) 每次进餐调度；空间复杂度：O(1)（固定 5 把互斥锁）。
// ============================================================================
// clang-format on

class DiningPhilosophers {
public:
    using Act = function<void()>;

    void wantsToEat(int philosopher, Act pickLeftFork, Act pickRightFork, Act eat, Act putLeftFork, Act putRightFork) {
        // 使用 std::scoped_lock 避免死锁地同时锁定左右两把叉子
        std::scoped_lock lock(mutexes_[philosopher], mutexes_[philosopher >= 4 ? 0 : philosopher + 1]);
        pickLeftFork();
        // 同时持有两把叉子锁后安全执行拿叉、进食与放叉操作
        pickRightFork();
        eat();
        putLeftFork();
        putRightFork();
    }

private:
    // 为圆桌上的 5 根叉子各维护一把互斥锁
    vector<mutex> mutexes_ = vector<mutex>(5);
};