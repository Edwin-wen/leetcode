// clang-format off
// ============================================================================
// 641. 设计循环双端队列 - 方法一：数组
//
// 【算法思路】
// 用定长数组 q 结合队首下标 front、当前元素数 size 与总容量 capacity 实现 O(1) 双端队列。
// 头插时若队列非空将 front 环形前移一位 (front - 1 + capacity) % capacity 再写入；尾插则写入 (front + size) % capacity；头删将 front 后移一位并减 size，尾删直接减 size；读取队尾时访问 (front + size - 1) % capacity。
//
// 【图示推演】
// 容量 k = 3, 初始 front = 0, size = 0:
//   insertLast(1)  -> idx=(0+0)%3=0, q[0]=1, size=1
//   insertLast(2)  -> idx=(0+1)%3=1, q[1]=2, size=2
//   insertFront(3) -> front=(0-1+3)%3=2, q[2]=3, size=3
//   getFront() -> q[2]=3; getRear() -> q[(2+3-1)%3]=q[1]=2
//
// 【复杂度分析】
// 时间复杂度：所有操作均为 O(1)；空间复杂度 O(k)，其中 k 为双端队列容量。
// ============================================================================
// clang-format on

class MyCircularDeque {
public:
    vector<int> q;
    int front = 0;
    int size = 0;
    int capacity = 0;

    MyCircularDeque(int k) {
        q.assign(k, 0);
        capacity = k;
    }

    bool insertFront(int value) {
        if (isFull()) {
            return false;
        }
        // 头插时仅当队列非空才需将 front 环形前移（加 capacity 防负模）
        if (!isEmpty()) {
            front = (front - 1 + capacity) % capacity;
        }
        q[front] = value;
        ++size;
        return true;
    }

    bool insertLast(int value) {
        if (isFull()) {
            return false;
        }
        // 尾插目标下标为 (front + size) % capacity
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    bool deleteFront() {
        if (isEmpty()) {
            return false;
        }
        // 头删只需将 front 环形后移并减少元素个数
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    bool deleteLast() {
        if (isEmpty()) {
            return false;
        }
        // 尾删直接递减 size，无需改动数组内存
        --size;
        return true;
    }

    int getFront() {
        return isEmpty() ? -1 : q[front];
    }

    int getRear() {
        // 通过 (front + size - 1) % capacity 定位队尾元素
        return isEmpty() ? -1 : q[(front + size - 1) % capacity];
    }

    bool isEmpty() {
        return size == 0;
    }

    bool isFull() {
        return size == capacity;
    }
};

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque* obj = new MyCircularDeque(k);
 * bool param_1 = obj->insertFront(value);
 * bool param_2 = obj->insertLast(value);
 * bool param_3 = obj->deleteFront();
 * bool param_4 = obj->deleteLast();
 * int param_5 = obj->getFront();
 * int param_6 = obj->getRear();
 * bool param_7 = obj->isEmpty();
 * bool param_8 = obj->isFull();
 */