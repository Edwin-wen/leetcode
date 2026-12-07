// ============================================================================
// 1472. 设计浏览器历史记录 - 方法一：双栈
//
// 【题目描述】
// 你有一个只支持单个标签页的 浏览器 ，最开始你浏览的网页是 homepage ，你可以访问其他的网站 url ，也可以在浏览历史中后退 steps 步或前进 steps 步。
//
// 请你实现 BrowserHistory 类：
//
// - BrowserHistory(string homepage) ，用 homepage 初始化浏览器类。
//
// - void visit(string url) 从当前页跳转访问 url 对应的页面 。执行此操作会把浏览历史前进的记录全部删除。
//
// - string back(int steps) 在浏览历史中后退 steps 步。如果你只能在浏览历史中后退至多 x 步且 steps > x ，那么你只后退 x 步。请返回后退 至多 steps 步以后的 url 。
//
// - string forward(int steps) 在浏览历史中前进 steps 步。如果你只能在浏览历史中前进至多 x 步且 steps > x ，那么你只前进 x 步。请返回前进 至多 steps步以后的 url 。
//
// 示例：
//
// 输入：
// ["BrowserHistory","visit","visit","visit","back","back","forward","visit","forward","back","back"]
// [["leetcode.com"],["google.com"],["facebook.com"],["youtube.com"],[1],[1],[1],["linkedin.com"],[2],[2],[7]]
// 输出：
// [null,null,null,null,"facebook.com","google.com","facebook.com",null,"linkedin.com","google.com","leetcode.com"]
//
// 解释：
// BrowserHistory browserHistory = new BrowserHistory("leetcode.com");
// browserHistory.visit("google.com"); // 你原本在浏览 "leetcode.com" 。访问 "google.com"
// browserHistory.visit("facebook.com"); // 你原本在浏览 "google.com" 。访问 "facebook.com"
// browserHistory.visit("youtube.com"); // 你原本在浏览 "facebook.com" 。访问 "youtube.com"
// browserHistory.back(1); // 你原本在浏览 "youtube.com" ，后退到 "facebook.com" 并返回 "facebook.com"
// browserHistory.back(1); // 你原本在浏览 "facebook.com" ，后退到 "google.com" 并返回 "google.com"
// browserHistory.forward(1); // 你原本在浏览 "google.com" ，前进到 "facebook.com" 并返回 "facebook.com"
// browserHistory.visit("linkedin.com"); // 你原本在浏览 "facebook.com" 。 访问 "linkedin.com"
// browserHistory.forward(2); // 你原本在浏览 "linkedin.com" ，你无法前进任何步数。
// browserHistory.back(2); // 你原本在浏览 "linkedin.com" ，后退两步依次先到 "facebook.com" ，然后到 "google.com" ，并返回 "google.com"
// browserHistory.back(7); // 你原本在浏览 "google.com"， 你只能后退一步到 "leetcode.com" ，并返回 "leetcode.com"
//
// 提示：
//
// - 1 <= homepage.length <= 20
//
// - 1 <= url.length <= 20
//
// - 1 <= steps <= 100
//
// - homepage 和 url 都只包含 '.' 或者小写英文字母。
//
// - 最多调用 5000 次 visit， back 和 forward 函数。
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

type BrowserHistory struct {
	stk1 []string
	stk2 []string
}

func Constructor(homepage string) BrowserHistory {
	t := BrowserHistory{[]string{}, []string{}}
	t.Visit(homepage)
	return t
}

func (this *BrowserHistory) Visit(url string) {
	// 压入新页面并重置前进栈 stk2
	this.stk1 = append(this.stk1, url)
	this.stk2 = []string{}
}

func (this *BrowserHistory) Back(steps int) string {
	// 后退时将 stk1 栈顶移至 stk2，至少保留主页
	for i := 0; i < steps && len(this.stk1) > 1; i++ {
		this.stk2 = append(this.stk2, this.stk1[len(this.stk1)-1])
		this.stk1 = this.stk1[:len(this.stk1)-1]
	}
	return this.stk1[len(this.stk1)-1]
}

func (this *BrowserHistory) Forward(steps int) string {
	// 前进时将 stk2 栈顶移回 stk1
	for i := 0; i < steps && len(this.stk2) > 0; i++ {
		this.stk1 = append(this.stk1, this.stk2[len(this.stk2)-1])
		this.stk2 = this.stk2[:len(this.stk2)-1]
	}
	return this.stk1[len(this.stk1)-1]
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * obj := Constructor(homepage);
 * obj.Visit(url);
 * param_2 := obj.Back(steps);
 * param_3 := obj.Forward(steps);
 */