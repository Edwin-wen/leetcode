// clang-format off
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
// ============================================================================
// clang-format on

class MyLinkedList {
private:
    ListNode* dummy = new ListNode();
    int cnt = 0;

public:
    MyLinkedList() {
    }

    // 越界检查，确保合法索引范围 [0, cnt-1]
    int get(int index) {
        if (index < 0 || index >= cnt) {
            return -1;
        }
        auto cur = dummy->next;
        while (index--) {
            cur = cur->next;
        }
        return cur->val;
    }

    void addAtHead(int val) {
        addAtIndex(0, val);
    }

    void addAtTail(int val) {
        addAtIndex(cnt, val);
    }

    void addAtIndex(int index, int val) {
        if (index > cnt) {
            return;
        }
        // 从虚拟头节点 dummy 出发走 index 步，定位插入位置的前驱节点
        auto pre = dummy;
        while (index-- > 0) {
            pre = pre->next;
        }
        // 创建新节点接在 pre 之后并连接原后继，同时递增长度
        pre->next = new ListNode(val, pre->next);
        ++cnt;
    }

    void deleteAtIndex(int index) {
        if (index >= cnt) {
            return;
        }
        auto pre = dummy;
        while (index-- > 0) {
            pre = pre->next;
        // 定位前驱 pre 后将目标节点 t 从链上摘除并递减长度
        }
        auto t = pre->next;
        pre->next = t->next;
        t->next = nullptr;
        --cnt;
    }
};

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList* obj = new MyLinkedList();
 * int param_1 = obj->get(index);
 * obj->addAtHead(val);
 * obj->addAtTail(val);
 * obj->addAtIndex(index,val);
 * obj->deleteAtIndex(index);
 */