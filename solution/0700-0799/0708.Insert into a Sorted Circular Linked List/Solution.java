// clang-format off
// ============================================================================
// 708. 循环有序列表的插入 - 方法一：双指针绕环查找插入点
//
// 【算法思路】
// 若链表为空，直接创建新节点并令其 next 指向自身形成单节点循环链表后返回。
// 若链表非空，用相邻指针 prev = head 和 curr = head->next 沿环遍历一圈（当 curr == head 时停止），待插位置由相邻两节点的值关系决定：
// 1) 正常升序段内：prev->val <= insertVal <= curr->val；
// 2) 跨越环上的最大-最小交界点（下降沿 prev->val > curr->val）：此时若 insertVal >= prev->val（新最大值）或 insertVal <= curr->val（新最小值），即插在最大值与最小值之间。
// 若绕环一圈仍未触发上述条件（说明环上所有节点值全部相等），循环自然停在 prev 为尾、curr 为 head 处，任意位置插入均合法，直接将新节点接在 prev 与 curr 之间并返回原 head 即可。
//
// 【图示推演】
// 示例：head = [3 -> 4 -> 1 -> (回到 3)], insertVal = 2
// 1) prev=3, curr=4: 3<=2<=4 否，非下降沿 -> 推进
// 2) prev=4, curr=1: prev>curr (4>1 下降沿)，且 2>=4 否、2<=1 否 -> 推进
// 3) prev=1, curr=3: 1 <= 2 <= 3 成立！跳出循环
// 接在 1 与 3 之间 -> [3 -> 4 -> 1 -> 2 -> (3)]，返回原 head(3)
//
// 【复杂度分析】
// - 时间复杂度：O(n)，最多沿循环链表完整遍历一圈，n 为节点数。
// - 空间复杂度：O(1)，只使用了常数个辅助指针。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _next) {
        val = _val;
        next = _next;
    }
};
*/

class Solution {
    public Node insert(Node head, int insertVal) {
        Node node = new Node(insertVal);
        // 空链表特判：新节点自成环并返回
        if (head == null) {
            node.next = node;
            return node;
        }
        Node prev = head, curr = head.next;
        while (curr != head) {
            // 检查当前间隙是否满足升序插入或跨越首尾极值边界
            if ((prev.val <= insertVal && insertVal <= curr.val)
                || (prev.val > curr.val && (insertVal >= prev.val || insertVal <= curr.val))) {
                break;
            }
            prev = curr;
            curr = curr.next;
        }
        // 连接新节点到 prev 和 curr 之间，维持循环有序性
        prev.next = node;
        node.next = curr;
        return head;
    }
}