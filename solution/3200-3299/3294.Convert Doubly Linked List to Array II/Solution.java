// clang-format off
// ============================================================================
// 3294. 将双链表转换为数组 II - 方法一：遍历链表
// 【算法思路】
// 题目给出的是双向链表中的任意一个节点，因此无法直接确定表头位置。
// 先沿着 prev 指针不断向前移动直到前驱为空（即到达链表头节点），再从头节点沿着 next 指针向后遍历，依次收集节点值到结果数组中。
// 【图示推演】
// 1 <-> 2 <-> 3 <-> 4 <-> 5, 给定 node = 5
// 步骤1 (沿 prev 回溯): 5 -> 4 -> 3 -> 2 -> 1 (到达头节点)
// 步骤2 (沿 next 收集): 1 -> 2 -> 3 -> 4 -> 5
// 输出数组: [1, 2, 3, 4, 5]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为双向链表的节点数，最多向前和向后各遍历一次。
// 空间复杂度：O(1)，除返回结果数组外仅使用常数额外空间。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
};
*/

class Solution {
    public int[] toArray(Node node) {
        // 沿 prev 指针向前移动直至到达链表头节点
        while (node != null && node.prev != null) {
            node = node.prev;
        }
        var ans = new ArrayList<Integer>();
        // 从头节点起沿 next 指针遍历收集所有节点值
        for (; node != null; node = node.next) {
            ans.add(node.val);
        }
        // 将列表转换为 int[] 数组返回
        return ans.stream().mapToInt(i -> i).toArray();
    }
}
