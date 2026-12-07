// clang-format off
// ============================================================================
// 3522. 执行指令后的得分 - 方法一：模拟
// 【题目描述】
// 给你两个数组：instructions 和 values，数组的长度均为 n。
//
// 你需要根据以下规则模拟一个过程：
//
// - 从下标 i = 0 的第一个指令开始，初始得分为 0。
//
// - 如果 instructions[i] 是 "add"：
//
// - 将 values[i] 加到你的得分中。
//
// - 移动到下一个指令 (i + 1)。
//
// - 如果 instructions[i] 是 "jump"：
//
// - 移动到下标为 (i + values[i]) 的指令，但不修改你的得分。
//
// 当以下任一情况发生时，过程会终止：
//
// - 越界（即 i < 0 或 i >= n），或
//
// - 尝试再次执行已经执行过的指令。被重复访问的指令不会再次执行。
//
// 返回过程结束时的得分。
//
// 示例 1：
//
// 输入： instructions = ["jump","add","add","jump","add","jump"], values = [2,1,3,1,-2,-3]
//
// 输出： 1
//
// 解释：
//
// 从下标 0 开始模拟过程：
//
// - 下标 0：指令是 "jump"，移动到下标 0 + 2 = 2。
//
// - 下标 2：指令是 "add"，将 values[2] = 3 加到得分中，移动到下标 3。得分变为 3。
//
// - 下标 3：指令是 "jump"，移动到下标 3 + 1 = 4。
//
// - 下标 4：指令是 "add"，将 values[4] = -2 加到得分中，移动到下标 5。得分变为 1。
//
// - 下标 5：指令是 "jump"，移动到下标 5 + (-3) = 2。
//
// - 下标 2：已经访问过。过程结束。
//
// 示例 2：
//
// 输入： instructions = ["jump","add","add"], values = [3,1,1]
//
// 输出： 0
//
// 解释：
//
// 从下标 0 开始模拟过程：
//
// - 下标 0：指令是 "jump"，移动到下标 0 + 3 = 3。
//
// - 下标 3：越界。过程结束。
//
// 示例 3：
//
// 输入： instructions = ["jump"], values = [0]
//
// 输出： 0
//
// 解释：
//
// 从下标 0 开始模拟过程：
//
// - 下标 0：指令是 "jump"，移动到下标 0 + 0 = 0。
//
// - 下标 0：已经访问过。过程结束。
//
// 提示：
//
// - n == instructions.length == values.length
//
// - 1 <= n <= 10^5
//
// - instructions[i] 只能是 "add" 或 "jump"。
//
// - -10^5 <= values[i] <= 10^5
//
// 【算法思路】
// 从下标 i = 0 开始按指令逐步模拟，使用布尔数组 vis 记录每个下标是否已执行过。
// 当 0 <= i < n 且 !vis[i] 时，先标记 vis[i] = true；若指令为 「add」（首字母为 'a'），累加 values[i] 到得分并将 i 加 1；否则为 「jump」，将 i 加上 values[i]。
// 一旦越界或再次遇到已访问指令即终止循环，返回累计得分。
// 【图示推演】
// 以 instructions = [「jump」,「add」,「add」,「jump」,「add」,「jump」], values = [2,1,3,1,-2,-3] 为例：
// i=0 (jump): vis[0]=true, i -> 0+2 = 2, ans = 0
// i=2 (add) : vis[2]=true, ans = 0+3 = 3, i -> 3
// i=3 (jump): vis[3]=true, i -> 3+1 = 4, ans = 3
// i=4 (add) : vis[4]=true, ans = 3-2 = 1, i -> 5
// i=5 (jump): vis[5]=true, i -> 5-3 = 2 (已访问，终止) -> 返回 1
// 【复杂度分析】
// 时间复杂度：O(n)，每条指令最多被执行一次。
// 空间复杂度：O(n)，需要长度为 n 的布尔数组 vis。
// ============================================================================
// clang-format on

class Solution {
public:
    long long calculateScore(vector<string>& instructions, vector<int>& values) {
        int n = values.size();
        // 记录每条指令是否已执行，防止陷入死循环
        vector<bool> vis(n, false);
        long long ans = 0;
        int i = 0;

        // 未越界且当前指令未访问时继续模拟
        while (i >= 0 && i < n && !vis[i]) {
            vis[i] = true;
            // 首字母为 'a' 表示 add 指令，加分并前进 1 步
            if (instructions[i][0] == 'a') {
                ans += values[i];
                i += 1;
            } else {
                // 否则为 jump 指令，按偏移量跳转
                i += values[i];
            }
        }

        return ans;
    }
};
