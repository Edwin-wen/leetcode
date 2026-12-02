// ============================================================================
// 707. 设计链表 - 方法一：指针引用实现单链表
//
// 【算法思路】
// 为了避免在头部插入或删除第 0 个节点时单独修改真实头指针，引入虚拟头节点（哨兵节点）dummy，并维护链表当前节点总数 cnt。
// 通过 cnt 可以在 O(1) 时间内拦截越界下标，同时使 addAtHead(val) 统一复用 addAtIndex(0, val)、addAtTail(val) 统一复用 addAtIndex(cnt, val)。
// 定位下标 index 时，只需从 dummy 出发向后走 index 步停在目标位置的前驱节点 pre（对于 get 则从 dummy->next 走 index 步到达目标节点），随后改写指针并维护 cnt 即可。
//
// 【图示推演】
// 示例：addAtHead(1) -> addAtTail(3) -> addAtIndex(1, 2) -> deleteAtIndex(1)
//   初始: dummy -> null (cnt=0)
//   addAtHead(1):    dummy -> 1 -> null (cnt=1)
//   addAtTail(3):    dummy -> 1 -> 3 -> null (cnt=2)
//   addAtIndex(1,2): pre 停在 1 -> dummy -> 1 -> 2 -> 3 -> null (cnt=3)
//   deleteAtIndex(1): pre 停在 1，绕过 2 -> dummy -> 1 -> 3 -> null (cnt=2)
//
// 【复杂度分析】
// - 时间复杂度：addAtHead 为 O(1)；get、addAtTail、addAtIndex、deleteAtIndex 均为 O(n)，其中 n 为当前链表长度。
// - 空间复杂度：O(n)，链表节点动态分配并随元素数量增长。
//
// 【语言实现说明】
// TypeScript 实现直接维护头指针 head 而不存储节点计数 cnt，对头插、头删单独分支处理，并在中间插入或删除时临时创建 dummy 节点辅助遍历前驱。
// ============================================================================

class LinkNode {
    public val: number;
    public next: LinkNode;

    constructor(val: number, next: LinkNode = null) {
        this.val = val;
        this.next = next;
    }
}

class MyLinkedList {
    public head: LinkNode;

    constructor() {
        this.head = null;
    }

    get(index: number): number {
        if (this.head == null) {
            return -1;
        }
        let cur = this.head;
        let idxCur = 0;
        // 从 head 向后推进 index 步，若中途断链说明越界返回 -1
        while (idxCur < index) {
            if (cur.next == null) {
                return -1;
            }
            cur = cur.next;
            idxCur++;
        }
        return cur.val;
    }

    addAtHead(val: number): void {
        // 头插直接生成新节点指向原 head
        this.head = new LinkNode(val, this.head);
    }

    addAtTail(val: number): void {
        const newNode = new LinkNode(val);
        if (this.head == null) {
            this.head = newNode;
            return;
        }
        let cur = this.head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = newNode;
    }

    addAtIndex(index: number, val: number): void {
        if (index <= 0) {
            return this.addAtHead(val);
        }
        // 构造临时虚拟头节点 dummy，移动至第 index 位前驱并检查是否越界
        const dummy = new LinkNode(0, this.head);
        let cur = dummy;
        let idxCur = 0;
        while (idxCur < index) {
            if (cur.next == null) {
                return;
            }
            cur = cur.next;
            idxCur++;
        }
        cur.next = new LinkNode(val, cur.next || null);
    }

    deleteAtIndex(index: number): void {
        if (index == 0) {
            this.head = (this.head || {}).next;
            return;
        }
        const dummy = new LinkNode(0, this.head);
        let cur = dummy;
        let idxCur = 0;
        while (idxCur < index) {
            if (cur.next == null) {
                return;
            }
            cur = cur.next;
            idxCur++;
        }
        // 将前驱节点的 next 跨过待删节点指向下一节点
        cur.next = (cur.next || {}).next;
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
