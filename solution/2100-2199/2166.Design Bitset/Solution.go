// ============================================================================
// 2166. 设计位集 - 方法一：双数组（原串 + 补串）+ 计数维护
//
// 【题目描述】
// 位集 Bitset 是一种能以紧凑形式存储位的数据结构。
//
// 请你实现 Bitset 类。
//
// - Bitset(int size) 用 size 个位初始化 Bitset ，所有位都是 0 。
//
// - void fix(int idx) 将下标为 idx 的位上的值更新为 1 。如果值已经是 1 ，则不会发生任何改变。
//
// - void unfix(int idx) 将下标为 idx 的位上的值更新为 0 。如果值已经是 0 ，则不会发生任何改变。
//
// - void flip() 翻转 Bitset 中每一位上的值。换句话说，所有值为 0 的位将会变成 1 ，反之亦然。
//
// - boolean all() 检查 Bitset 中 每一位 的值是否都是 1 。如果满足此条件，返回 true ；否则，返回 false 。
//
// - boolean one() 检查 Bitset 中 是否 至少一位 的值是 1 。如果满足此条件，返回 true ；否则，返回 false 。
//
// - int count() 返回 Bitset 中值为 1 的位的 总数 。
//
// - String toString() 返回 Bitset 的当前组成情况。注意，在结果字符串中，第 i 个下标处的字符应该与 Bitset 中的第 i 位一致。
//
// 示例：
//
// 输入
// ["Bitset", "fix", "fix", "flip", "all", "unfix", "flip", "one", "unfix", "count", "toString"]
// [[5], [3], [1], [], [], [0], [], [], [0], [], []]
// 输出
// [null, null, null, null, false, null, null, true, null, 2, "01010"]
//
// 解释
// Bitset bs = new Bitset(5); // bitset = "00000".
// bs.fix(3); // 将 idx = 3 处的值更新为 1 ，此时 bitset = "00010" 。
// bs.fix(1); // 将 idx = 1 处的值更新为 1 ，此时 bitset = "01010" 。
// bs.flip(); // 翻转每一位上的值，此时 bitset = "10101" 。
// bs.all(); // 返回 False ，bitset 中的值不全为 1 。
// bs.unfix(0); // 将 idx = 0 处的值更新为 0 ，此时 bitset = "00101" 。
// bs.flip(); // 翻转每一位上的值，此时 bitset = "11010" 。
// bs.one(); // 返回 True ，至少存在一位的值为 1 。
// bs.unfix(0); // 将 idx = 0 处的值更新为 0 ，此时 bitset = "01010" 。
// bs.count(); // 返回 2 ，当前有 2 位的值为 1 。
// bs.toString(); // 返回 "01010" ，即 bitset 的当前组成情况。
//
// 提示：
//
// - 1 <= size <= 10^5
//
// - 0 <= idx <= size - 1
//
// - 至多调用 fix、unfix、flip、all、one、count 和 toString 方法 总共 10^5 次
//
// - 至少调用 all、one、count 或 toString 方法一次
//
// - 至多调用 toString 方法 5 次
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