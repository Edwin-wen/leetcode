// clang-format off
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
// clang-format on

class MyLinkedList {
    // 静态数组 e 与 ne 分别模拟链表节点的值域与 next 指针域
    private int[] e = new int[1010];
    private int[] ne = new int[1010];
    private int head = -1;
    private int idx;
    private int cnt;

    public MyLinkedList() {
    }

    public int get(int index) {
        if (index < 0 || index >= cnt) {
            return -1;
        }
        int i = head;
        while (index-- > 0) {
            i = ne[i];
        }
        return e[i];
    }

    public void addAtHead(int val) {
        // 从静态池取出 idx 槽位执行 O(1) 头插
        e[idx] = val;
        ne[idx] = head;
        head = idx++;
        ++cnt;
    }

    public void addAtTail(int val) {
        addAtIndex(cnt, val);
    }

    public void addAtIndex(int index, int val) {
        if (index > cnt) {
            return;
        }
        if (index <= 0) {
            addAtHead(val);
            return;
        }
        int i = head;
        // 沿 ne 数组定位第 index 个位置的前驱下标 i
        while (--index > 0) {
            i = ne[i];
        }
        e[idx] = val;
        ne[idx] = ne[i];
        ne[i] = idx++;
        ++cnt;
    }

    public void deleteAtIndex(int index) {
        if (index < 0 || index >= cnt) {
            return;
        }
        --cnt;
        if (index == 0) {
            head = ne[head];
            return;
        }
        int i = head;
        while (--index > 0) {
            i = ne[i];
        }
        // 改写 ne[i] 绕过目标节点完成删除
        ne[i] = ne[ne[i]];
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */