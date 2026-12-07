// clang-format off
// ============================================================================
// 817. 链表组件 - 方法一：哈希表 + 链表一次遍历
// 【题目描述】
// 给你一个链表的头节点 head，该链表包含唯一的整数值，以及一个整数数组 nums，它是链表值的一个子集。
//
// 返回列表 nums 中组件的个数，这里对组件的定义为：链表中一段最长连续结点的值（该值必须在列表 nums 中）构成的集合。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: head = [0,1,2,3], nums = [0,1,3]
// 输出: 2
// 解释: 链表中,0 和 1 是相连接的，且 nums 中不包含 2，所以 [0, 1] 是 nums 的一个组件，同理 [3] 也是一个组件，故返回 2。
//
// 示例 2：
//
// [图示见题面]
//
// 输入: head = [0,1,2,3,4], nums = [0,3,1,4]
// 输出: 2
// 解释: 链表中，0 和 1 是相连接的，3 和 4 是相连接的，所以 [0, 1] 和 [3, 4] 是两个组件，故返回 2。
//
// 提示：
//
// - 链表中节点数为n
//
// - 1 <= n <= 10^4
//
// - 0 <= Node.val < n
//
// - Node.val 中所有值 不同
//
// - 1 <= nums.length <= n
//
// - 0 <= nums[i] < n
//
// - nums 中所有值 不同
//
// 【算法思路】
// 组件等价于链表中节点值全部属于 nums 的极大连续子段，因此只需将 nums 存入哈希集合，再从头到尾扫描一次链表统计极长连续段的个数。
// 实现上可通过双层循环跳过不在集合中的节点、对新遇到的连续段计数加一并滑过整段；也可使用布尔状态标记 inSet，在首次从集合外进入集合内时将组件数加一。
// 【图示推演】
// 示例：head = 0 -> 1 -> 2 -> 3 -> 4, nums = [0, 3, 1, 4]
//   集合 s = {0, 1, 3, 4}
//   扫描: [0 -> 1] (均在 s 中, 组件+1) -> 2 (不在 s, 跳过) -> [3 -> 4] (均在 s 中, 组件+1)
//   总组件数 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表节点数，建哈希集合与遍历链表均为线性时间。
// 空间复杂度：O(m)，其中 m 为数组 nums 的长度，用于存储哈希集合。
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
    public int numComponents(ListNode head, int[] nums) {
        int ans = 0;
        // 使用 HashSet 存储数组 nums 以便快速查询
        Set<Integer> s = new HashSet<>();
        for (int v : nums) {
            s.add(v);
        }
        while (head != null) {
            // 先跳过不在集合中的节点，再累加新组件个数
            while (head != null && !s.contains(head.val)) {
                head = head.next;
            }
            ans += head != null ? 1 : 0;
            // 继续向后走完属于当前组件的连续节点
            while (head != null && s.contains(head.val)) {
                head = head.next;
            }
        }
        return ans;
    }
}