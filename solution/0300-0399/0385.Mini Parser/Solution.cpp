// clang-format off
// ============================================================================
// 385. 迷你语法分析器 - 方法一：递归下降解析
//
// 【题目描述】
// 给定一个字符串 s 表示一个整数嵌套列表，实现一个解析它的语法分析器并返回解析的结果 NestedInteger 。
//
// 列表中的每个元素只可能是整数或整数嵌套列表
//
// 示例 1：
//
// 输入：s = "324",
// 输出：324
// 解释：你应该返回一个 NestedInteger 对象，其中只包含整数值 324。
//
// 示例 2：
//
// 输入：s = "[123,[456,[789]]]",
// 输出：[123,[456,[789]]]
// 解释：返回一个 NestedInteger 对象包含一个有两个元素的嵌套列表：
// 1. 一个 integer 包含值 123
// 2. 一个包含两个元素的嵌套列表：
// i. 一个 integer 包含值 456
// ii. 一个包含一个元素的嵌套列表
// a. 一个 integer 包含值 789
//
// 提示：
//
// - 1 <= s.length <= 5 * 10^4
//
// - s 由数字、方括号 "[]"、负号 '-' 、逗号 ','组成
//
// - 用例保证 s 是可解析的 NestedInteger
//
// - 输入中的所有值的范围是 [-10^6, 10^6]
//
// 【算法思路】
// 根据输入字符串 s 的语法结构进行递归下降解析：
// 1）若 s 为空串或 「[]」，直接返回空的 NestedInteger 列表对象；
// 2）若 s 不以 '[' 开头，说明当前片段是一个纯整数，直接解析并返回单整数 NestedInteger；
// 3）否则 s 形如 [elem_1, elem_2, ...]：去掉外层左右括号（从 i = 1 开始扫描），用 depth 维护当前嵌套括号深度，用 j 记录当前顶层元素的起始下标。
//    遇到 '[' 时 depth 加 1，遇到 ']' 时 depth 减 1（注意最外层的结尾 ']' 使 depth 回到 0 之前或在 depth == 0 且 i == len - 1 时触发切分）；
//    当 depth == 0 且遇到逗号 ',' 或字符串末尾右括号时，截取 s[j:i] 递归解析并 add 到结果列表，随后更新 j = i + 1。
//
// 【图示推演】
// 示例 s = 「[123,[456,[789]]]」：
//   外层从 j=1 开始：
//     i=4 (','), depth==0 -> 递归解析 「123」 得整数 123 并 add
//     j=5, i=6..15 经过内层 '[' 与 ']'，depth 升至 2 后逐级降回 0
//     i=16 (最外层 ']'), depth==0 -> 递归解析 「[456,[789]]」 并 add。
//
// 【复杂度分析】
// 时间复杂度：最坏 O(n^2)（嵌套极深时每层扫描与切片累计）；空间复杂度：O(n)，递归栈与子串空间。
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
    NestedInteger deserialize(string s) {
        if (s == "" || s == "[]") {
            return NestedInteger();
        }
        // 首字符非 '[' 说明是单个整数，直接转为整数节点返回
        if (s[0] != '[') {
            return NestedInteger(stoi(s));
        }
        NestedInteger ans;
        int depth = 0;
        for (int i = 1, j = 1; i < s.size(); ++i) {
            // 仅在顶层括号深度 depth == 0 的逗号或最末 ']' 处切分当前子元素
            if (depth == 0 && (s[i] == ',' || i == s.size() - 1)) {
                ans.add(deserialize(s.substr(j, i - j)));
                j = i + 1;
            // 维护嵌套方括号深度，防止误切内层列表的逗号
            } else if (s[i] == '[') {
                ++depth;
            } else if (s[i] == ']') {
                --depth;
            }
        }
        return ans;
    }
};