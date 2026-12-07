// ============================================================================
// 225. 用队列实现栈 - 方法一：两个队列
//
// 【题目描述】
// 请你仅使用两个队列实现一个后入先出（LIFO）的栈，并支持普通栈的全部四种操作（push、top、pop 和 empty）。
//
// 实现 MyStack 类：
//
// - void push(int x) 将元素 x 压入栈顶。
//
// - int pop() 移除并返回栈顶元素。
//
// - int top() 返回栈顶元素。
//
// - boolean empty() 如果栈是空的，返回 true ；否则，返回 false 。
//
// 注意：
//
// - 你只能使用队列的标准操作 —— 也就是 push to back、peek/pop from front、size 和 is empty 这些操作。
//
// - 你所使用的语言也许不支持队列。 你可以使用 list （列表）或者 deque（双端队列）来模拟一个队列 , 只要是标准的队列操作即可。
//
// 示例：
//
// 输入：
// ["MyStack", "push", "push", "top", "pop", "empty"]
// [[], [1], [2], [], [], []]
// 输出：
// [null, null, null, 2, 2, false]
//
// 解释：
// MyStack myStack = new MyStack();
// myStack.push(1);
// myStack.push(2);
// myStack.top(); // 返回 2
// myStack.pop(); // 返回 2
// myStack.empty(); // 返回 False
//
// 提示：
//
// - 1 <= x <= 9
//
// - 最多调用100 次 push、pop、top 和 empty
//
// - 每次调用 pop 和 top 都保证栈不为空
//
// 进阶：你能否仅用一个队列来实现栈。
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
//
// 【语言实现说明】
// Rust 版本将搬运逻辑拆分为 move_data，并通过 clone 交换 q_1 与 q_2（结构体中的 index 字段未参与计算）。
// ============================================================================

use std::collections::VecDeque;

struct MyStack {
    /// There could only be two status at all time
    /// 1. One contains N elements, the other is empty
    /// 2. One contains N - 1 elements, the other contains exactly 1 element
    q_1: VecDeque<i32>,
    q_2: VecDeque<i32>,
    // Either 1 or 2, originally begins from 1
    index: i32,
}

impl MyStack {
    fn new() -> Self {
        Self {
            q_1: VecDeque::new(),
            q_2: VecDeque::new(),
            index: 1,
        }
    }

    fn move_data(&mut self) {
        // Always move from q1 to q2
        assert!(self.q_2.len() == 1);
        // 将 q_1 中已有元素依次出队并追加到刚放入新元素的 q_2 尾部
        while !self.q_1.is_empty() {
            self.q_2.push_back(self.q_1.pop_front().unwrap());
        }
        // 交换 q_1 与 q_2，使 q_1 的队首始终保存最新压入的栈顶元素
        let tmp = self.q_1.clone();
        self.q_1 = self.q_2.clone();
        self.q_2 = tmp;
    }

    fn push(&mut self, x: i32) {
        // 先向空队列 q_2 插入新元素，再调用 move_data 重排顺序
        self.q_2.push_back(x);
        self.move_data();
    }

    fn pop(&mut self) -> i32 {
        // 弹出 q_1 队首即对应栈顶出栈操作
        self.q_1.pop_front().unwrap()
    }

    fn top(&mut self) -> i32 {
        *self.q_1.front().unwrap()
    }

    fn empty(&self) -> bool {
        self.q_1.is_empty()
    }
}
