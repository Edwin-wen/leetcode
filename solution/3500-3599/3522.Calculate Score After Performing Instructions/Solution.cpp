// clang-format off
// ============================================================================
// 3522. 执行指令后的得分 - 方法一：模拟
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
