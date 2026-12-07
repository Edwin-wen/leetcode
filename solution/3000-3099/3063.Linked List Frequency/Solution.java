// clang-format off
// ============================================================================
// 3063. 链表频率 - 方法一：哈希表
//
// 【题目描述】
// 给定包含 k 个 不同 元素的链表的 head 节点，创建一个长度为 k 的链表，以 任何顺序 返回链表中所有 不同元素 出现的 频率。返回这个链表的头节点。
//
// 示例 1:
//
// 输入：head = [1,1,2,1,2,3]
//
// 输出：[3,2,1]
//
// 解释：列表中有 3 个不同的元素。1 的频率是 3，2 的频率是 2，3 的频率是 1。因此，我们返回 3 -> 2 -> 1。
//
// 注意 1 -> 2 -> 3，1 -> 3 -> 2，2 -> 1 -> 3，2 -> 3 -> 1，和 3 -> 1 -> 2 都是合法的答案。
//
// 示例 2:
//
// 输入：head = [1,1,2,2,2]
//
// 输出：[2,3]
//
// 解释：列表中有 2 个不同的元素。1 和 2 出现的频率是 2 和 3。因此，我们返回 2 -> 3。
//
// 示例 3:
//
// 输入：head = [6,5,4,3,2,1]
//
// 输出：[1,1,1,1,1,1]
//
// 解释：列表中有 6 个不同的元素。每个元素的频率是 1。因此，我们返回 1 -> 1 -> 1 -> 1 -> 1 -> 1。
//
// 提示：
//
// - 链表中的节点数字范围在 [1, 10^5]之间。
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 第一遍遍历原链表，用哈希表 cnt 统计每个不同节点值的出现次数。
// 由于结果链表对频次的排列顺序没有要求，创建一个虚拟头节点 dummy，
// 遍历哈希表中的所有频次值，采用头插法（dummy.next = new Node(val, dummy.next)）
// 依次构造新链表，最后返回 dummy.next。
//
// 【图示推演】
// 以 head = [1, 1, 2, 1, 2, 3] 为例：
//   哈希表统计结果：cnt = {1: 3, 2: 2, 3: 1}
//   头插法构造新链表：dummy -> 3 -> null => dummy -> 2 -> 3 => dummy -> 1 -> 2 -> 3
// 返回 dummy.next（即 [1, 2, 3] 或其任意排列）。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为原链表长度，统计与建表各需线性时间。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同元素。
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
    public ListNode frequenciesOfElements(ListNode head) {
        Map<Integer, Integer> cnt = new HashMap<>();
        // 遍历原链表，用哈希表统计每个元素值的出现频次
        for (; head != null; head = head.next) {
            cnt.merge(head.val, 1, Integer::sum);
        }
        ListNode dummy = new ListNode();
        // 遍历频次值，采用头插法构造结果链表
        for (int val : cnt.values()) {
            dummy.next = new ListNode(val, dummy.next);
        }
        // 返回虚拟头节点的下一个节点作为新链表头
        return dummy.next;
    }
}