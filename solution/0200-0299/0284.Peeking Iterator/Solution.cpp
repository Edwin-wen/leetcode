// clang-format off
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
// ============================================================================
// clang-format on

/*
 * Below is the interface for Iterator, which is already defined for you.
 * **DO NOT** modify the interface for Iterator.
 *
 *  class Iterator {
 *		struct Data;
 * 		Data* data;
 *  public:
 *		Iterator(const vector<int>& nums);
 * 		Iterator(const Iterator& iter);
 *
 * 		// Returns the next element in the iteration.
 *		int next();
 *
 *		// Returns true if the iteration has more elements.
 *		bool hasNext() const;
 *	};
 */

class PeekingIterator : public Iterator {
public:
    PeekingIterator(const vector<int>& nums)
        : Iterator(nums) {
        // Initialize any member here.
        // **DO NOT** save a copy of nums and manipulate it directly.
        // You should only use the Iterator interface methods.
        hasPeeked = false;
    }

    // Returns the next element in the iteration without advancing the iterator.
    int peek() {
        // 尚未预读时先从底层迭代器取出下一元素并标记已缓存
        if (!hasPeeked) {
            peekedElement = Iterator::next();
            hasPeeked = true;
        }
        return peekedElement;
    }

    // hasNext() and next() should behave the same as in the Iterator interface.
    // Override them if needed.
    int next() {
        // 若没有缓存则直接委托给底层 next()；否则消费缓存并复位标记
        if (!hasPeeked) return Iterator::next();
        hasPeeked = false;
        return peekedElement;
    }

    bool hasNext() const {
        // 缓存中有元素或底层迭代器未结束时均返回 true
        return hasPeeked || Iterator::hasNext();
    }

private:
    bool hasPeeked;
    int peekedElement;
};