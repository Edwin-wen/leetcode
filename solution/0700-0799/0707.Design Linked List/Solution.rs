// ============================================================================
// 707. 设计链表 - 方法一：指针引用实现单链表
//
// 【算法思路】
// 为了避免在头部插入或删除第 0 个节点时单独修改真实头指针，引入虚拟头节点（哨兵节点）dummy，并维护链表当前节点总数 cnt。
// 通过 cnt 可以在 O(1) 时间内拦截越界下标，同时使 addAtHead(val) 统一复用 addAtIndex(0, val)、addAtTail(val) 统一复用 addAtIndex(cnt, val)。
// 定位下标 index 时，只需从 dummy 出发向后走 index 步停在目标位置的前驱节点 pre（对于 get 则从 dummy->next 走 index 步到达目标节点），随后改写指针并维护 cnt 即可。
//
// 【图示推演】
// 示例：addAtHead(1) -> addAtTail(3) -> addAtIndex(1, 2) -> deleteAtIndex(1)
//   初始: dummy -> null (cnt=0)
//   addAtHead(1):    dummy -> 1 -> null (cnt=1)
//   addAtTail(3):    dummy -> 1 -> 3 -> null (cnt=2)
//   addAtIndex(1,2): pre 停在 1 -> dummy -> 1 -> 2 -> 3 -> null (cnt=3)
//   deleteAtIndex(1): pre 停在 1，绕过 2 -> dummy -> 1 -> 3 -> null (cnt=2)
//
// 【复杂度分析】
// - 时间复杂度：addAtHead 为 O(1)；get、addAtTail、addAtIndex、deleteAtIndex 均为 O(n)，其中 n 为当前链表长度。
// - 空间复杂度：O(n)，链表节点动态分配并随元素数量增长。
//
// 【语言实现说明】
// Rust 实现直接以 Option<Box<ListNode>> head 维护链表而不保存独立长度 cnt；在 add_at_index 与 delete_at_index 中在栈上临时构造 dummy 节点并利用 take() 转移所有权完成链表改接。
// ============================================================================

#[derive(Default)]
struct MyLinkedList {
    head: Option<Box<ListNode>>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl MyLinkedList {
    fn new() -> Self {
        Default::default()
    }

    fn get(&self, mut index: i32) -> i32 {
        if self.head.is_none() {
            return -1;
        }
        let mut cur = self.head.as_ref().unwrap();
        while index > 0 {
            match cur.next {
                None => {
                    return -1;
                }
                Some(ref next) => {
                    cur = next;
                    index -= 1;
                }
            }
        }
        cur.val
    }

    fn add_at_head(&mut self, val: i32) {
        // 头插法：通过 take() 接管原头节点所有权并生成新头节点
        self.head = Some(Box::new(ListNode {
            val,
            next: self.head.take(),
        }));
    }

    fn add_at_tail(&mut self, val: i32) {
        // 尾插法：遍历至最后一个节点后挂接新节点
        let new_node = Some(Box::new(ListNode { val, next: None }));
        if self.head.is_none() {
            self.head = new_node;
            return;
        }
        let mut cur = self.head.as_mut().unwrap();
        while let Some(ref mut next) = cur.next {
            cur = next;
        }
        cur.next = new_node;
    }

    fn add_at_index(&mut self, mut index: i32, val: i32) {
        // 临时构造栈上哨兵 dummy，统一处理头插与中间插入的所有权转移
        let mut dummy = Box::new(ListNode {
            val: 0,
            next: self.head.take(),
        });
        let mut cur = &mut dummy;
        while index > 0 {
            if cur.next.is_none() {
                return;
            }
            cur = cur.next.as_mut().unwrap();
            index -= 1;
        }
        cur.next = Some(Box::new(ListNode {
            val,
            next: cur.next.take(),
        }));
        self.head = dummy.next;
    }

    fn delete_at_index(&mut self, mut index: i32) {
        let mut dummy = Box::new(ListNode {
            val: 0,
            next: self.head.take(),
        });
        let mut cur = &mut dummy;
        while index > 0 {
            if let Some(ref mut next) = cur.next {
                cur = next;
            }
            index -= 1;
        }
        // 利用 take().and_then() 安全取出待删节点并接上其后继
        cur.next = cur.next.take().and_then(|n| n.next);
        self.head = dummy.next;
    }
}
