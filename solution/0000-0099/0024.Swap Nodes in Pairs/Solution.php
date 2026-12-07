// ============================================================================
// 24. 两两交换链表中的节点 - 方法二：迭代
//
// 【题目描述】
// 给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4]
// 输出：[2,1,4,3]
//
// 示例 2：
//
// 输入：head = []
// 输出：[]
//
// 示例 3：
//
// 输入：head = [1]
// 输出：[1]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 100] 内
//
// - 0 <= Node.val <= 100
//
// 【算法思路】
// 引入虚拟头节点 dummy 指向 head，维护前驱指针 pre 与当前节点 cur（或直接从 pre 出发），每次交换紧邻的两个节点。
// 当待交换的两个节点均存在时，调整三处指针连接使第二个节点提到第一位、原首节点移到第二位并接回后续链表。
// 随后将 pre 推进到刚交换完这一对的末尾（即原来的第一个节点），继续处理下一对，直到剩余不足两个节点。
//
// 【图示推演】
// dummy -> 1 -> 2 -> 3 -> 4   (pre=dummy, cur=1, t=2)
//   1) cur.next = t.next (1 -> 3)
//   2) t.next   = cur    (2 -> 1)
//   3) pre.next = t      (dummy -> 2 -> 1 -> 3 -> 4)
//   4) 前进一轮: pre = 1, cur = 3，继续交换 (3, 4)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问与重接常数次。
// 空间复杂度：O(1)，仅使用固定数量的辅助指针。
// ============================================================================

# Definition for singly-linked list.
# class ListNode {
#    public $val;
#    public $next;
#    public function __construct($val = 0, $next = null)
#    {
#        $this->val = $val;
#        $this->next = $next;
#    }
# }

class Solution {
    /**
     * @param ListNode $head
     * @return ListNode
     */

    function swapPairs($head) {
        // 创建虚拟头节点 dummy 统一处理表头交换逻辑
        $dummy = new ListNode(0);
        $dummy->next = $head;
        $prev = $dummy;

        // 只要当前剩余至少两个节点就执行一对交换
        while ($head !== null && $head->next !== null) {
            $first = $head;
            $second = $head->next;

            // 依次重连三处指针：first->second->next，second->first，prev->second
            $first->next = $second->next;
            $second->next = $first;
            $prev->next = $second;

            // 交换后 first 位于本对末尾，作为下一对的新前驱 prev
            $prev = $first;
            $head = $first->next;
        }

        return $dummy->next;
    }
}
