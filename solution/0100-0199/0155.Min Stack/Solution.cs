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

public class MinStack {
    private Stack<int> stk1 = new Stack<int>();
    private Stack<int> stk2 = new Stack<int>();

    public MinStack() {
        // 向最小栈底压入 int.MaxValue 作为哨兵
        stk2.Push(int.MaxValue);
    }

    public void Push(int x) {
        stk1.Push(x);
        // 同步维护截至当前元素的全局最小值
        stk2.Push(Math.Min(x, GetMin()));
    }

    public void Pop() {
        // 弹出时数据栈与最小栈保持高度一致
        stk1.Pop();
        stk2.Pop();
    }

    public int Top() {
        return stk1.Peek();
    }

    public int GetMin() {
        return stk2.Peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.Push(x);
 * obj.Pop();
 * int param_3 = obj.Top();
 * int param_4 = obj.GetMin();
 */
