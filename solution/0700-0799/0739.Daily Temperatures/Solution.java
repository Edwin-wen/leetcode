// clang-format off
// ============================================================================
// 739. 每日温度 - 方法一：逆序单调栈
//
// 【算法思路】
// 求第 i 天之后第一个温度严格更高的天数，等价于求右侧第一个更大元素的位置。
// 从右向左逆序遍历数组，用单调栈 stk 维护右侧尚未被遮挡、温度从栈顶到栈底严格递增的日期下标。
// 处理第 i 天时，不断弹出栈顶温度 <= temperatures[i] 的下标；若此时栈仍非空，栈顶即为右侧首个更暖日，距离为 stk.top() - i；最后将 i 入栈。
//
// 【图示推演】
// temperatures = [73, 74, 75, 71, 69, 72, 76, 73] (下标 0..7)
// i=7 (73): stk=[]      -> ans[7]=0, stk=[7]
// i=6 (76): 73<=76 弹7  -> ans[6]=0, stk=[6]
// i=5 (72): 76>72       -> ans[5]=6-5=1, stk=[6,5]
// i=4 (69): 72>69       -> ans[4]=5-4=1, stk=[6,5,4]
// i=3 (71): 弹4, 72>71  -> ans[3]=5-3=2, stk=[6,5,3] ... 最终得 [1,1,4,2,1,1,0,0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，每个下标最多入栈和出栈各一次。
// ============================================================================
// clang-format on

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        Deque<Integer> stk = new ArrayDeque<>();
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            // 栈顶温度小于等于当前温度时出栈，它不可能成为更靠左日子的答案
            while (!stk.isEmpty() && temperatures[stk.peek()] <= temperatures[i]) {
                stk.pop();
            }
            // 栈顶即为右侧首个严格更高温下标，记录天数差
            if (!stk.isEmpty()) {
                ans[i] = stk.peek() - i;
            }
            // 将第 i 天下标压入单调栈
            stk.push(i);
        }
        return ans;
    }
}
