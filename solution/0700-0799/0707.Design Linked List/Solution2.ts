// ============================================================================
// 707. 设计链表 - 方法二：静态数组模拟单链表
//
// 【题目描述】
// 你可以选择使用单链表或者双链表，设计并实现自己的链表。
//
// 单链表中的节点应该具备两个属性：val 和 next 。val 是当前节点的值，next 是指向下一个节点的指针/引用。
//
// 如果是双向链表，则还需要属性 prev 以指示链表中的上一个节点。假设链表中的所有节点下标从 0 开始。
//
// 实现 MyLinkedList 类：
//
// - MyLinkedList() 初始化 MyLinkedList 对象。
//
// - int get(int index) 获取链表中下标为 index 的节点的值。如果下标无效，则返回 -1 。
//
// - void addAtHead(int val) 将一个值为 val 的节点插入到链表中第一个元素之前。在插入完成后，新节点会成为链表的第一个节点。
//
// - void addAtTail(int val) 将一个值为 val 的节点追加到链表中作为链表的最后一个元素。
//
// - void addAtIndex(int index, int val) 将一个值为 val 的节点插入到链表中下标为 index 的节点之前。如果 index 等于链表的长度，那么该节点会被追加到链表的末尾。如果 index 比长度更大，该节点将 不会插入 到链表中。
//
// - void deleteAtIndex(int index) 如果下标有效，则删除链表中下标为 index 的节点。
//
// 示例：
//
// 输入
// ["MyLinkedList", "addAtHead", "addAtTail", "addAtIndex", "get", "deleteAtIndex", "get"]
// [[], [1], [3], [1, 2], [1], [1], [1]]
// 输出
// [null, null, null, null, 2, null, 3]
//
// 解释
// MyLinkedList myLinkedList = new MyLinkedList();
// myLinkedList.addAtHead(1);
// myLinkedList.addAtTail(3);
// myLinkedList.addAtIndex(1, 2); // 链表变为 1->2->3
// myLinkedList.get(1); // 返回 2
// myLinkedList.deleteAtIndex(1); // 现在，链表变为 1->3
// myLinkedList.get(1); // 返回 3
//
// 提示：
//
// - 0 <= index, val <= 1000
//
// - 请不要使用内置的 LinkedList 库。
//
// - 调用 get、addAtHead、addAtTail、addAtIndex 和 deleteAtIndex 的次数不超过 2000 。
//
// 【算法思路】
// 在需要频繁插入节点且总插入次数可控的场景下，使用静态数组池模拟链表可以避免大量动态内存分配带来的额外开销。
// 预先开好两组平行数组：e[i] 存第 i 个节点的值，ne[i] 存第 i 个节点的后继节点数组下标；另设 head 指向首元节点下标（空链表时为 -1）、idx 记录下一个可分配的空闲下标、cnt 记录当前有效元素个数。
// 头插只需在 idx 处写入节点并令 ne[idx] = head, head = idx++；按任意有效下标插入或删除时，从 head 出发沿 ne 跳跃 index - 1 次找到前驱 i，再调整 ne 数组链接关系即可。
//
// 【图示推演】
// 初始：head = -1, idx = 0, cnt = 0
// 1) addAtHead(1): e[0]=1, ne[0]=-1, head=0, idx=1, cnt=1
// 2) addAtIndex(1, 3): 前驱 i=0 -> e[1]=3, ne[1]=ne[0]=-1, ne[0]=1, idx=2, cnt=2
// 3) addAtIndex(1, 2): 前驱 i=0 -> e[2]=2, ne[2]=ne[0]=1,  ne[0]=2, idx=3, cnt=3
//    链表逻辑顺序为 0(1) -> 2(2) -> 1(3) -> -1
//
// 【复杂度分析】
// - 时间复杂度：addAtHead 为 O(1)；get、addAtTail、addAtIndex、deleteAtIndex 均为 O(n)，其中 n 为当前链表长度。
// - 空间复杂度：O(M)，M 为预设的静态节点池容量（1010，满足本题最多操作次数）。
// ============================================================================

class MyLinkedList {
    e: Array<number>;
    ne: Array<number>;
    idx: number;
    head: number;
    cnt: number;

    constructor() {
        // 预分配静态节点值数组 e 与后继下标数组 ne
        this.e = new Array(1010).fill(0);
        this.ne = new Array(1010).fill(0);
        this.head = -1;
        this.idx = 0;
        this.cnt = 0;
    }

    get(index: number): number {
        if (index < 0 || index >= this.cnt) {
            return -1;
        }
        let i = this.head;
        while (index--) {
            i = this.ne[i];
        }
        return this.e[i];
    }

    addAtHead(val: number): void {
        // 取出空闲槽位 idx 写入表头并更新 head
        this.e[this.idx] = val;
        this.ne[this.idx] = this.head;
        this.head = this.idx++;
        this.cnt++;
    }

    addAtTail(val: number): void {
        this.addAtIndex(this.cnt, val);
    }

    addAtIndex(index: number, val: number): void {
        if (index > this.cnt) {
            return;
        }
        if (index <= 0) {
            this.addAtHead(val);
            return;
        }
        let i = this.head;
        // 沿 ne 走 index - 1 步定位前驱位置 i
        while (--index) {
            i = this.ne[i];
        }
        this.e[this.idx] = val;
        this.ne[this.idx] = this.ne[i];
        this.ne[i] = this.idx++;
        this.cnt++;
    }

    deleteAtIndex(index: number): void {
        if (index < 0 || index >= this.cnt) {
            return;
        }
        this.cnt--;
        if (index == 0) {
            this.head = this.ne[this.head];
            return;
        }
        let i = this.head;
        while (--index) {
            i = this.ne[i];
        }
        // 修改前驱后继下标以逻辑移除第 index 个节点
        this.ne[i] = this.ne[this.ne[i]];
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * var obj = new MyLinkedList()
 * var param_1 = obj.get(index)
 * obj.addAtHead(val)
 * obj.addAtTail(val)
 * obj.addAtIndex(index,val)
 * obj.deleteAtIndex(index)
 */
