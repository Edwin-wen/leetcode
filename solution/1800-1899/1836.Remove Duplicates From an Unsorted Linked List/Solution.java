// clang-format off
// ============================================================================
// 1836. 从未排序的链表中移除重复元素 - 方法一：哈希表计数 + 哑节点删除
//
// 【题目描述】
// 给定一个链表的第一个节点 head ，找到链表中所有出现多于一次的元素，并删除这些元素所在的节点。
//
// 返回删除后的链表。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: head = [1,2,3,2]
// 输出: [1,3]
// 解释: 2 在链表中出现了两次，所以所有的 2 都需要被删除。删除了所有的 2 之后，我们还剩下 [1,3] 。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: head = [2,1,1,2]
// 输出: []
// 解释: 2 和 1 都出现了两次。所有元素都需要被删除。
//
// 示例 3:
//
// [图示见题面]
//
// 输入: head = [3,2,2,1,3,2,4]
// 输出: [1,4]
// 解释: 3 出现了两次，且 2 出现了三次。移除了所有的 3 和 2 后，我们还剩下 [1,4] 。
//
// 提示：
//
// - 链表中节点个数的范围是 [1, 10^5]
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 1. 链表无序，需先遍历一遍链表并用哈希表 cnt 统计每个节点值出现的频次。
// 2. 引入哑节点 dummy 指向 head（统一处理头节点被删除的情况），维护前驱指针 pre 与当前指针 cur 再次遍历。
// 3. 若 cnt[cur.val] > 1，则将 pre.next 指向 cur.next 跳过当前节点；否则保留当前节点并将 pre 移至 cur。
//
// 【图示推演】
// 以 head = [1, 2, 3, 2] 为例：
//   第一遍统计：cnt = {1:1, 2:2, 3:1}
//   第二遍删除：dummy -> 1 -> 2 -> 3 -> 2
//     cur=1 (cnt=1): 保留，pre=1
//     cur=2 (cnt=2): 删除，1.next -> 3（pre 仍为 1）
//     cur=3 (cnt=1): 保留，pre=3
//     cur=2 (cnt=2): 删除，3.next -> null -> 返回 [1, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，遍历链表两次，其中 n 为链表节点数。
// - 空间复杂度：O(n)，哈希表最多存储 n 个不同节点值的频次。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode deleteDuplicatesUnsorted(ListNode head) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (ListNode cur = head; cur != null; cur = cur.next) {
            // 第一遍遍历，用哈希表记录各值频次
            cnt.put(cur.val, cnt.getOrDefault(cur.val, 0) + 1);
        }
        // 构造哑节点指向头节点
        ListNode dummy = new ListNode(0, head);
        for (ListNode pre = dummy, cur = head; cur != null; cur = cur.next) {
            if (cnt.get(cur.val) > 1) {
                // 重复元素则直接跳过 cur
                pre.next = cur.next;
            } else {
                // 唯一元素则保留并推进 pre
                pre = cur;
            }
        }
        return dummy.next;
    }
}