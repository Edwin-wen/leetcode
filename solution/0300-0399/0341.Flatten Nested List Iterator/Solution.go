// ============================================================================
// 341. 扁平化嵌套列表迭代器 - 方法一：构造期 DFS 扁平化
//
// 【题目描述】
// 给你一个嵌套的整数列表 nestedList 。每个元素要么是一个整数，要么是一个列表；该列表的元素也可能是整数或者是其他列表。请你实现一个迭代器将其扁平化，使之能够遍历这个列表中的所有整数。
//
// 实现扁平迭代器类 NestedIterator ：
//
// - NestedIterator(List<NestedInteger> nestedList) 用嵌套列表 nestedList 初始化迭代器。
//
// - int next() 返回嵌套列表的下一个整数。
//
// - boolean hasNext() 如果仍然存在待迭代的整数，返回 true ；否则，返回 false 。
//
// 你的代码将会用下述伪代码检测：
//
// initialize iterator with nestedList
// res = []
// while iterator.hasNext()
// append iterator.next() to the end of res
// return res
//
// 如果 res 与预期的扁平化列表匹配，那么你的代码将会被判为正确。
//
// 示例 1：
//
// 输入：nestedList = [[1,1],2,[1,1]]
// 输出：[1,1,2,1,1]
// 解释：通过重复调用 next 直到 hasNext 返回 false，next 返回的元素的顺序应该是: [1,1,2,1,1]。
//
// 示例 2：
//
// 输入：nestedList = [1,[4,[6]]]
// 输出：[1,4,6]
// 解释：通过重复调用 next 直到 hasNext 返回 false，next 返回的元素的顺序应该是: [1,4,6]。
//
// 提示：
//
// - 1 <= nestedList.length <= 500
//
// - 嵌套列表中的整数值在范围 [-10^6, 10^6] 内
//
// 【算法思路】
// 嵌套列表 NestedInteger 可视为一棵多叉树：整数节点对应叶子，子列表节点对应内部节点。
// 在迭代器构造函数中直接执行一次深度优先搜索（DFS），按从左到右的顺序收集所有整数叶子节点存入数组 nums，并维护游标 i。
// 此后每次调用 hasNext() 和 next() 只需在 O(1) 时间内移动并判断数组下标即可。
//
// 【图示推演】
// 以 nestedList = [1, [4, [6]]] 为例：
//   树形结构: 根 -> [1, 列表A]
//                    列表A -> [4, 列表B]
//                               列表B -> [6]
//   构造期 DFS 收集叶子序列: nums = [1, 4, 6], 游标 i = -1
//   依次 next() 返回: 1 -> 4 -> 6, 随后 hasNext() 返回 false
//
// 【复杂度分析】
// 时间复杂度：构造耗时 O(N)，其中 N 为嵌套列表元素总个数；每次 next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(N)，用于保存扁平化后的整数列表及递归栈。
// ============================================================================

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * type NestedInteger struct {
 * }
 *
 * // Return true if this NestedInteger holds a single integer, rather than a nested list.
 * func (this NestedInteger) IsInteger() bool {}
 *
 * // Return the single integer that this NestedInteger holds, if it holds a single integer
 * // The result is undefined if this NestedInteger holds a nested list
 * // So before calling this method, you should have a check
 * func (this NestedInteger) GetInteger() int {}
 *
 * // Set this NestedInteger to hold a single integer.
 * func (n *NestedInteger) SetInteger(value int) {}
 *
 * // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 * func (this *NestedInteger) Add(elem NestedInteger) {}
 *
 * // Return the nested list that this NestedInteger holds, if it holds a nested list
 * // The list length is zero if this NestedInteger holds a single integer
 * // You can access NestedInteger's List element directly if you want to modify it
 * func (this NestedInteger) GetList() []*NestedInteger {}
 */

type NestedIterator struct {
	nums []int
	i    int
}

func Constructor(nestedList []*NestedInteger) *NestedIterator {
	var dfs func([]*NestedInteger)
	nums := []int{}
	i := -1
	dfs = func(ls []*NestedInteger) {
		for _, x := range ls {
			// 遇到单个整数时写入切片 nums
			if x.IsInteger() {
				nums = append(nums, x.GetInteger())
			} else {
				// 遇到子列表时递归遍历展开
				dfs(x.GetList())
			}
		}
	}
	dfs(nestedList)
	return &NestedIterator{nums, i}
}

func (this *NestedIterator) Next() int {
	// 游标递增并返回当前元素
	this.i++
	return this.nums[this.i]
}

func (this *NestedIterator) HasNext() bool {
	// 判断下一位置是否仍在切片范围内
	return this.i+1 < len(this.nums)
}