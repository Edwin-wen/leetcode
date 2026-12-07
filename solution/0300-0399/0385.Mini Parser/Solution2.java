// clang-format off
// ============================================================================
// 385. 迷你语法分析器 - 方法二：显式栈（单遍线性扫描）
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
// 若输入不以 '[' 开头，说明整体是一个整数，直接转化返回。
// 否则使用显式栈 stk 维护当前正在构建的各层 NestedInteger 列表，并用 x 和 neg 累积当前数字及正负号：
//   - 遇到 '-'：标记 neg = true；
//   - 遇到数字：累加 x = x * 10 + digit；
//   - 遇到 '['：新建一个空列表 NestedInteger 压入栈顶；
//   - 遇到 ',' 或 ']'：若前一个字符是数字，则将带符号的整数 x 加入当前栈顶列表；重置 x = 0, neg = false。
//     若当前字符是 ']' 且栈深度 > 1，说明当前子列表构建完毕，将其出栈并挂载到外层栈顶列表中。
// 扫描结束时栈中仅剩最外层列表，返回栈顶即可。
//
// 【图示推演】
// 示例 s = 「[123,[456]]」：
//   '['     -> stk: [ListA]
//   「123」 -> x=123
//   ','     -> 前一位为数字，ListA.add(123), x=0
//   '['     -> stk: [ListA, ListB]
//   「456」 -> x=456
//   ']'     -> ListB.add(456); 栈深>1，弹出 ListB 挂入 ListA -> stk: [ListA]
//   ']'     -> 栈深==1 不弹，最终返回 ListA。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串仅扫描一遍；空间复杂度：O(n)，显式栈最大深度不超过嵌套层数。
// ============================================================================
// clang-format on

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     // Constructor initializes an empty nested list.
 *     public NestedInteger();
 *
 *     // Constructor initializes a single integer.
 *     public NestedInteger(int value);
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // Set this NestedInteger to hold a single integer.
 *     public void setInteger(int value);
 *
 *     // Set this NestedInteger to hold a nested list and adds a nested integer to it.
 *     public void add(NestedInteger ni);
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
class Solution {
    public NestedInteger deserialize(String s) {
        if (s.charAt(0) != '[') {
            return new NestedInteger(Integer.parseInt(s));
        }
        Deque<NestedInteger> stk = new ArrayDeque<>();
        int x = 0;
        boolean neg = false;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '-') {
                neg = true;
            } else if (Character.isDigit(c)) {
                x = x * 10 + c - '0';
            // 左括号表示进入新嵌套列表，新建 NestedInteger 入栈
            } else if (c == '[') {
                stk.push(new NestedInteger());
            } else if (c == ',' || c == ']') {
                // 检查前驱字符为数字再添加整数，防止 '[]' 或 '],' 产生多余的 0
                if (Character.isDigit(s.charAt(i - 1))) {
                    if (neg) {
                        x = -x;
                    }
                    stk.peek().add(new NestedInteger(x));
                }
                x = 0;
                neg = false;
                // 内层右括号闭合时弹出栈顶子列表并挂载到外层列表中
                if (c == ']' && stk.size() > 1) {
                    NestedInteger t = stk.pop();
                    stk.peek().add(t);
                }
            }
        }
        return stk.peek();
    }
}