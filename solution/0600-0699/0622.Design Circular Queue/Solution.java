// clang-format off
// ============================================================================
// 622. 设计循环队列 - 方法一：数组模拟
//
// 【题目描述】
// 设计你的循环队列实现。 循环队列是一种线性数据结构，其操作表现基于 FIFO（先进先出）原则并且队尾被连接在队首之后以形成一个循环。它也被称为“环形缓冲器”。
//
// 循环队列的一个好处是我们可以利用这个队列之前用过的空间。在一个普通队列里，一旦一个队列满了，我们就不能插入下一个元素，即使在队列前面仍有空间。但是使用循环队列，我们能使用这些空间去存储新的值。
//
// 你的实现应该支持如下操作：
//
// - MyCircularQueue(k): 构造器，设置队列长度为 k 。
//
// - Front: 从队首获取元素。如果队列为空，返回 -1 。
//
// - Rear: 获取队尾元素。如果队列为空，返回 -1 。
//
// - enQueue(value): 向循环队列插入一个元素。如果成功插入则返回真。
//
// - deQueue(): 从循环队列中删除一个元素。如果成功删除则返回真。
//
// - isEmpty(): 检查循环队列是否为空。
//
// - isFull(): 检查循环队列是否已满。
//
// 示例：
//
// MyCircularQueue circularQueue = new MyCircularQueue(3); // 设置长度为 3
// circularQueue.enQueue(1); // 返回 true
// circularQueue.enQueue(2); // 返回 true
// circularQueue.enQueue(3); // 返回 true
// circularQueue.enQueue(4); // 返回 false，队列已满
// circularQueue.Rear(); // 返回 3
// circularQueue.isFull(); // 返回 true
// circularQueue.deQueue(); // 返回 true
// circularQueue.enQueue(4); // 返回 true
// circularQueue.Rear(); // 返回 4
//
// 提示：
//
// - 所有的值都在 0 至 1000 的范围内；
//
// - 操作数将在 1 至 1000 的范围内；
//
// - 请不要使用内置的队列库。
//
// 【算法思路】
// 使用定长数组 q 存储队列元素，并维护队首指针 front、当前元素个数 size 和总容量 capacity。
// 通过模运算将线性的下标映射到环形空间：入队位置为 (front + size) % capacity，队尾位置为 (front + size - 1) % capacity；引入 size 变量彻底消除队空与队满时头尾指针重合的歧义。
//
// 【图示推演】
// 容量 k = 3, 初始 front = 0, size = 0:
//   enQueue(1): idx=(0+0)%3=0, q=[1, _, _], size=1
//   enQueue(2): idx=(0+1)%3=1, q=[1, 2, _], size=2
//   deQueue() : front=(0+1)%3=1, size=1 (逻辑队首移至下标 1)
//   enQueue(3): idx=(1+1)%3=2, q=[_, 2, 3], size=2
//   enQueue(4): idx=(1+2)%3=0, q=[4, 2, 3], size=3 (循环复用下标 0)
//
// 【复杂度分析】
// 时间复杂度：所有操作均为 O(1)；空间复杂度 O(k)，其中 k 为循环队列容量。
// ============================================================================
// clang-format on

class MyCircularQueue {
    private int[] q;
    private int front;
    private int size;
    private int capacity;

    public MyCircularQueue(int k) {
        q = new int[k];
        capacity = k;
    }

    public boolean enQueue(int value) {
        // 若队列已达容量上限则拒绝入队
        if (isFull()) {
            return false;
        }
        // 按环形偏移计算新元素的存放下标
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        // 逻辑删除队首元素，front 顺移并取模回绕
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }
        return q[front];
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        // 根据队首位置和长度计算末尾元素所在下标
        int idx = (front + size - 1) % capacity;
        return q[idx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */