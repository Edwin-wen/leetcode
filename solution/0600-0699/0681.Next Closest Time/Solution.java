// clang-format off
// ============================================================================
// 681. 最近时刻 - 方法一：字符集去重 + DFS 全排列枚举
//
// 【题目描述】
// 给定一个形如 "HH:MM" 表示的时刻 time ，利用当前出现过的数字构造下一个距离当前时间最近的时刻。每个出现数字都可以被无限次使用。
//
// 你可以认为给定的字符串一定是合法的。例如， "01:34" 和 "12:09" 是合法的，“1:34” 和 “12:9” 是不合法的。
//
// 示例 1:
//
// 输入: "19:34"
// 输出: "19:39"
// 解释: 利用数字 1, 9, 3, 4 构造出来的最近时刻是 19:39，是 5 分钟之后。
// 结果不是 19:33 因为这个时刻是 23 小时 59 分钟之后。
//
// 示例 2:
//
// 输入: "23:59"
// 输出: "22:22"
// 解释: 利用数字 2, 3, 5, 9 构造出来的最近时刻是 22:22。
// 答案一定是第二天的某一时刻，所以选择可构造的最小时刻。
//
// 提示：
//
// - time.length == 5
//
// - time 为有效时间，格式为 "HH:MM".
//
// - 0 <= HH < 24
//
// - 0 <= MM < 60
//
// 【算法思路】
// 提取给定时刻 「HH:MM」 中出现过的所有数字字符去重存入集合 s（最多 4 个不同数字），同时将其转换为当日从 00:00 起的分钟数 t = HH * 60 + MM。
// 由于合法时刻只有 4 位数字，所有可重复选用的组合至多有 |s|^4 <= 4^4 = 256 种。通过 DFS 构造长度为 4 的数字串 curr，校验其小时在 [0, 23]、分钟在 [0, 59] 内；将其换算为当日分钟数 p：
// - 若 p > t 且时间差 p - t 小于当前最小差 d，则更新最佳当日后续时刻 ans 与最短间隔 d；
// - 若 DFS 结束后 ans 仍为空，说明当天之后不存在任何更大的合法组合（例如 「23:59」），最近的时刻一定在次日，且就是用集合中最小数字重复四次构成的 「mi mi : mi mi」。
//
// 【图示推演】
// 示例：time = 「19:34」 -> t = 19*60 + 34 = 1174, s = {'1', '3', '4', '9'}
// DFS 枚举所有 4 位合法时刻，计算与 1174 的正向差值：
//   「19:39」 -> p = 1179, p - t = 5 (最小正差)
//   「19:41」 -> p = 1181, p - t = 7 ...
// 最终返回 「19:39」
//
// 【复杂度分析】
// - 时间复杂度：O(1)，集合大小不超过 4，DFS 最多搜索 4^4 = 256 个状态。
// - 空间复杂度：O(1)，集合大小与递归栈深度均不超过 4。
// ============================================================================
// clang-format on

class Solution {
    private int t;
    private int d;
    private String ans;
    private Set<Character> s;

    public String nextClosestTime(String time) {
        // 将原时刻换算为当日经过的总分钟数 t，并收集去重数字与最小数字 mi
        t = Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3));
        d = Integer.MAX_VALUE;
        s = new HashSet<>();
        char mi = 'z';
        for (char c : time.toCharArray()) {
            if (c != ':') {
                s.add(c);
                if (c < mi) {
                    mi = c;
                }
            }
        }
        ans = null;
        dfs("");
        // 若当日后续无更大合法时刻，次日最早时刻必为最小数字重复 4 次
        if (ans == null) {
            ans = "" + mi + mi + ":" + mi + mi;
        }
        return ans;
    }

    // DFS 枚举所有 4 位数字组合，过滤合法时分并寻找大于 t 的最小分钟差
    private void dfs(String curr) {
        if (curr.length() == 4) {
            if (!check(curr)) {
                return;
            }
            int p
                = Integer.parseInt(curr.substring(0, 2)) * 60 + Integer.parseInt(curr.substring(2));
            if (p > t && p - t < d) {
                d = p - t;
                ans = curr.substring(0, 2) + ":" + curr.substring(2);
            }
            return;
        }
        for (char c : s) {
            dfs(curr + c);
        }
    }

    // 校验四位数字串对应的小时 [0, 23] 与分钟 [0, 59] 是否有效
    private boolean check(String t) {
        int h = Integer.parseInt(t.substring(0, 2));
        int m = Integer.parseInt(t.substring(2));
        return 0 <= h && h < 24 && 0 <= m && m < 60;
    }
}