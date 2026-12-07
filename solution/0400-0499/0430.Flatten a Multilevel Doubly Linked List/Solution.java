// clang-format off
// ============================================================================
// 430. 扁平化多级双向链表 - 方法一：先序递归扁平化
//
// 【题目描述】
// 你会得到一个双链表，其中包含的节点有一个下一个指针、一个前一个指针和一个额外的 子指针 。这个子指针可能指向一个单独的双向链表，也包含这些特殊的节点。这些子列表可以有一个或多个自己的子列表，以此类推，以生成如下面的示例所示的 多层数据结构 。
//
// 给定链表的头节点 head ，将链表 扁平化 ，以便所有节点都出现在单层双链表中。让 curr 是一个带有子列表的节点。子列表中的节点应该出现在扁平化列表中的 curr 之后 和 curr.next 之前 。
//
// 返回 扁平列表的 head 。列表中的节点必须将其 所有 子指针设置为 null 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]
// 输出：[1,2,3,7,8,11,12,9,10,4,5,6]
// 解释：输入的多级列表如上图所示。
// 扁平化后的链表如下图：
// [图示见题面]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,null,3]
// 输出：[1,3,2]
// 解释：输入的多级列表如上图所示。
// 扁平化后的链表如下图：
// [图示见题面]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
// 说明：输入中可能存在空列表。
//
// 提示：
//
// - 节点数目不超过 1000
//
// - 1 <= Node.val <= 10^5
//
// 如何表示测试用例中的多级链表？
//
// 以 示例 1 为例：
//
// 1---2---3---4---5---6--NULL
// |
// 7---8---9---10--NULL
// |
// 11--12--NULL
//
// 序列化其中的每一级之后：
//
// [1,2,3,4,5,6,null]
// [7,8,9,10,null]
// [11,12,null]
//
// 为了将每一级都序列化到一起，我们需要每一级中添加值为 null 的元素，以表示没有节点连接到上一级的上级节点。
//
// [1,2,3,4,5,6,null]
// [null,null,7,8,9,10,null]
// [null,11,12,null]
//
// 合并所有序列化结果，并去除末尾的 null 。
//
// [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]
//
// 【算法思路】
// 多级链表的展开顺序要求遇到含 child 的节点时先插入其整条子链、再继续原来的 next 节点，这等价于将 child 视作左子树、next 视作右子树的二叉树先序遍历。
// 通过递归函数返回展开后链表的尾节点（preorder(pre, cur) 或 flattenGetTail(head)）：先保存原 next 指针避免递归覆盖，再递归展开 child 子链并接在当前节点与原 next 之间，同时务必将 cur.child 置空。
// 使用哑节点时，展开结束后需将真正头节点的 prev 指针重设为 null。
//
// 【图示推演】
// 局部拼接示意（cur 有 child 子链 childHead..childTail，原后继为 next）：
//   扁平化前:  ... <-> cur <-> next <-> ...
//                       |
//                     childHead <-> ... <-> childTail
//   扁平化后:  ... <-> cur <-> childHead <-> ... <-> childTail <-> next <-> ...
//                     (cur.child = null)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问和调整指针常数次。
// 空间复杂度：O(n)，递归栈深度最坏可达链表节点数 n（或嵌套层数）。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }
        Node dummy = new Node();
        dummy.next = head;
        preorder(dummy, head);
        // 断开哨兵哑节点与真实头节点的 prev 连接
        dummy.next.prev = null;
        return dummy.next;
    }

    private Node preorder(Node pre, Node cur) {
        if (cur == null) {
            return pre;
        }
        cur.prev = pre;
        pre.next = cur;

        // 先备份原 next 指针再展开 child，防止 next 在递归中被覆盖
        Node t = cur.next;
        // 优先先序展开 child 子链并取得其尾节点，再把原 next 链接到尾节点后
        Node tail = preorder(cur, cur.child);
        cur.child = null;
        return preorder(tail, t);
    }
}