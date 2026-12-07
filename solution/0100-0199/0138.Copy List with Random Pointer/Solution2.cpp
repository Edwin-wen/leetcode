// clang-format off
// ============================================================================
// 138. 随机链表的复制 - 方法二：模拟（空间优化）
//
// 【题目描述】
// 给你一个长度为 n 的链表，每个节点包含一个额外增加的随机指针 random ，该指针可以指向链表中的任何节点或空节点。
//
// 构造这个链表的 深拷贝。 深拷贝应该正好由 n 个 全新 节点组成，其中每个新节点的值都设为其对应的原节点的值。新节点的 next 指针和 random 指针也都应指向复制链表中的新节点，并使原链表和复制链表中的这些指针能够表示相同的链表状态。复制链表中的指针都不应指向原链表中的节点 。
//
// 例如，如果原链表中有 X 和 Y 两个节点，其中 X.random --> Y 。那么在复制链表中对应的两个节点 x 和 y ，同样有 x.random --> y 。
//
// 返回复制链表的头节点。
//
// 用一个由 n 个节点组成的链表来表示输入/输出中的链表。每个节点用一个 [val, random_index] 表示：
//
// - val：一个表示 Node.val 的整数。
//
// - random_index：随机指针指向的节点索引（范围从 0 到 n-1）；如果不指向任何节点，则为 null 。
//
// 你的代码 只 接受原链表的头节点 head 作为传入参数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
// 输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [[1,1],[2,1]]
// 输出：[[1,1],[2,1]]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [[3,null],[3,0],[3,null]]
// 输出：[[3,null],[3,0],[3,null]]
//
// 提示：
//
// - 0 <= n <= 1000
//
// - -10^4 <= Node.val <= 10^4
//
// - Node.random 为 null 或指向链表中的节点。
//
// 【算法思路】
// 为了省去 O(n) 的哈希表，利用链表自身位置关系建立「原节点 -> 副本」的一对一映射：在每个原节点 cur 之后紧邻插入其副本节点 node，即构成 A -> A' -> B -> B' -> ... 的交错链表。
// 此时任何原节点 cur.random 对应的副本节点恰好就是 cur.random.next，于是第二趟遍历可以直接为所有副本设置 cur.next.random = cur.random.next。
// 第三趟再按奇偶位置将交错链表拆回原链表和复制链表，最终返回复制链表的头节点。
//
// 【图示推演】
// 1. 插空复制：A -> A' -> B -> B' -> null
// 2. 接 random：若 A.random = B，则 A'.random = A.random.next = B'
// 3. 交错拆链：cur.next = node.next 依次跳过交替节点还原两条链
//
// 【复杂度分析】
// - 时间复杂度：O(n)，共三次线性遍历链表。
// - 空间复杂度：O(1)，除返回的链表外仅使用常数个辅助指针。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* next;
    Node* random;

    Node(int _val) {
        val = _val;
        next = NULL;
        random = NULL;
    }
};
*/

class Solution {
public:
    Node* copyRandomList(Node* head) {
        if (!head) {
            return nullptr;
        }
        Node* cur = head;
        // 第一趟：在每个原节点紧后插入克隆节点，形成 A->A'->B->B'
        while (cur != nullptr) {
            Node* node = new Node(cur->val);
            node->next = cur->next;
            cur->next = node;
            cur = node->next;
        }
        cur = head;
        // 第二趟：原节点的 random.next 正是对应克隆节点
        while (cur != nullptr) {
            cur->next->random = cur->random == nullptr ? nullptr : cur->random->next;
            cur = cur->next->next;
        }
        cur = head;
        Node* ans = head->next;
        // 第三趟：依次错位解开 next 指针，同时还原原链表并分离出克隆链表
        while (cur->next != nullptr) {
            Node* node = cur->next;
            cur->next = node->next;
            cur = node;
        }
        return ans;
    }
};
