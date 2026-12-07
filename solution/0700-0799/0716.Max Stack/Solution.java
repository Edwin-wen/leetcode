// clang-format off
// ============================================================================
// 716. 最大栈 - 方法一：双向链表 + 有序集合
//
// 【题目描述】
// 设计一个最大栈数据结构，既支持栈操作，又支持查找栈中最大元素。
//
// 实现 MaxStack 类：
//
// - MaxStack() 初始化栈对象
//
// - void push(int x) 将元素 x 压入栈中。
//
// - int pop() 移除栈顶元素并返回这个元素。
//
// - int top() 返回栈顶元素，无需移除。
//
// - int peekMax() 检索并返回栈中最大元素，无需移除。
//
// - int popMax() 检索并返回栈中最大元素，并将其移除。如果有多个最大元素，只要移除 最靠近栈顶 的那个。
//
// 示例：
//
// 输入
// ["MaxStack", "push", "push", "push", "top", "popMax", "top", "peekMax", "pop", "top"]
// [[], [5], [1], [5], [], [], [], [], [], []]
// 输出
// [null, null, null, null, 5, 5, 1, 5, 1, 5]
//
// 解释
// MaxStack stk = new MaxStack();
// stk.push(5); // [5] - 5 既是栈顶元素，也是最大元素
// stk.push(1); // [5, 1] - 栈顶元素是 1，最大元素是 5
// stk.push(5); // [5, 1, 5] - 5 既是栈顶元素，也是最大元素
// stk.top(); // 返回 5，[5, 1, 5] - 栈没有改变
// stk.popMax(); // 返回 5，[5, 1] - 栈发生改变，栈顶元素不再是最大元素
// stk.top(); // 返回 1，[5, 1] - 栈没有改变
// stk.peekMax(); // 返回 5，[5, 1] - 栈没有改变
// stk.pop(); // 返回 1，[5] - 此操作后，5 既是栈顶元素，也是最大元素
// stk.top(); // 返回 5，[5] - 栈没有改变
//
// 提示：
//
// - -10^7
//
// - 最多调用 10^4 次 push、pop、top、peekMax 和 popMax
//
// - 调用 pop、top、peekMax 或 popMax 时，栈中 至少存在一个元素
//
// 进阶：
//
// - 试着设计解决方案：调用 top 方法的时间复杂度为 O(1) ，调用其他方法的时间复杂度为 O(logn) 。
//
// 【算法思路】
// 最大栈既需要像普通栈一样 O(1) 访问/弹出栈顶，又需要在 O(log n) 时间内查询当前最大值并在 popMax 时从栈中任意位置摘除「最靠近栈顶的」最大值。
// 因此将两套结构协同绑定：
// 1) 双向链表 stk 按入栈时间顺序串联所有节点，支持在 O(1) 时间内尾插、尾删及根据节点引用直接从中间摘除任意节点；
// 2) 有序映射/集合按节点数值从小到大索引这些链表节点（当存在多个相同最大值时，按入栈先后保存或定位到最晚入栈的节点），支持 O(log n) 插入、删除与提取最大值。
// 任何弹出操作（pop 或 popMax）均同步从双向链表与有序集合中删除同一节点，保持两者严格一致。
//
// 【图示推演】
// 示例：push(5) -> push(1) -> push(5) -> top() -> popMax() -> top() -> peekMax() -> pop()
//   push(5, 1, 5): 链表 [5(A) <-> 1 <-> 5(B)]；有序集合 {1: [1], 5: [5(A), 5(B)]}
//   top()    -> 链表尾 5(B) -> 返回 5
//   popMax() -> 取有序集合最大键 5 的最晚节点 5(B)，从链表与集合同步摘除 -> 返回 5
//   此时链表 [5(A) <-> 1]，top() 返回 1，peekMax() 返回 5
//   pop()    -> 弹出链表尾 1，同时从集合移除 1 -> 返回 1
//
// 【复杂度分析】
// - 时间复杂度：top 为 O(1)；push、pop、peekMax（若 O(1) 取尾元素则 peekMax 为 O(1) 或 O(log n)）、popMax 均为 O(log n)。
// - 空间复杂度：O(n)，双向链表与有序集合各存 n 个节点引用。
//
// 【语言实现说明】
// Java 实现手写双向链表 DoubleLinkedList，并配合 TreeMap<Integer, List<Node>> 将同值节点按入栈顺序追加到 List 末尾，删除时取末尾节点即可定位最靠近栈顶的实例。
// ============================================================================
// clang-format on

class Node {
    public int val;
    public Node prev, next;

    public Node() {
    }

    public Node(int val) {
        this.val = val;
    }
}

class DoubleLinkedList {
    private final Node head = new Node();
    private final Node tail = new Node();

    public DoubleLinkedList() {
        head.next = tail;
        tail.prev = head;
    }

    public Node append(int val) {
        Node node = new Node(val);
        node.next = tail;
        node.prev = tail.prev;
        tail.prev = node;
        node.prev.next = node;
        return node;
    }

    // 双向链表 O(1) 摘除任意指定节点
    public static Node remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        return node;
    }

    public Node pop() {
        return remove(tail.prev);
    }

    public int peek() {
        return tail.prev.val;
    }
}

class MaxStack {
    private DoubleLinkedList stk = new DoubleLinkedList();
    private TreeMap<Integer, List<Node>> tm = new TreeMap<>();

    public MaxStack() {
    }

    public void push(int x) {
        // 节点加入链表尾部，并在 TreeMap 对应值列表末尾登记引用
        Node node = stk.append(x);
        tm.computeIfAbsent(x, k -> new ArrayList<>()).add(node);
    }

    public int pop() {
        Node node = stk.pop();
        // 弹出链表尾节点后，同步移除 TreeMap 中该值列表的最后一个对应节点
        List<Node> nodes = tm.get(node.val);
        int x = nodes.remove(nodes.size() - 1).val;
        if (nodes.isEmpty()) {
            tm.remove(node.val);
        }
        return x;
    }

    public int top() {
        return stk.peek();
    }

    public int peekMax() {
        return tm.lastKey();
    }

    public int popMax() {
        // 读取 TreeMap 最大键并摘除其最后入栈的节点，同时在链表中删除
        int x = peekMax();
        List<Node> nodes = tm.get(x);
        Node node = nodes.remove(nodes.size() - 1);
        if (nodes.isEmpty()) {
            tm.remove(x);
        }
        DoubleLinkedList.remove(node);
        return x;
    }
}

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack obj = new MaxStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.peekMax();
 * int param_5 = obj.popMax();
 */