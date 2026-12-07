// clang-format off
// ============================================================================
// 364. 嵌套列表加权和 II - 方法一：一次 DFS 数学变换求和
//
// 【题目描述】
// 给你一个整数嵌套列表 nestedList ，每一个元素要么是一个整数，要么是一个列表（这个列表中的每个元素也同样是整数或列表）。
//
// 整数的 深度 取决于它位于多少个列表内部。例如，嵌套列表 [1,[2,2],[[3],2],1] 的每个整数的值都等于它的 深度 。令 maxDepth 是任意整数的 最大深度 。
//
// 整数的 权重 为 maxDepth - (整数的深度) + 1 。
//
// 将 nestedList 列表中每个整数先乘权重再求和，返回该加权和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nestedList = [[1,1],2,[1,1]]
// 输出：8
// 解释：4 个 1 在深度为 1 的位置， 一个 2 在深度为 2 的位置。
// 1*1 + 1*1 + 2*2 + 1*1 + 1*1 = 8
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nestedList = [1,[4,[6]]]
// 输出：17
// 解释：一个 1 在深度为 3 的位置， 一个 4 在深度为 2 的位置，一个 6 在深度为 1 的位置。
// 1*3 + 4*2 + 6*1 = 17
//
// 提示：
//
// - 1 <= nestedList.length <= 50
//
// - 嵌套列表中整数的值在范围 [-100, 100]
//
// - 任意整数的最大 深度 小于等于 50
//
// - 没有空列表
//
// 【算法思路】
// 设所有整数分别为 a_1, ..., a_n，对应深度为 d_1, ..., d_n，最大深度为 maxDepth。
// 题目要求的反序加权和为 sum(a_k * (maxDepth - d_k + 1))，展开整理可得：
//   sum(a_k * (maxDepth - d_k + 1)) = (maxDepth + 1) * sum(a_k) - sum(a_k * d_k)。
// 因此无需先求出 maxDepth 再二次遍历，只需一次 DFS 遍历整棵嵌套结构：
// 在进入任意节点（包括空列表或子列表）时先用当前深度 d 更新 maxDepth；若遇整数则累加 s += x 与 ws += x * d；
// 遍历结束后直接计算 (maxDepth + 1) * s - ws 即可。
//
// 【图示推演】
// 以 nestedList = [1, [4, [6]]] 为例：
//   dfs(1, d=1): maxDepth=1, s=1, ws=1*1=1
//   dfs([4,[6]], d=1) -> dfs(4, d=2): maxDepth=2, s=1+4=5, ws=1+4*2=9
//                     -> dfs([6], d=2) -> dfs(6, d=3): maxDepth=3, s=5+6=11, ws=9+6*3=27
//   最终结果 = (maxDepth + 1) * s - ws = (3 + 1) * 11 - 27 = 44 - 27 = 17。
//
// 【复杂度分析】
// 时间复杂度：O(N)，其中 N 为嵌套列表中的整数与列表节点总数；空间复杂度：O(D)，D 为最大嵌套深度（递归栈空间）。
// ============================================================================
// clang-format on

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * class NestedInteger {
 *   public:
 *     // Constructor initializes an empty nested list.
 *     NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     NestedInteger(int value);
 *
 *     // Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     bool isInteger() const;
 *
 *     // Return the single integer that this NestedInteger holds, if it holds a single integer
 *     // The result is undefined if this NestedInteger holds a nested list
 *     int getInteger() const;
 *
 *     // Set this NestedInteger to hold a single integer.
 *     void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     void add(const NestedInteger &ni);
 *
 *     // Return the nested list that this NestedInteger holds, if it holds a nested list
 *     // The result is undefined if this NestedInteger holds a single integer
 *     const vector<NestedInteger> &getList() const;
 * };
 */
class Solution {
public:
    int depthSumInverse(vector<NestedInteger>& nestedList) {
        int maxDepth = 0, ws = 0, s = 0;
        function<void(NestedInteger&, int)> dfs = [&](NestedInteger& x, int d) {
            // 无论当前元素是整数还是列表，先用深度 d 更新最大深度
            maxDepth = max(maxDepth, d);
            // 若为整数，同步累加元素和 s 与深度加权和 ws
            if (x.isInteger()) {
                ws += x.getInteger() * d;
                s += x.getInteger();
            } else {
                // 若为列表，则将深度加 1 后递归遍历其子元素
                for (auto& y : x.getList()) {
                    dfs(y, d + 1);
                }
            }
        };
        for (auto& x : nestedList) {
            dfs(x, 1);
        }
        // 利用恒等式 (maxDepth + 1) * s - ws 一次算出反序加权和
        return (maxDepth + 1) * s - ws;
    }
};