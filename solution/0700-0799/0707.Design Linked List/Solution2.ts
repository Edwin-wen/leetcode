// ============================================================================
// 707. 设计链表 - 方法二：静态数组模拟单链表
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
