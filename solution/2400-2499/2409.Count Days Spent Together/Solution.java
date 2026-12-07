// clang-format off
// ============================================================================
// 2409. 统计共同度过的日子数 - 方法一：日期前缀和 + 区间求交
// 【题目描述】
// Alice 和 Bob 计划分别去罗马开会。
//
// 给你四个字符串 arriveAlice ，leaveAlice ，arriveBob 和 leaveBob 。Alice 会在日期 arriveAlice 到 leaveAlice 之间在城市里（日期为闭区间），而 Bob 在日期 arriveBob 到 leaveBob 之间在城市里（日期为闭区间）。每个字符串都包含 5 个字符，格式为 "MM-DD" ，对应着一个日期的月和日。
//
// 请你返回 Alice和 Bob 同时在罗马的天数。
//
// 你可以假设所有日期都在 同一个 自然年，而且 不是 闰年。每个月份的天数分别为：[31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31] 。
//
// 示例 1：
//
// 输入：arriveAlice = "08-15", leaveAlice = "08-18", arriveBob = "08-16", leaveBob = "08-19"
// 输出：3
// 解释：Alice 从 8 月 15 号到 8 月 18 号在罗马。Bob 从 8 月 16 号到 8 月 19 号在罗马，他们同时在罗马的日期为 8 月 16、17 和 18 号。所以答案为 3 。
//
// 示例 2：
//
// 输入：arriveAlice = "10-01", leaveAlice = "10-31", arriveBob = "11-01", leaveBob = "12-31"
// 输出：0
// 解释：Alice 和 Bob 没有同时在罗马的日子，所以我们返回 0 。
//
// 提示：
//
// - 所有日期的格式均为 "MM-DD" 。
//
// - Alice 和 Bob 的到达日期都 早于或等于 他们的离开日期。
//
// - 题目测试用例所给出的日期均为 非闰年 的有效日期。
//
// 【算法思路】
// 「MM-DD」格式的字典序与日历先后顺序完全一致，因此两段闭区间的交集左端点为 max(arriveAlice, arriveBob)，右端点为 min(leaveAlice, leaveBob)。
// 预计算非闰年各月天数的前缀和数组 f，将交集两端点分别换算为一年中的第 d1 天与第 d2 天，闭区间交集长度即为 max(d2 - d1 + 1, 0)。
// 【图示推演】
// 以 Alice=[08-15, 08-18], Bob=[08-16, 08-19] 为例：
//   交集起点 start = max(08-15, 08-16) = 08-16 -> d1 = f[7] + 16 = 212 + 16 = 228
//   交集终点 end   = min(08-18, 08-19) = 08-18 -> d2 = f[7] + 18 = 212 + 18 = 230
//   共同天数 = max(230 - 228 + 1, 0) = 3
// 【复杂度分析】
// 时间复杂度：O(1)，仅涉及常数次字符串比较与算术运算。
// 空间复杂度：O(1)，月份前缀和数组长度为常数 12。
// ============================================================================
// clang-format on

class Solution {
    static final int[] f = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};

    public int countDaysTogether(
        String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        // 比较字符串字典序求两段日期的交集起止点
        String start = arriveAlice.compareTo(arriveBob) > 0 ? arriveAlice : arriveBob;
        String end = leaveAlice.compareTo(leaveBob) < 0 ? leaveAlice : leaveBob;
        int d1
            = f[Integer.parseInt(start.substring(0, 2)) - 1] + Integer.parseInt(start.substring(3));
        int d2 = f[Integer.parseInt(end.substring(0, 2)) - 1] + Integer.parseInt(end.substring(3));
        // 利用前缀和换算年内天数，返回闭区间交集长度
        return Math.max(d2 - d1 + 1, 0);
    }
}