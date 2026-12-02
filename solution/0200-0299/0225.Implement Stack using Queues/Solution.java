// clang-format off
// ============================================================================
// 225. 用队列实现栈 - 方法一：两个队列
//
// 【算法思路】
// 队列遵循先入先出（FIFO），而栈要求后入先出（LIFO）。可以通过在 push 时主动调整元素顺序，使主队列 q1 的队首永远保持为最新压入的栈顶元素。
// 具体做法：入栈时先把新元素 x 放入辅助空队列 q2，再将 q1 中原有元素逐个出队并依次追加到 q2 尾部，最后交换 q1 与 q2，使新元素排在 q1 队首、其余元素保持原有相对逆序；pop、top 与 empty 直接在 q1 队首 O(1) 完成。
//
// 【图示推演】
// 依次执行 push(1), push(2), push(3)：
//   push(1): q2=[1], q1=[]     --交换--> q1=[1], q2=[]
//   push(2): q2=[2], q1=[1]    --搬运--> q2=[2, 1]    --交换--> q1=[2, 1], q2=[]
//   push(3): q2=[3], q1=[2, 1] --搬运--> q2=[3, 2, 1] --交换--> q1=[3, 2, 1], q2=[]
//   此时 top() = q1.front() = 3，pop() 弹出 3，完全符合 LIFO 语义。
//
// 【复杂度分析】
// 时间复杂度：push 操作 O(n)，其余操作（pop、top、empty）均为 O(1)，其中 n 为栈内元素个数。
// 空间复杂度：O(n)，两个队列共存储栈中的 n 个元素。
// ============================================================================
// clang-format on

class MyStack {
    private Deque<Integer> q1 = new ArrayDeque<>();
    private Deque<Integer> q2 = new ArrayDeque<>();

    public MyStack() {
    }

    public void push(int x) {
        // 将新元素放入空队列 q2 作为新的栈顶
        q2.offer(x);
        // 将 q1 中所有旧元素依序转移到 q2 中新元素的后面
        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
        // 交换 q1 与 q2 的引用，清空 q2 供下次 push 复用
        Deque<Integer> q = q1;
        q1 = q2;
        q2 = q;
    }

    public int pop() {
        // q1 队首即为栈顶，pop 与 top 均可 O(1) 完成
        return q1.poll();
    }

    public int top() {
        return q1.peek();
    }

    public boolean empty() {
        return q1.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
