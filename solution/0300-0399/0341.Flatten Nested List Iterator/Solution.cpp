// clang-format off
// ============================================================================
// 341. 扁平化嵌套列表迭代器 - 方法一：构造期 DFS 扁平化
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
// clang-format on

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * class NestedInteger {
 *   public:
 *     // Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     bool isInteger() const;
 *
 *     // Return the single integer that this NestedInteger holds, if it holds a single integer
 *     // The result is undefined if this NestedInteger holds a nested list
 *     int getInteger() const;
 *
 *     // Return the nested list that this NestedInteger holds, if it holds a nested list
 *     // The result is undefined if this NestedInteger holds a single integer
 *     const vector<NestedInteger> &getList() const;
 * };
 */

class NestedIterator {
public:
    NestedIterator(vector<NestedInteger>& nestedList) {
        auto dfs = [&](this auto&& dfs, vector<NestedInteger>& ls) -> void {
            for (auto& x : ls) {
                // 叶子节点为整数，直接追加到扁平化数组 nums
                if (x.isInteger()) {
                    nums.push_back(x.getInteger());
                } else {
                    // 内部节点为嵌套列表，递归展开
                    dfs(x.getList());
                }
            }
        };
        dfs(nestedList);
    }

    int next() {
        // 下标前移并返回下一个整数
        return nums[++i];
    }

    bool hasNext() {
        // 检查是否还存在未迭代的元素
        return i + 1 < nums.size();
    }

private:
    vector<int> nums;
    int i = -1;
};

/**
 * Your NestedIterator object will be instantiated and called as such:
 * NestedIterator i(nestedList);
 * while (i.hasNext()) cout << i.next();
 */
