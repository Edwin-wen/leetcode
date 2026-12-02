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

var MinStack = function () {
    this.stk1 = [];
    // 用 Infinity 作为最小栈底哨兵
    this.stk2 = [Infinity];
};

/**
 * @param {number} val
 * @return {void}
 */
MinStack.prototype.push = function (val) {
    this.stk1.push(val);
    // stk2 始终在栈顶保存当前 stk1 所有元素的最小值
    this.stk2.push(Math.min(this.stk2[this.stk2.length - 1], val));
};

/**
 * @return {void}
 */
MinStack.prototype.pop = function () {
    // 同步出栈以恢复上一个状态的最小值
    this.stk1.pop();
    this.stk2.pop();
};

/**
 * @return {number}
 */
MinStack.prototype.top = function () {
    return this.stk1[this.stk1.length - 1];
};

/**
 * @return {number}
 */
MinStack.prototype.getMin = function () {
    return this.stk2[this.stk2.length - 1];
};

/**
 * Your MinStack object will be instantiated and called as such:
 * var obj = new MinStack()
 * obj.push(val)
 * obj.pop()
 * var param_3 = obj.top()
 * var param_4 = obj.getMin()
 */
