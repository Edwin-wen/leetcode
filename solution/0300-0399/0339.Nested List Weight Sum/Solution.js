// ============================================================================
// 339. 嵌套列表加权和 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// 嵌套列表天然构成一棵多叉树结构，每个整数节点对总和的贡献等于「整数值 × 当前嵌套深度」，顶层深度为 1。
// 定义递归函数 dfs(nestedList, depth)：遍历列表中的每一项 item，若 item.isInteger() 为真则累加 item.getInteger() * depth；否则递归调用 dfs(item.getList(), depth + 1) 并累加子列表结果。
//
// 【图示推演】
// 以 nestedList = [1, [4, [6]]] 为例：
//   depth=1: 遇整数 1 -> 贡献 1*1 = 1; 遇列表 [4, [6]] -> 进入 depth=2
//     depth=2: 遇整数 4 -> 贡献 4*2 = 8; 遇列表 [6] -> 进入 depth=3
//       depth=3: 遇整数 6 -> 贡献 6*3 = 18
//   总加权和 = 1 + 8 + 18 = 27
//
// 【复杂度分析】
// 时间复杂度：O(N)，其中 N 为嵌套列表中元素（整数与子列表）的总数，每个元素访问一次。
// 空间复杂度：O(D)，其中 D 为最大嵌套深度，即递归调用栈深度。
// ============================================================================

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * function NestedInteger() {
 *
 *     Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     @return {boolean}
 *     this.isInteger = function() {
 *         ...
 *     };
 *
 *     Return the single integer that this NestedInteger holds, if it holds a single integer
 *     Return null if this NestedInteger holds a nested list
 *     @return {integer}
 *     this.getInteger = function() {
 *         ...
 *     };
 *
 *     Set this NestedInteger to hold a single integer equal to value.
 *     @return {void}
 *     this.setInteger = function(value) {
 *         ...
 *     };
 *
 *     Set this NestedInteger to hold a nested list and adds a nested integer elem to it.
 *     @return {void}
 *     this.add = function(elem) {
 *         ...
 *     };
 *
 *     Return the nested list that this NestedInteger holds, if it holds a nested list
 *     Return null if this NestedInteger holds a single integer
 *     @return {NestedInteger[]}
 *     this.getList = function() {
 *         ...
 *     };
 * };
 */
/**
 * @param {NestedInteger[]} nestedList
 * @return {number}
 */
var depthSum = function (nestedList) {
    const dfs = (nestedList, depth) => {
        let depthSum = 0;
        for (const item of nestedList) {
            // 遇到整数节点直接乘以当前深度 depth
            if (item.isInteger()) {
                depthSum += item.getInteger() * depth;
            } else {
                // 遇到子列表节点时深度加 1 递归统计
                depthSum += dfs(item.getList(), depth + 1);
            }
        }
        return depthSum;
    };
    // 从顶层深度 1 启动 DFS 遍历
    return dfs(nestedList, 1);
};
