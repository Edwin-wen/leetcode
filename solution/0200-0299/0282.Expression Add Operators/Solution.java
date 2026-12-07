// clang-format off
// ============================================================================
// 282. 给表达式添加运算符 - 方法一：DFS 回溯与乘法优先级回退
//
// 【题目描述】
// 给定一个仅包含数字 0-9 的字符串 num 和一个目标值整数 target ，在 num 的数字之间添加 二元 运算符（不是一元）+、- 或 * ，返回 所有 能够得到 target 的表达式。
//
// 注意，返回表达式中的操作数 不应该 包含前导零。
//
// 注意，一个数字可以包含多个数位。
//
// 示例 1:
//
// 输入: num = "123", target = 6
// 输出: ["1+2+3", "1*2*3"]
// 解释: “1*2*3” 和 “1+2+3” 的值都是6。
//
// 示例 2:
//
// 输入: num = "232", target = 8
// 输出: ["2*3+2", "2+3*2"]
// 解释: “2*3+2” 和 “2+3*2” 的值都是8。
//
// 示例 3:
//
// 输入: num = "3456237490", target = 9191
// 输出: []
// 解释: 表达式 “3456237490” 无法得到 9191 。
//
// 提示：
//
// - 1 <= num.length <= 10
//
// - num 仅含数字
//
// - -2^31 <= target <= 2^31 - 1
//
// 【算法思路】
// 在字符串 num 的数字之间枚举切分位置以组成多位操作数，并在间隙插入 +、-、* 三种二元运算符。若切分出的操作数长度大于 1 且以 0 开头，则因存在前导零而非法，需立即剪枝退出。
// 由于乘法优先级高于加减法，在 DFS 状态中额外记录「上一项带符号的值 prev」与「当前表达式累计值 curr」：选择加减时直接更新 curr；选择乘法时先从 curr 中减去 prev（撤销上一加减项），再加上 prev * next，同时更新 prev 为 prev * next。
//
// 【图示推演】
// 示例：num = 「232」, target = 8
// u=0: 选「2」 -> prev=2, curr=2, path=「2」
//   u=1: 选「3」做 * -> prev=2*3=6, curr=2-2+2*3=6, path=「2*3」
//     u=2: 选「2」做 + -> prev=2, curr=6+2=8 == target -> 收录 「2*3+2」
// u=0: 选「2」 -> u=1: 选「3」做 + -> prev=3, curr=5 -> u=2: 选「2」做 * -> curr=5-3+3*2=8 -> 收录 「2+3*2」
//
// 【复杂度分析】
// - 时间复杂度：O(4^n)，每个间隙至多有 4 种决策（拼接数字或插入 +、-、*），n 为字符串长度。
// - 空间复杂度：O(n)，递归调用栈与临时路径字符串长度均为 O(n)（不计返回结果集）。
// ============================================================================
// clang-format on


class Solution {
    private List<String> ans;
    private String num;
    private int target;

    public List<String> addOperators(String num, int target) {
        ans = new ArrayList<>();
        this.num = num;
        this.target = target;
        dfs(0, 0, 0, "");
        return ans;
    }

    private void dfs(int u, long prev, long curr, String path) {
        // 所有数字处理完毕，若累计值等于 target 则将表达式加入答案
        if (u == num.length()) {
            if (curr == target) ans.add(path);
            return;
        }
        for (int i = u; i < num.length(); i++) {
            // 多位数不能包含前导零，遇到首字符为 '0' 时提前终止当前切分循环
            if (i != u && num.charAt(u) == '0') {
                break;
            }
            long next = Long.parseLong(num.substring(u, i + 1));
            // 第一个操作数前不加运算符，直接初始化 prev 与 curr
            if (u == 0) {
                dfs(i + 1, next, next, path + next);
            } else {
                // 枚举 +、-、* 三种运算：乘法需先减去 prev 再加上 prev * next
                dfs(i + 1, next, curr + next, path + "+" + next);
                dfs(i + 1, -next, curr - next, path + "-" + next);
                dfs(i + 1, prev * next, curr - prev + prev * next, path + "*" + next);
            }
        }
    }
}