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