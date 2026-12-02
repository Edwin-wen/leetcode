// ============================================================================
// 385. 迷你语法分析器 - 方法一：递归下降解析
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

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * class NestedInteger {
 *     If value is provided, then it holds a single integer
 *     Otherwise it holds an empty nested list
 *     constructor(value?: number) {
 *         ...
 *     };
 *
 *     Return true if this NestedInteger holds a single integer, rather than a nested list.
 *     isInteger(): boolean {
 *         ...
 *     };
 *
 *     Return the single integer that this NestedInteger holds, if it holds a single integer
 *     Return null if this NestedInteger holds a nested list
 *     getInteger(): number | null {
 *         ...
 *     };
 *
 *     Set this NestedInteger to hold a single integer equal to value.
 *     setInteger(value: number) {
 *         ...
 *     };
 *
 *     Set this NestedInteger to hold a nested list and adds a nested integer elem to it.
 *     add(elem: NestedInteger) {
 *         ...
 *     };
 *
 *     Return the nested list that this NestedInteger holds,
 *     or an empty list if this NestedInteger holds a single integer
 *     getList(): NestedInteger[] {
 *         ...
 *     };
 * };
 */

function deserialize(s: string): NestedInteger {
    if (s === '' || s === '[]') {
        return new NestedInteger();
    }
    // 纯整数片段直接转换为 NestedInteger 返回
    if (s[0] !== '[') {
        return new NestedInteger(+s);
    }
    const ans: NestedInteger = new NestedInteger();
    let depth = 0;
    for (let i = 1, j = 1; i < s.length; ++i) {
        // 在最外层深度 depth === 0 的逗号或结尾处截取子串递归添加
        if (depth === 0 && (s[i] === ',' || i === s.length - 1)) {
            ans.add(deserialize(s.slice(j, i)));
            j = i + 1;
        // 随左右方括号实时更新嵌套深度
        } else if (s[i] === '[') {
            ++depth;
        } else if (s[i] === ']') {
            --depth;
        }
    }
    return ans;
}
