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

class BoundedBlockingQueue {
    private Semaphore s1;
    private Semaphore s2;
    private Deque<Integer> q = new ArrayDeque<>();

    public BoundedBlockingQueue(int capacity) {
        // s1 控制剩余容量，s2 控制当前可出队元素数量
        s1 = new Semaphore(capacity);
        s2 = new Semaphore(0);
    }

    public void enqueue(int element) throws InterruptedException {
        // 获取空槽许可后入队，并释放一个元素许可
        s1.acquire();
        q.offer(element);
        s2.release();
    }

    public int dequeue() throws InterruptedException {
        // 获取元素许可后出队，并释放一个空槽许可
        s2.acquire();
        int ans = q.poll();
        s1.release();
        return ans;
    }

    public int size() {
        return q.size();
    }
}