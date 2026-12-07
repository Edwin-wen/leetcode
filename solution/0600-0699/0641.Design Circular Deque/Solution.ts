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
//
// 【语言实现说明】
// TypeScript 版本采用经典的左闭右开双指针 start、end 与元素计数 length：start 指向当前队首，end 指向队尾的下一空位（初始均为 0），并在各操作中手动判断边界回绕代替取模。
// ============================================================================

class MyCircularDeque {
    private vals: number[];
    private length: number;
    private size: number;
    private start: number;
    private end: number;

    constructor(k: number) {
        this.vals = new Array(k).fill(0);
        this.start = 0;
        this.end = 0;
        this.length = 0;
        this.size = k;
    }

    insertFront(value: number): boolean {
        if (this.isFull()) {
            return false;
        }

        // 头插先将左闭指针 start 逆时针回绕一格，再写入值
        if (this.start === 0) {
            this.start = this.size - 1;
        } else {
            this.start--;
        }
        this.vals[this.start] = value;
        this.length++;
        return true;
    }

    insertLast(value: number): boolean {
        if (this.isFull()) {
            return false;
        }

        // 尾插直接写入右开指针 end 位置，随后将 end 顺时针回绕一格
        this.vals[this.end] = value;
        this.length++;
        if (this.end + 1 === this.size) {
            this.end = 0;
        } else {
            this.end++;
        }
        return true;
    }

    deleteFront(): boolean {
        if (this.isEmpty()) {
            return false;
        }

        // 头删将 start 顺时针后移并减 length
        if (this.start + 1 === this.size) {
            this.start = 0;
        } else {
            this.start++;
        }
        this.length--;
        return true;
    }

    deleteLast(): boolean {
        if (this.isEmpty()) {
            return false;
        }

        // 尾删将 end 逆时针回退并减 length
        if (this.end === 0) {
            this.end = this.size - 1;
        } else {
            this.end--;
        }
        this.length--;
        return true;
    }

    getFront(): number {
        if (this.isEmpty()) {
            return -1;
        }

        return this.vals[this.start];
    }

    getRear(): number {
        if (this.isEmpty()) {
            return -1;
        }

        // 队尾元素位于 end 的前一格（end 为 0 时回绕至末尾）
        if (this.end === 0) {
            return this.vals[this.size - 1];
        }
        return this.vals[this.end - 1];
    }

    isEmpty(): boolean {
        return this.length === 0;
    }

    isFull(): boolean {
        return this.length === this.size;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * var obj = new MyCircularDeque(k)
 * var param_1 = obj.insertFront(value)
 * var param_2 = obj.insertLast(value)
 * var param_3 = obj.deleteFront()
 * var param_4 = obj.deleteLast()
 * var param_5 = obj.getFront()
 * var param_6 = obj.getRear()
 * var param_7 = obj.isEmpty()
 * var param_8 = obj.isFull()
 */
