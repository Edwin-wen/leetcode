// clang-format off
// ============================================================================
// 2487. 从链表中移除节点 - 方法一：单调栈（数组辅助）
// 【题目描述】
// 给你一个链表的头节点 head 。
//
// 移除每个右侧有一个更大数值的节点。
//
// 返回修改后链表的头节点 head 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [5,2,13,3,8]
// 输出：[13,8]
// 解释：需要移除的节点是 5 ，2 和 3 。
// - 节点 13 在节点 5 右侧。
// - 节点 13 在节点 2 右侧。
// - 节点 8 在节点 3 右侧。
//
// 示例 2：
//
// 输入：head = [1,1,1,1]
// 输出：[1,1,1,1]
// 解释：每个节点的值都是 1 ，所以没有需要移除的节点。
//
// 提示：
//
// - 给定列表中的节点数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 需要移除所有右侧存在更大值的节点，等价于保留从左到右的非严格单调递减序列。
// 先遍历链表将所有节点值存入数组 nums，再使用单调递减栈 stk：遇到比栈顶更大的值 v 时不断弹出栈顶，然后将 v 入栈。
// 最后按栈底到栈顶的顺序依次创建节点重建链表返回。
// 【图示推演】
// 示例: head = [5, 2, 13, 3, 8]
// 入栈 5  -> stk = [5]
// 入栈 2  -> stk = [5, 2]
// 入栈 13 -> 弹出 2, 5 -> stk = [13]
// 入栈 3  -> stk = [13, 3]
// 入栈 8  -> 弹出 3 -> stk = [13, 8] -> 重建链表 13 -> 8。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个元素最多入栈、出栈一次。
// 空间复杂度：O(n)，辅助数组与单调栈共占用 O(n) 空间。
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
    public ListNode removeNodes(ListNode head) {
        List<Integer> nums = new ArrayList<>();
        while (head != null) {
            // 提取链表全部节点值到列表
            nums.add(head.val);
            head = head.next;
        }
        Deque<Integer> stk = new ArrayDeque<>();
        for (int v : nums) {
            // 单调递减栈：弹出比当前值小的栈顶元素
            while (!stk.isEmpty() && stk.peekLast() < v) {
                stk.pollLast();
            }
            stk.offerLast(v);
        }
        ListNode dummy = new ListNode();
        head = dummy;
        while (!stk.isEmpty()) {
            // 按栈底到栈顶顺序重建链表
            head.next = new ListNode(stk.pollFirst());
            head = head.next;
        }
        return dummy.next;
    }
}