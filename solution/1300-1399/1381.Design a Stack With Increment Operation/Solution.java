// clang-format off
// ============================================================================
// 1381. 设计一个支持增量操作的栈 - 方法一：数组模拟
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
// clang-format on

class CustomStack {
    private int[] stk;
    private int[] add;
    private int i;

    public CustomStack(int maxSize) {
        stk = new int[maxSize];
        add = new int[maxSize];
    }

    public void push(int x) {
        if (i < stk.length) {
            // 栈未满时压入元素并递增栈顶指针
            stk[i++] = x;
        }
    }

    public int pop() {
        if (i <= 0) {
            return -1;
        }
        // 弹出栈顶并加上当前层的增量懒标记
        int ans = stk[--i] + add[i];
        if (i > 0) {
            // 把当前增量下传给下一层元素并重置当前标记
            add[i - 1] += add[i];
        }
        add[i] = 0;
        return ans;
    }

    public void increment(int k, int val) {
        if (i > 0) {
            // 利用懒标记在 min(i, k) - 1 处 O(1) 累加增量
            add[Math.min(i, k) - 1] += val;
        }
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */