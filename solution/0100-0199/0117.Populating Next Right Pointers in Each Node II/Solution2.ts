// ============================================================================
// 117. 填充每个节点的下一个右侧节点指针 II - 方法二：利用 next 链表指针（O(1) 空间）
//
// 【算法思路】
// 当正在遍历第 k 层的 node 链表时，第 k 层的 next 指针已经全部串联完成。
// 因此可以直接沿当前层的 next 链顺次向右走，把第 k + 1 层的非空子节点串成新链表，从而彻底省去队列：
// 1. 每层开始时重置下一层链表头 next = null 和下一层尾指针 prev = null；
// 2. 依次对当前节点 node 的左、右非空孩子调用 modify(curr)：若 next 为空则记录为下一层起点，若 prev 非空则连接 prev.next = curr，并更新 prev = curr；
// 3. 当前层通过 node = node.next 走完后，令 node = next 进入下一层继续。
//
// 【图示推演】
// 遍历第 2 层 (node = 2 -> 3)：
//   访问 2.left(4)：next=4, prev=4
//   访问 2.right(5)：4.next=5, prev=5
//   走到 3 (node=2.next)：3.left 为空跳过，访问 3.right(7)：5.next=7, prev=7
//   第 2 层结束，node 跳至 next(=4) 处理第 3 层。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被遍历和串联一次；空间复杂度：O(1)，仅使用固定个数的指针变量。
// ============================================================================

/**
 * Definition for Node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     next: Node | null
 *     constructor(val?: number, left?: Node, right?: Node, next?: Node) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function connect(root: Node | null): Node | null {
    const modify = (curr: Node | null): void => {
        if (!curr) {
            return;
        }
        // 记录下一层的首个非空节点
        next = next || curr;
        if (prev) {
            // 串联下一层的前驱与当前子节点
            prev.next = curr;
        }
        prev = curr;
    };
    let node = root;
    let [prev, next] = [null, null];
    while (node) {
        while (node) {
            modify(node.left);
            modify(node.right);
            // 沿本层 next 指针横向推进
            node = node.next;
        }
        // 切换到下一层头节点并重置 prev、next 指针
        node = next;
        [prev, next] = [null, null];
    }
    return root;
}
