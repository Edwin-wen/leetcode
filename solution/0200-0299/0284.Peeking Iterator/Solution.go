// ============================================================================
// 284. 窥视迭代器 - 方法一：单元素预读缓存
//
// 【算法思路】
// 底层迭代器只提供消耗元素的 next() 和判断结尾的 hasNext()，而 peek() 需要在不推进位置的前提下返回下一个元素。
// 在包装类中维护两个状态：布尔标记 hasPeeked 表示当前是否已缓存下一个元素，变量 peekedElement 保存该预读值。
// 调用 peek() 时，若尚未缓存则调用底层 next() 读出并置 hasPeeked = true 后返回；调用 next() 时，若已缓存则清空标记并返回缓存值，否则直接调用底层 next()；调用 hasNext() 时只需判断 hasPeeked 为真或底层仍有元素。
//
// 【图示推演】
// 示例：输入 [1, 2, 3], 初始 hasPeeked=false
// next()    -> 未缓存 -> 直接调底层 next() 返回 1 (底层游标至 2)
// peek()    -> 未缓存 -> 调底层 next() 得 2 -> 置 hasPeeked=true, peeked=2 -> 返回 2
// next()    -> 已缓存 -> 清除 hasPeeked=false -> 返回缓存 2
// hasNext() -> hasPeeked=false 且底层 hasNext()=true -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：peek()、next()、hasNext() 均为 O(1)。
// - 空间复杂度：O(1)，仅额外缓存一个元素和布尔状态。
//
// 【语言实现说明】
// Go 实现在 Constructor 中即主动预读第一个元素（hasPeeked = iter.hasNext(), peekedElement = iter.next()），而非在首次 peek() 时才惰性缓存。
// ============================================================================

/*   Below is the interface for Iterator, which is already defined for you.
 *
 *   type Iterator struct {
 *
 *   }
 *
 *   func (this *Iterator) hasNext() bool {
 *		// Returns true if the iteration has more elements.
 *   }
 *
 *   func (this *Iterator) next() int {
 *		// Returns the next element in the iteration.
 *   }
 */

type PeekingIterator struct {
	iter          *Iterator
	hasPeeked     bool
	peekedElement int
}

func Constructor(iter *Iterator) *PeekingIterator {
	// 构造时即检查并预读首个元素到缓存中
	return &PeekingIterator{iter, iter.hasNext(), iter.next()}
}

func (this *PeekingIterator) hasNext() bool {
	// 只要缓存存在未消费元素或底层迭代器未耗尽即返回 true
	return this.hasPeeked || this.iter.hasNext()
}

func (this *PeekingIterator) next() int {
	// 若缓存为空则直接调用底层 next()，否则返回缓存并清空标记
	if !this.hasPeeked {
		return this.iter.next()
	}
	this.hasPeeked = false
	return this.peekedElement
}

func (this *PeekingIterator) peek() int {
	// peek() 在未缓存时触发底层 next() 填充缓存
	if !this.hasPeeked {
		this.peekedElement = this.iter.next()
		this.hasPeeked = true
	}
	return this.peekedElement
}