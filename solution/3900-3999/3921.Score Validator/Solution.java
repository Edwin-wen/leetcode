// clang-format off
// ============================================================================
// 3921. 分数验证器 - 方法一：模拟
// 【算法思路】
// 按顺序遍历事件数组 events，维护总得分 score 与计数器 counter。
// 遇到数字字符串则解析并累加到 score；遇到 「W」 则 counter 加 1，一旦达到 10 立即终止遍历；其余事件（「WD」 或 「NB」）均使 score 加 1。
// 【图示推演】
// 以 events = [「1」, 「4」, 「W」, 「6」, 「WD」] 为例：
// 「1」 -> score=1, counter=0
// 「4」 -> score=5, counter=0
// 「W」 -> score=5, counter=1 (< 10 继续)
// 「6」 -> score=11, counter=1；「WD」 -> score=12, counter=1 -> 返回 [12, 1]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 events 数组长度，每个事件最多处理一次。
// 空间复杂度：O(1)，仅使用常数个状态变量。
// ============================================================================
// clang-format on

class Solution {
    public int[] scoreValidator(String[] events) {
        int score = 0;
        int counter = 0;
        for (String event : events) {
            // 数字事件直接解析并累加到总得分
            if (event.matches("\\d+")) {
                score += Integer.parseInt(event);
            } else if (event.equals("W")) {
                // 「W」 事件使计数器加 1，达到 10 立即停止处理
                if (++counter == 10) {
                    break;
                }
            } else {
                // 「WD」 和 「NB」 事件均使总得分加 1
                score++;
            }
        }
        return new int[] {score, counter};
    }
}
