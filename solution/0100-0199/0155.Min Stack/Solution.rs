// ============================================================================
// 155. 最小栈 - 方法一：双栈（主栈 + 同步最小值栈）
//
// 【题目描述】
// 设计一个支持 push ，pop ，top 操作，并能在常数时间内检索到最小元素的栈。
//
// 实现 MinStack 类:
//
// - MinStack() 初始化堆栈对象。
//
// - void push(int value) 将元素 value 推入堆栈。
//
// - void pop() 删除堆栈顶部的元素。
//
// - int top() 获取堆栈顶部的元素。
//
// - int getMin() 获取堆栈中的最小元素。
//
// 示例 1:
//
// 输入：
// ["MinStack","push","push","push","getMin","pop","top","getMin"]
// [[],[-2],[0],[-3],[],[],[],[]]
//
// 输出：
// [null,null,null,null,-3,null,0,-2]
//
// 解释：
// MinStack minStack = new MinStack();
// minStack.push(-2);
// minStack.push(0);
// minStack.push(-3);
// minStack.getMin(); --> 返回 -3.
// minStack.pop();
// minStack.top(); --> 返回 0.
// minStack.getMin(); --> 返回 -2.
//
// 提示：
//
// - -2^31 <= val <= 2^31 - 1
//
// - pop、top 和 getMin 操作总是在 非空栈 上调用
//
// - push, pop, top, and getMin最多被调用 3 * 10^4 次
//
// 【算法思路】
// 为了在 O(1) 时间内返回栈内当前最小值，引入辅助栈 stk2 与数据栈 stk1 同步进出：
// 1. 初始化时向 stk2 压入无穷大哨兵，免去判空分支；
// 2. push(val)：将 val 压入 stk1，同时将 min(val, stk2.top()) 压入 stk2（记录当前栈前缀最小值）；
// 3. pop()：stk1 与 stk2 同步弹出栈顶，自动回退到上一状态的最小值；
// 4. top() 返回 stk1 栈顶，getMin() 直接返回 stk2 栈顶。
//
// 【图示推演】
// 以 push(-2), push(0), push(-3), getMin(), pop(), top(), getMin() 为例：
// push(-2): stk1=[-2],      stk2=[+INF, -2]
// push(0):  stk1=[-2, 0],   stk2=[+INF, -2, -2]
// push(-3): stk1=[-2,0,-3], stk2=[+INF, -2, -2, -3] -> getMin() = -3
// pop():    stk1=[-2, 0],   stk2=[+INF, -2, -2]     -> top() = 0, getMin() = -2
//
// 【复杂度分析】
// 时间复杂度：push、pop、top、getMin 全部操作均为 O(1)。
// 空间复杂度：O(n)，辅助栈与数据栈同规模，最多存储 n + 1 个元素。
//
// 【语言实现说明】
// Rust 版本采用「非严格单调递减辅助栈」优化空间：仅当新值 x <= 当前最小值时才压入 stk2（用 >= 允许重复最小值入栈），pop 时仅当弹出值等于 stk2 栈顶时才同步弹出 stk2。
// ============================================================================

use std::collections::VecDeque;
struct MinStack {
    stk1: VecDeque<i32>,
    stk2: VecDeque<i32>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl MinStack {
    fn new() -> Self {
        Self {
            stk1: VecDeque::new(),
            stk2: VecDeque::new(),
        }
    }

    fn push(&mut self, x: i32) {
        self.stk1.push_back(x);
        // 仅当新元素不大于当前最小值（含相等，防重复最小值误删）时才压入 stk2
        if self.stk2.is_empty() || *self.stk2.back().unwrap() >= x {
            self.stk2.push_back(x);
        }
    }

    fn pop(&mut self) {
        let val = self.stk1.pop_back().unwrap();
        // 若弹出的恰好是当前最小值，才将 stk2 栈顶一并弹出
        if *self.stk2.back().unwrap() == val {
            self.stk2.pop_back();
        }
    }

    fn top(&self) -> i32 {
        *self.stk1.back().unwrap()
    }

    // stk2 末尾始终保存着当前栈中的最小元素
    fn get_min(&self) -> i32 {
        *self.stk2.back().unwrap()
    }
}
