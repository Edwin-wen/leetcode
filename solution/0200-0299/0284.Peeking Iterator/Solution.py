# ============================================================================
# 284. 窥视迭代器 - 方法一：单元素预读缓存
#
# 【题目描述】
# 请你在设计一个迭代器，在集成现有迭代器拥有的 hasNext 和 next 操作的基础上，还额外支持 peek 操作。
#
# 实现 PeekingIterator 类：
#
# - PeekingIterator(Iterator<int> nums) 使用指定整数迭代器 nums 初始化迭代器。
#
# - int next() 返回数组中的下一个元素，并将指针移动到下个元素处。
#
# - bool hasNext() 如果数组中存在下一个元素，返回 true ；否则，返回 false 。
#
# - int peek() 返回数组中的下一个元素，但 不 移动指针。
#
# 注意：每种语言可能有不同的构造函数和迭代器 Iterator，但均支持 int next() 和 boolean hasNext() 函数。
#
# 示例 1：
#
# 输入：
# ["PeekingIterator", "next", "peek", "next", "next", "hasNext"]
# [[[1, 2, 3]], [], [], [], [], []]
# 输出：
# [null, 1, 2, 2, 3, false]
#
# 解释：
# PeekingIterator peekingIterator = new PeekingIterator([1, 2, 3]); // [1,2,3]
# peekingIterator.next(); // 返回 1 ，指针移动到下一个元素 [1,2,3]
# peekingIterator.peek(); // 返回 2 ，指针未发生移动 [1,2,3]
# peekingIterator.next(); // 返回 2 ，指针移动到下一个元素 [1,2,3]
# peekingIterator.next(); // 返回 3 ，指针移动到下一个元素 [1,2,3]
# peekingIterator.hasNext(); // 返回 False
#
# 提示：
#
# - 1 <= nums.length <= 1000
#
# - 1 <= nums[i] <= 1000
#
# - 对 next 和 peek 的调用均有效
#
# - next、hasNext 和 peek 最多调用 1000 次
#
# 进阶：你将如何拓展你的设计？使之变得通用化，从而适应所有的类型，而不只是整数型？
#
# 【算法思路】
# 底层迭代器只提供消耗元素的 next() 和判断结尾的 hasNext()，而 peek() 需要在不推进位置的前提下返回下一个元素。
# 在包装类中维护两个状态：布尔标记 hasPeeked 表示当前是否已缓存下一个元素，变量 peekedElement 保存该预读值。
# 调用 peek() 时，若尚未缓存则调用底层 next() 读出并置 hasPeeked = true 后返回；调用 next() 时，若已缓存则清空标记并返回缓存值，否则直接调用底层 next()；调用 hasNext() 时只需判断 hasPeeked 为真或底层仍有元素。
#
# 【图示推演】
# 示例：输入 [1, 2, 3], 初始 hasPeeked=false
# next()    -> 未缓存 -> 直接调底层 next() 返回 1 (底层游标至 2)
# peek()    -> 未缓存 -> 调底层 next() 得 2 -> 置 hasPeeked=true, peeked=2 -> 返回 2
# next()    -> 已缓存 -> 清除 hasPeeked=false -> 返回缓存 2
# hasNext() -> hasPeeked=false 且底层 hasNext()=true -> 返回 true
#
# 【复杂度分析】
# - 时间复杂度：peek()、next()、hasNext() 均为 O(1)。
# - 空间复杂度：O(1)，仅额外缓存一个元素和布尔状态。
# ============================================================================

# Below is the interface for Iterator, which is already defined for you.
#
# class Iterator:
#     def __init__(self, nums):
#         """
#         Initializes an iterator object to the beginning of a list.
#         :type nums: list[int]
#         """
#
#     def hasNext(self):
#         """
#         Returns true if the iteration has more elements.
#         :rtype: bool
#         """
#
#     def next(self):
#         """
#         Returns the next element in the iteration.
#         :rtype: int
#         """


class PeekingIterator:
    def __init__(self, iterator):
        """
        Initialize your data structure here.
        :type iterator: Iterator
        """
        self.iterator = iterator
        self.has_peeked = False
        self.peeked_element = None

    def peek(self):
        """
        Returns the next element in the iteration without advancing the iterator.
        :rtype: int
        """
        # 若未缓存预读元素，调用底层 next() 读出并记录状态
        if not self.has_peeked:
            self.peeked_element = self.iterator.next()
            self.has_peeked = True
        return self.peeked_element

    def next(self):
        """
        :rtype: int
        """
        # 无缓存直接调用底层 next()；有缓存则返回后重置缓存状态
        if not self.has_peeked:
            return self.iterator.next()
        result = self.peeked_element
        self.has_peeked = False
        self.peeked_element = None
        return result

    def hasNext(self):
        """
        :rtype: bool
        """
        # 缓存尚存或底层迭代器未结束均表明还有下一个元素
        return self.has_peeked or self.iterator.hasNext()


# Your PeekingIterator object will be instantiated and called as such:
# iter = PeekingIterator(Iterator(nums))
# while iter.hasNext():
#     val = iter.peek()   # Get the next element but not advance the iterator.
#     iter.next()         # Should return the same value as [val].
