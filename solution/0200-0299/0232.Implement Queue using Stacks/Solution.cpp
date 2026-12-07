// clang-format off
// ============================================================================
// 232. 用栈实现队列 - 方法一：双栈
//
// 【题目描述】
// 请你仅使用两个栈实现先入先出队列。队列应当支持一般队列支持的所有操作（push、pop、peek、empty）：
//
// 实现 MyQueue 类：
//
// - void push(int x) 将元素 x 推到队列的末尾
//
// - int pop() 从队列的开头移除并返回元素
//
// - int peek() 返回队列开头的元素
//
// - boolean empty() 如果队列为空，返回 true ；否则，返回 false
//
// 说明：
//
// - 你 只能 使用标准的栈操作 —— 也就是只有 push to top, peek/pop from top, size, 和 is empty 操作是合法的。
//
// - 你所使用的语言也许不支持栈。你可以使用 list 或者 deque（双端队列）来模拟一个栈，只要是标准的栈操作即可。
//
// 示例 1：
//
// 输入：
// ["MyQueue", "push", "push", "peek", "pop", "empty"]
// [[], [1], [2], [], [], []]
// 输出：
// [null, null, null, 1, 1, false]
//
// 解释：
// MyQueue myQueue = new MyQueue();
// myQueue.push(1); // queue is: [1]
// myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
// myQueue.peek(); // return 1
// myQueue.pop(); // return 1, queue is [2]
// myQueue.empty(); // return false
//
// 提示：
//
// - 1 <= x <= 9
//
// - 最多调用 100 次 push、pop、peek 和 empty
//
// - 假设所有操作都是有效的 （例如，一个空的队列不会调用 pop 或者 peek 操作）
//
// 进阶：
//
// - 你能否实现每个操作均摊时间复杂度为 O(1) 的队列？换句话说，执行 n 个操作的总时间复杂度为 O(n) ，即使其中一个操作可能花费较长时间。
//
// 【算法思路】
// 单个栈只能后进先出，但将元素从一个栈全部弹出并压入另一个栈后，元素的出栈顺序会发生反转，正好符合队列的先入先出（FIFO）次序。
// 因此维护输入栈 stk1 与输出栈 stk2：push 始终直接压入 stk1；pop 和 peek 前若 stk2 为空，才将 stk1 当前所有元素一次性倾倒入 stk2（称为 move），这样 stk2 栈顶就始终是最早入队的队首元素。由于每个元素至多经历「入 stk1 -> 转 stk2 -> 出 stk2」，均摊操作时间为常数。
//
// 【图示推演】
// 操作序列 push(1), push(2), peek(), pop(), push(3)：
//   push(1), push(2): stk1=[1, 2(顶)], stk2=[]
//   peek() -> stk2 为空触发 move: stk1=[] , stk2=[2, 1(顶)] => 返回 1
//   pop()  -> stk2 非空直接弹栈顶: stk2=[2(顶)] => 弹出 1
//   push(3)-> 仅压入 stk1: stk1=[3(顶)], stk2=[2(顶)]（不破坏 stk2 中更早元素的顺序）
//
// 【复杂度分析】
// 时间复杂度：push 与 empty 为 O(1)，pop 与 peek 为均摊 O(1)（每个元素最多被搬运一次）。
// 空间复杂度：O(n)，两个栈共同存储队列中的所有 n 个元素。
// ============================================================================
// clang-format on

class MyQueue {
public:
    MyQueue() {
    }

    void push(int x) {
        // 新元素直接入输入栈 stk1，复杂度 O(1)
        stk1.push(x);
    }

    int pop() {
        // 出队前确保输出栈 stk2 顶部已准备好队首元素
        move();
        int ans = stk2.top();
        stk2.pop();
        return ans;
    }

    int peek() {
        move();
        return stk2.top();
    }

    bool empty() {
        // 只有输入栈和输出栈同时为空时，队列才为空
        return stk1.empty() && stk2.empty();
    }

private:
    stack<int> stk1;
    stack<int> stk2;

    void move() {
        // 仅当 stk2 为空时才批量搬运 stk1，避免打乱 stk2 中更早元素顺序并保证均摊 O(1)
        if (stk2.empty()) {
            while (!stk1.empty()) {
                stk2.push(stk1.top());
                stk1.pop();
            }
        }
    }
};

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue* obj = new MyQueue();
 * obj->push(x);
 * int param_2 = obj->pop();
 * int param_3 = obj->peek();
 * bool param_4 = obj->empty();
 */