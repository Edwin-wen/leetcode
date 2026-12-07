// clang-format off
// ============================================================================
// 641. 设计循环双端队列 - 方法一：数组
//
// 【题目描述】
// 设计实现双端队列。
//
// 实现 MyCircularDeque 类:
//
// - MyCircularDeque(int k) ：构造函数,双端队列最大为 k 。
//
// - boolean insertFront()：将一个元素添加到双端队列头部。 如果操作成功返回 true ，否则返回 false 。
//
// - boolean insertLast() ：将一个元素添加到双端队列尾部。如果操作成功返回 true ，否则返回 false 。
//
// - boolean deleteFront() ：从双端队列头部删除一个元素。 如果操作成功返回 true ，否则返回 false 。
//
// - boolean deleteLast() ：从双端队列尾部删除一个元素。如果操作成功返回 true ，否则返回 false 。
//
// - int getFront() )：从双端队列头部获得一个元素。如果双端队列为空，返回 -1 。
//
// - int getRear() ：获得双端队列的最后一个元素。 如果双端队列为空，返回 -1 。
//
// - boolean isEmpty() ：若双端队列为空，则返回 true ，否则返回 false 。
//
// - boolean isFull() ：若双端队列满了，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// 输入
// ["MyCircularDeque", "insertLast", "insertLast", "insertFront", "insertFront", "getRear", "isFull", "deleteLast", "insertFront", "getFront"]
// [[3], [1], [2], [3], [4], [], [], [], [4], []]
// 输出
// [null, true, true, true, false, 2, true, true, true, 4]
//
// 解释
// MyCircularDeque circularDeque = new MycircularDeque(3); // 设置容量大小为3
// circularDeque.insertLast(1); // 返回 true
// circularDeque.insertLast(2); // 返回 true
// circularDeque.insertFront(3); // 返回 true
// circularDeque.insertFront(4); // 已经满了，返回 false
// circularDeque.getRear(); // 返回 2
// circularDeque.isFull(); // 返回 true
// circularDeque.deleteLast(); // 返回 true
// circularDeque.insertFront(4); // 返回 true
// circularDeque.getFront(); // 返回 4
//
// 提示：
//
// - 1 <= k <= 1000
//
// - 0 <= value <= 1000
//
// - insertFront, insertLast, deleteFront, deleteLast, getFront, getRear, isEmpty, isFull 调用次数不大于 2000 次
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
    private int[] q;
    private int front;
    private int size;
    private int capacity;

    /** Initialize your data structure here. Set the size of the deque to be k. */
    public MyCircularDeque(int k) {
        q = new int[k];
        capacity = k;
    }

    /** Adds an item at the front of Deque. Return true if the operation is successful. */
    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        // 队列非空时将 front 逆时针回绕一格再插入头部
        if (!isEmpty()) {
            front = (front - 1 + capacity) % capacity;
        }
        q[front] = value;
        ++size;
        return true;
    }

    /** Adds an item at the rear of Deque. Return true if the operation is successful. */
    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        // 定位队尾之后的可写空闲下标
        int idx = (front + size) % capacity;
        q[idx] = value;
        ++size;
        return true;
    }

    /** Deletes an item from the front of Deque. Return true if the operation is successful. */
    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }
        // 头部出队：front 顺时针移动一格并减 size
        front = (front + 1) % capacity;
        --size;
        return true;
    }

    /** Deletes an item from the rear of Deque. Return true if the operation is successful. */
    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }
        // 尾部出队：直接递减 size 即可
        --size;
        return true;
    }

    /** Get the front item from the deque. */
    public int getFront() {
        if (isEmpty()) {
            return -1;
        }
        return q[front];
    }

    /** Get the last item from the deque. */
    public int getRear() {
        if (isEmpty()) {
            return -1;
        }
        // 定位并读取环形数组中的队尾元素
        int idx = (front + size - 1) % capacity;
        return q[idx];
    }

    /** Checks whether the circular deque is empty or not. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Checks whether the circular deque is full or not. */
    public boolean isFull() {
        return size == capacity;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */