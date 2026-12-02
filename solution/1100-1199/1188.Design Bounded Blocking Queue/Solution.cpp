// clang-format off
// ============================================================================
// 1188. 设计有限阻塞队列 - 方法一：双信号量
// 【算法思路】
// 使用两个信号量协调生产者与消费者：s1 初始值为 capacity，表示当前剩余空槽数；s2 初始值为 0，表示当前队列中可消费的元素数。
// 入队 enqueue 时先申请一个空槽许可 s1，入队后释放一个元素许可 s2；出队 dequeue 时先申请一个元素许可 s2，出队后释放一个空槽许可 s1，从而在队满或队空时自动阻塞对应线程。
// 【图示推演】
// 设 capacity = 2，初始 s1 = 2, s2 = 0, q = []：
//   enqueue(1): s1: 2->1, q=[1], s2: 0->1
//   enqueue(2): s1: 1->0, q=[1,2], s2: 1->2（此时再 enqueue 会阻塞在 s1）
//   dequeue() : s2: 2->1, 弹出 1, q=[2], s1: 0->1（唤醒等待的生产者）。
// 【复杂度分析】
// 时间复杂度：enqueue、dequeue、size 均为 O(1)；空间复杂度：O(capacity)。
// ============================================================================
// clang-format on

#include <semaphore.h>

class BoundedBlockingQueue {
public:
    BoundedBlockingQueue(int capacity) {
        // 初始化空槽信号量 s1 = capacity、元素信号量 s2 = 0
        sem_init(&s1, 0, capacity);
        sem_init(&s2, 0, 0);
    }

    void enqueue(int element) {
        // 入队前等待空槽许可，入队后增加可消费元素许可
        sem_wait(&s1);
        q.push(element);
        sem_post(&s2);
    }

    int dequeue() {
        // 出队前等待元素许可，出队后归还空槽许可
        sem_wait(&s2);
        int ans = q.front();
        q.pop();
        sem_post(&s1);
        return ans;
    }

    int size() {
        return q.size();
    }

private:
    queue<int> q;
    sem_t s1, s2;
};