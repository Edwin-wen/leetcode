// ============================================================================
// 232. 用栈实现队列 - 方法一：双栈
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

class MyQueue {
    stk1: number[];
    stk2: number[];

    constructor() {
        this.stk1 = [];
        this.stk2 = [];
    }

    push(x: number): void {
        // 新元素直接追加至输入栈 stk1 栈顶
        this.stk1.push(x);
    }

    pop(): number {
        // 先按需倾倒 stk1 至 stk2，再弹出 stk2 栈顶即队头
        this.move();
        return this.stk2.pop();
    }

    peek(): number {
        this.move();
        return this.stk2.at(-1);
    }

    empty(): boolean {
        return !this.stk1.length && !this.stk2.length;
    }

    move(): void {
        // 仅当 stk2 为空时才把 stk1 倒过来，保证老元素优先出队
        if (!this.stk2.length) {
            while (this.stk1.length) {
                this.stk2.push(this.stk1.pop()!);
            }
        }
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * var obj = new MyQueue()
 * obj.push(x)
 * var param_2 = obj.pop()
 * var param_3 = obj.peek()
 * var param_4 = obj.empty()
 */
