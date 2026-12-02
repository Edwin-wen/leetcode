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
public:
    MyStack() {
    }

    void push(int x) {
        // 先将新元素放入空辅助队列 q2 的队首位置
        q2.push(x);
        // 将主队列 q1 中的旧元素全部依次追加到新元素之后
        while (!q1.empty()) {
            q2.push(q1.front());
            q1.pop();
        }
        // 交换 q1 与 q2，确保 q1 队首始终是最新入栈的栈顶元素
        swap(q1, q2);
    }

    int pop() {
        // 由于 q1 已按栈序排列，直接弹出队首即为栈顶
        int x = q1.front();
        q1.pop();
        return x;
    }

    int top() {
        return q1.front();
    }

    bool empty() {
        return q1.empty();
    }

private:
    queue<int> q1;
    queue<int> q2;
};

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack* obj = new MyStack();
 * obj->push(x);
 * int param_2 = obj->pop();
 * int param_3 = obj->top();
 * bool param_4 = obj->empty();
 */