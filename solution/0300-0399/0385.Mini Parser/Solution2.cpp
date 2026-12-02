// clang-format off
// ============================================================================
// 385. 迷你语法分析器 - 方法二：显式栈（单遍线性扫描）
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
        if (s[0] != '[') {
            return NestedInteger(stoi(s));
        }
        stack<NestedInteger> stk;
        int x = 0;
        bool neg = false;
        for (int i = 0; i < s.size(); ++i) {
            if (s[i] == '-') {
                neg = true;
            } else if (isdigit(s[i])) {
                x = x * 10 + s[i] - '0';
            // 遇到左括号开启新的一层列表并压入栈顶
            } else if (s[i] == '[') {
                stk.push(NestedInteger());
            } else if (s[i] == ',' || s[i] == ']') {
                // 仅当前一字符是数字时才向栈顶列表提交刚解析完的整数（兼容空列表 [] 与连续 ]]）
                if (isdigit(s[i - 1])) {
                    if (neg) {
                        x = -x;
                    }
                    stk.top().add(NestedInteger(x));
                }
                x = 0;
                neg = false;
                // 闭合内层列表后若栈内还有外层列表，弹出并挂入父列表
                if (s[i] == ']' && stk.size() > 1) {
                    auto t = stk.top();
                    stk.pop();
                    stk.top().add(t);
                }
            }
        }
        return stk.top();
    }
};