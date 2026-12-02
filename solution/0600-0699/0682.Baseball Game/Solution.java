// clang-format off
// ============================================================================
// 682. 棒球比赛 - 方法一：栈模拟回合得分
//
// 【算法思路】
// 操作规则中「+」依赖前两次有效得分、「D」依赖前一次有效得分、「C」需要撤销前一次有效得分，具有典型的后进先出特性，因此使用栈 stk 依次维护当前所有有效回合的得分。
// 顺序遍历操作列表 operations：
// - 遇到 「+」：取栈顶两个元素之和压入栈；
// - 遇到 「D」：取栈顶元素的 2 倍压入栈；
// - 遇到 「C」：弹出栈顶元素使上一次得分失效；
// - 遇到整数字符串：将其解析为整数直接压栈。
// 遍历结束后，累加栈中保留的所有有效得分即为总分。
//
// 【图示推演】
// 示例：ops = [「5」, 「2」, 「C」, 「D」, 「+」]
// 「5」 -> stk = [5]      | 「2」 -> stk = [5, 2]
// 「C」 -> stk = [5]      | 「D」 -> stk = [5, 10]
// 「+」 -> stk = [5, 10, 15] -> 栈内求和 5 + 10 + 15 = 30
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为操作列表长度，每次操作与最终求和均耗时 O(n)。
// - 空间复杂度：O(n)，栈中最多同时保留 n 个回合的得分。
// ============================================================================
// clang-format on

class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stk = new ArrayDeque<>();
        for (String op : operations) {
            if ("+".equals(op)) {
                // 弹出栈顶与偷看次栈顶求和，恢复原栈顶后再压入新得分
                int a = stk.pop();
                int b = stk.peek();
                stk.push(a);
                stk.push(a + b);
            } else if ("D".equals(op)) {
                // 将前一次得分乘 2 后入栈；遇到「C」则直接弹栈撤销
                stk.push(stk.peek() << 1);
            } else if ("C".equals(op)) {
                stk.pop();
            } else {
                stk.push(Integer.valueOf(op));
            }
        }
        // 对栈内所有剩余有效分数求和
        return stk.stream().mapToInt(Integer::intValue).sum();
    }
}