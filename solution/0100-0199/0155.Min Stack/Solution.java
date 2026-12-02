// clang-format off
// ============================================================================
// 155. 最小栈 - 方法一：双栈（主栈 + 同步最小值栈）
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
// ============================================================================
// clang-format on

class MinStack {
    private Deque<Integer> stk1 = new ArrayDeque<>();
    private Deque<Integer> stk2 = new ArrayDeque<>();

    public MinStack() {
        // 哨兵值 Integer.MAX_VALUE 简化首次入栈比较逻辑
        stk2.push(Integer.MAX_VALUE);
    }

    public void push(int val) {
        stk1.push(val);
        // 压入截至当前栈顶的最小值
        stk2.push(Math.min(val, stk2.peek()));
    }

    public void pop() {
        // 双栈同步弹出以回溯历史最小值
        stk1.pop();
        stk2.pop();
    }

    public int top() {
        return stk1.peek();
    }

    public int getMin() {
        return stk2.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */