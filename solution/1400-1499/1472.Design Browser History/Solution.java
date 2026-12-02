// clang-format off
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
// clang-format on

class BrowserHistory {
    private Deque<String> stk1 = new ArrayDeque<>();
    private Deque<String> stk2 = new ArrayDeque<>();

    public BrowserHistory(String homepage) {
        visit(homepage);
    }

    public void visit(String url) {
        // 压入新访问页面并清空前进栈 stk2
        stk1.push(url);
        stk2.clear();
    }

    public String back(int steps) {
        // 后退至多 steps 步，保持 stk1 至少剩主页
        for (; steps > 0 && stk1.size() > 1; --steps) {
            stk2.push(stk1.pop());
        }
        return stk1.peek();
    }

    public String forward(int steps) {
        // 前进至多 steps 步，将 stk2 栈顶移回 stk1
        for (; steps > 0 && !stk2.isEmpty(); --steps) {
            stk1.push(stk2.pop());
        }
        return stk1.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */