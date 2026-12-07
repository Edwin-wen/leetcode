// ============================================================================
// 147. 对链表进行插入排序 - 方法一：哑节点 + 有序尾指针优化
//
// 【题目描述】
// 给定单个链表的头 head ，使用 插入排序 对链表进行排序，并返回 排序后链表的头 。
//
// 插入排序 算法的步骤:
//
// - 插入排序是迭代的，每次只移动一个元素，直到所有元素可以形成一个有序的输出列表。
//
// - 每次迭代中，插入排序只从输入数据中移除一个待排序的元素，找到它在序列中适当的位置，并将其插入。
//
// - 重复直到所有输入数据插入完为止。
//
// 下面是插入排序算法的一个图形示例。部分排序的列表(黑色)最初只包含列表中的第一个元素。每次迭代时，从输入数据中删除一个元素(红色)，并就地插入已排序的列表中。
//
// 对链表进行插入排序。
//
// [图示见题面]
//
// 示例 1：
//
// [图示见题面]
//
// 输入: head = [4,2,1,3]
// 输出: [1,2,3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: head = [-1,5,3,4,0]
// 输出: [-1,0,3,4,5]
//
// 提示：
//
// - 列表中的节点数在 [1, 5000]范围内
//
// - -5000 <= Node.val <= 5000
//
// 【算法思路】
// 维护一个哑节点 dummy 指向已排序前缀，并用 pre 始终指向已排序前缀的最后一个节点，cur 为当前待插入节点。
// 1. 若 pre->val <= cur->val，说明 cur 本身就在有序尾部之后，直接将 pre、cur 整体后移一位即可（有序段自然延长）；
// 2. 否则从 dummy 出发向后扫描，找到首个满足 p->next->val > cur->val 的前驱位置 p，
//    将 cur 从 pre 之后摘下并插入到 p 之后，pre->next 接管 cur->next 维持未排序部分的连接。
//
// 【图示推演】
// 以 head = [4, 2, 1, 3] 为例（dummy 初始值设为 4，指向 4）：
// 1) pre=dummy(4), cur=4: 4<=4 -> pre=4, cur=2
// 2) pre=4, cur=2 (4>2): 从 dummy 找插入点 p=dummy -> 摘下 2 插到 dummy 后 -> [2, 4, 1, 3], pre=4, cur=1
// 3) pre=4, cur=1 (4>1): 从 dummy 找插入点 p=dummy -> 摘下 1 插到 dummy 后 -> [1, 2, 4, 3], pre=4, cur=3
// 4) pre=4, cur=3 (4>3): p 停在 2 -> 摘下 3 插到 2 后 -> [1, 2, 3, 4], cur=null 结束
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，最坏逆序情况下每次需遍历已排序前缀；若输入接近有序则接近 O(n)。
// 空间复杂度：O(1)，原地重接链表指针，仅使用常数辅助变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
/**
 * @param {ListNode} head
 * @return {ListNode}
 */
var insertionSortList = function (head) {
    if (head == null || head.next == null) return head;
    // 创建哑节点 dummy 并令 prev 追踪已排序部分的尾节点
    let dummy = new ListNode(head.val, head);
    let prev = dummy,
        cur = head;
    while (cur != null) {
        // 若有序段尾元素已不大于 cur，直接并入有序段并后移
        if (prev.val <= cur.val) {
            prev = cur;
            cur = cur.next;
            continue;
        }
        let p = dummy;
        // 线性寻找插入点前驱 p
        while (p.next.val <= cur.val) {
            p = p.next;
        }
        // 把 cur 移动到 p 后面，并让 prev.next 接住后续未排序节点
        let t = cur.next;
        cur.next = p.next;
        p.next = cur;
        prev.next = t;
        cur = t;
    }
    return dummy.next;
};
