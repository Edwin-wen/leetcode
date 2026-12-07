// ============================================================================
// 1381. 设计一个支持增量操作的栈 - 方法一：数组模拟
// 【题目描述】
// 请你设计一个支持对其元素进行增量操作的栈。
//
// 实现自定义栈类 CustomStack ：
//
// - CustomStack(int maxSize)：用 maxSize 初始化对象，maxSize 是栈中最多能容纳的元素数量。
//
// - void push(int x)：如果栈还未增长到 maxSize ，就将 x 添加到栈顶。
//
// - int pop()：弹出栈顶元素，并返回栈顶的值，或栈为空时返回 -1 。
//
// - void inc(int k, int val)：栈底的 k 个元素的值都增加 val 。如果栈中元素总数小于 k ，则栈中的所有元素都增加 val 。
//
// 示例：
//
// 输入：
// ["CustomStack","push","push","pop","push","push","push","increment","increment","pop","pop","pop","pop"]
// [[3],[1],[2],[],[2],[3],[4],[5,100],[2,100],[],[],[],[]]
// 输出：
// [null,null,null,2,null,null,null,null,null,103,202,201,-1]
// 解释：
// CustomStack stk = new CustomStack(3); // 栈是空的 []
// stk.push(1); // 栈变为 [1]
// stk.push(2); // 栈变为 [1, 2]
// stk.pop(); // 返回 2 --> 返回栈顶值 2，栈变为 [1]
// stk.push(2); // 栈变为 [1, 2]
// stk.push(3); // 栈变为 [1, 2, 3]
// stk.push(4); // 栈仍然是 [1, 2, 3]，不能添加其他元素使栈大小变为 4
// stk.increment(5, 100); // 栈变为 [101, 102, 103]
// stk.increment(2, 100); // 栈变为 [201, 202, 103]
// stk.pop(); // 返回 103 --> 返回栈顶值 103，栈变为 [201, 202]
// stk.pop(); // 返回 202 --> 返回栈顶值 202，栈变为 [201]
// stk.pop(); // 返回 201 --> 返回栈顶值 201，栈变为 []
// stk.pop(); // 返回 -1 --> 栈为空，返回 -1
//
// 提示：
//
// - 1 <= maxSize, x, k <= 1000
//
// - 0 <= val <= 100
//
// - 每种方法 increment，push 以及 pop 分别最多调用 1000 次
//
// 【算法思路】
// 使用定长数组 stk 模拟栈，指针 i 表示当前栈中元素个数（下一个入栈位置），并配合懒标记数组 add 实现 O(1) 的增量操作。
// add[idx] 表示栈底到下标 idx 的所有元素共需额外累加的增量；调用 increment(k, val) 时，只需在 add[min(i, k) - 1] 上累加 val。
// 调用 pop() 弹出栈顶元素 stk[--i] 时，真实值为 stk[i] + add[i]，同时将 add[i] 下传给 add[i - 1] 并清零 add[i]，保证懒标记随出栈逐层生效。
// 【图示推演】
// maxSize=3, 依次 push(1), push(2), push(3) -> stk=[1,2,3], add=[0,0,0], i=3
// inc(2, 100): add[1] += 100 -> add=[0,100,0]
// pop(): i=2, 返回 3+add[2]=3, add[1]+=0, add[2]=0
// pop(): i=1, 返回 2+add[1]=102, add[0]+=100, add[1]=0
// pop(): i=0, 返回 1+add[0]=101, add[0]=0
// 【复杂度分析】
// 时间复杂度：push、pop、increment 操作均为 O(1)。
// 空间复杂度：O(maxSize)，用于存储栈数组和增量懒标记数组。
// ============================================================================

class CustomStack {
    private stk: number[];
    private add: number[];
    private i: number;

    constructor(maxSize: number) {
        this.stk = Array(maxSize).fill(0);
        this.add = Array(maxSize).fill(0);
        this.i = 0;
    }

    push(x: number): void {
        if (this.i < this.stk.length) {
            // 栈未满时压入栈顶并递增指针
            this.stk[this.i++] = x;
        }
    }

    pop(): number {
        if (this.i <= 0) {
            return -1;
        }
        // 弹出栈顶元素并叠加当前层的增量标记
        const ans = this.stk[--this.i] + this.add[this.i];
        if (this.i > 0) {
            // 将懒标记传递给下一层，随后清零当前位
            this.add[this.i - 1] += this.add[this.i];
        }
        this.add[this.i] = 0;
        return ans;
    }

    increment(k: number, val: number): void {
        if (this.i > 0) {
            // 在 min(i, k) - 1 处累加增量实现 O(1) 更新
            this.add[Math.min(this.i, k) - 1] += val;
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * var obj = new CustomStack(maxSize)
 * obj.push(x)
 * var param_2 = obj.pop()
 * obj.increment(k,val)
 */
