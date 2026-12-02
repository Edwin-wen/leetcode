// ============================================================================
// 1472. 设计浏览器历史记录 - 方法一：双栈
//
// 【算法思路】
// 1. 使用两个栈 stk1 和 stk2：stk1 存储从主页到当前页的浏览路径（栈顶即当前页），stk2 存储后退后可前进的页面。
// 2. visit(url)：将新页面压入 stk1，同时清空 stk2（丢弃所有前进历史）。
// 3. back(steps)：循环至多 steps 次且保持 stk1 至少保留 1 个元素（主页不可弹出），将 stk1 栈顶移入 stk2，最后返回 stk1 栈顶。
// 4. forward(steps)：循环至多 steps 次且 stk2 非空，将 stk2 栈顶移回 stk1，最后返回 stk1 栈顶。
//
// 【图示推演】
// 操作序列：init(lc) -> visit(gg) -> visit(fb) -> back(1) -> forward(1) -> visit(li)
//   init(lc)   : stk1=[lc]           stk2=[]
//   visit(gg)  : stk1=[lc, gg]       stk2=[]
//   visit(fb)  : stk1=[lc, gg, fb]   stk2=[]
//   back(1)    : stk1=[lc, gg]       stk2=[fb]   -> 返回 gg
//   forward(1) : stk1=[lc, gg, fb]   stk2=[]     -> 返回 fb
//   visit(li)  : stk1=[lc, gg, fb, li] stk2=[]
//
// 【复杂度分析】
// - 时间复杂度：visit 为 O(1)，back 与 forward 为 O(steps)。
// - 空间复杂度：O(n)，n 为浏览历史记录的页面总数。
// ============================================================================

class BrowserHistory {
    private stk1: string[] = [];
    private stk2: string[] = [];

    constructor(homepage: string) {
        this.visit(homepage);
    }

    visit(url: string): void {
        // 压入新页面并清空前进栈 stk2
        this.stk1.push(url);
        this.stk2 = [];
    }

    back(steps: number): string {
        // 后退至多 steps 步，确保 stk1 至少保留主页
        for (let i = 0; i < steps && this.stk1.length > 1; ++i) {
            this.stk2.push(this.stk1.pop()!);
        }
        return this.stk1.at(-1)!;
    }

    forward(steps: number): string {
        // 前进至多 steps 步，从 stk2 移回 stk1
        for (let i = 0; i < steps && this.stk2.length; ++i) {
            this.stk1.push(this.stk2.pop()!);
        }
        return this.stk1.at(-1)!;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * var obj = new BrowserHistory(homepage)
 * obj.visit(url)
 * var param_2 = obj.back(steps)
 * var param_3 = obj.forward(steps)
 */
