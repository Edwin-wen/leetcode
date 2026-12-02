// ============================================================================
// 2166. 设计位集 - 方法一：双数组（原串 + 补串）+ 计数维护
//
// 【算法思路】
// 若 flip() 逐位取反，单次操作需 O(size)，在多次翻转时会超时。因此同时维护当前位串 a 与其按位取反的补串 b，并维护当前 1 的个数 cnt。
// fix/unfix 只需 O(1) 同步修改 a[idx]、b[idx] 与 cnt；flip() 只需 O(1) 交换 a 和 b 的引用并将 cnt 更新为 size - cnt；all/one/count 均可 O(1) 直接通过 cnt 判断，toString() 直接返回 a。
//
// 【图示推演】
// 以 size = 5 为例：
//   初始：a=「00000」, b=「11111」, cnt=0
//   fix(3), fix(1)：a=「01010」, b=「10101」, cnt=2
//   flip()：交换 a, b -> a=「10101」, b=「01010」, cnt=5-2=3
//   unfix(0)：a=「00101」, b=「11010」, cnt=2
//
// 【复杂度分析】
// - 时间复杂度：初始化与 toString 为 O(size)，fix、unfix、flip、all、one、count 均为 O(1)。
// - 空间复杂度：O(size)，用于存储原串 a 与补串 b。
// ============================================================================

type Bitset struct {
	a   []byte
	b   []byte
	cnt int
}

func Constructor(size int) Bitset {
	// 初始化全 0 原串 a 与全 1 补串 b
	a := bytes.Repeat([]byte{'0'}, size)
	b := bytes.Repeat([]byte{'1'}, size)
	return Bitset{a, b, 0}
}

func (this *Bitset) Fix(idx int) {
	// 仅当原位为 0 时才递增 cnt，同时维护补串 b[idx]='0'
	if this.a[idx] == '0' {
		this.a[idx] = '1'
		this.cnt++
	}
	this.b[idx] = '0'
}

func (this *Bitset) Unfix(idx int) {
	if this.a[idx] == '1' {
		this.a[idx] = '0'
		this.cnt--
	}
	this.b[idx] = '1'
}

func (this *Bitset) Flip() {
	// 交换原串与补串切片头实现 O(1) 翻转，cnt 更新为 len(a)-cnt
	this.a, this.b = this.b, this.a
	this.cnt = len(this.a) - this.cnt
}

func (this *Bitset) All() bool {
	return this.cnt == len(this.a)
}

func (this *Bitset) One() bool {
	return this.cnt > 0
}

func (this *Bitset) Count() int {
	return this.cnt
}

func (this *Bitset) ToString() string {
	return string(this.a)
}

/**
 * Your Bitset object will be instantiated and called as such:
 * obj := Constructor(size);
 * obj.Fix(idx);
 * obj.Unfix(idx);
 * obj.Flip();
 * param_4 := obj.All();
 * param_5 := obj.One();
 * param_6 := obj.Count();
 * param_7 := obj.ToString();
 */