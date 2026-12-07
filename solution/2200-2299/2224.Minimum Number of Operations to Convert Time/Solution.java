// clang-format off
// ============================================================================
// 2224. 转化时间需要的最少操作数 - 方法一：贪心
// 【题目描述】
// 给你两个字符串 current 和 correct ，表示两个 24 小时制时间 。
//
// 24 小时制时间 按 "HH:MM" 进行格式化，其中 HH 在 00 和 23 之间，而 MM 在 00 和 59 之间。最早的 24 小时制时间为 00:00 ，最晚的是 23:59 。
//
// 在一步操作中，你可以将 current 这个时间增加 1、5、15 或 60 分钟。你可以执行这一操作 任意 次数。
//
// 返回将 current 转化为 correct 需要的 最少操作数 。
//
// 示例 1：
//
// 输入：current = "02:30", correct = "04:35"
// 输出：3
// 解释：
// 可以按下述 3 步操作将 current 转换为 correct ：
// - 为 current 加 60 分钟，current 变为 "03:30" 。
// - 为 current 加 60 分钟，current 变为 "04:30" 。
// - 为 current 加 5 分钟，current 变为 "04:35" 。
// 可以证明，无法用少于 3 步操作将 current 转化为 correct 。
//
// 示例 2：
//
// 输入：current = "11:00", correct = "11:01"
// 输出：1
// 解释：只需要为 current 加一分钟，所以最小操作数是 1 。
//
// 提示：
//
// - current 和 correct 都符合 "HH:MM" 格式
//
// - current <= correct
//
// 【算法思路】
// 将两个 「HH:MM」 格式的时间分别转换为从 00:00 起算的总分钟数，求出非负差值 d = b - a。
// 由于可选增量 60、15、5、1 构成整除链（60=4*15, 15=3*5, 5=5*1），大面额总能无损替代多个小面额。
// 因此按从大到小的顺序依次贪心取商累加操作数，并对余数继续处理即可得到最少操作次数。
// 【图示推演】
// 以 current = 「02:30」, correct = 「04:35」 为例：
// a = 2*60 + 30 = 150, b = 4*60 + 35 = 275 -> d = 125
// 增量 60: ans += 125 / 60 = 2, d = 125 % 60 = 5
// 增量 15: ans += 5 / 15 = 0, d = 5
// 增量 5:  ans += 5 / 5 = 1, d = 0 -> 最终 ans = 3。
// 【复杂度分析】
// 时间复杂度：O(1)，仅执行固定次数的算术运算。
// 空间复杂度：O(1)，仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int convertTime(String current, String correct) {
        // 将 current 与 correct 解析为从零点起算的总分钟数
        int a = Integer.parseInt(current.substring(0, 2)) * 60
            + Integer.parseInt(current.substring(3));
        int b = Integer.parseInt(correct.substring(0, 2)) * 60
            + Integer.parseInt(correct.substring(3));
        int ans = 0, d = b - a;
        for (int i : Arrays.asList(60, 15, 5, 1)) {
            // 按 60、15、5、1 从大到小贪心累加操作次数
            ans += d / i;
            // 更新剩余分钟差
            d %= i;
        }
        return ans;
    }
}