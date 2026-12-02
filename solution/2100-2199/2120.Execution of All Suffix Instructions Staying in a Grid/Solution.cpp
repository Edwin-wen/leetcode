// clang-format off
// ============================================================================
// 2120. 执行所有后缀指令 - 方法一：模拟
// 【算法思路】
// 指令串长度 m <= 500，可以直接对每个起始下标 i ∈ [0, m - 1] 模拟执行后缀指令 s[i..m-1]。
// 每次模拟从 startPos 出发，按当前指令字符 ('U'/'D'/'L'/'R') 更新行列坐标：
// 若新坐标仍在 [0, n - 1] x [0, n - 1] 网格内则步数加一继续执行，否则立即终止并记录本次可执行指令数。
// 【图示推演】
// 示例: n = 3, startPos = [0, 1], s = 「RRDDLU」
// i=0 (「RRDDLU」): (0,1)-R->(0,2)-R->(0,3)越界 -> 可执行 1 步
// i=1 (「RDDLU」):  (0,1)->(0,2)->(1,2)->(2,2)->(2,1)->(1,1) 全在界内 -> 可执行 5 步
// i=5 (「U」):      (0,1)-U->(-1,1)越界 -> 可执行 0 步
// 【复杂度分析】
// 时间复杂度：O(m^2)，其中 m 为指令字符串 s 的长度。
// 空间复杂度：O(1)，不计返回结果数组仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> executeInstructions(int n, vector<int>& startPos, string s) {
        int m = s.size();
        vector<int> ans(m);
        // 建立四个方向字符到行列位移向量的映射
        unordered_map<char, vector<int>> mp;
        mp['L'] = {0, -1};
        mp['R'] = {0, 1};
        mp['U'] = {-1, 0};
        mp['D'] = {1, 0};
        // 枚举起始指令下标 i，从 startPos 模拟执行后缀指令
        for (int i = 0; i < m; ++i) {
            int x = startPos[0], y = startPos[1];
            int t = 0;
            for (int j = i; j < m; ++j) {
                int a = mp[s[j]][0], b = mp[s[j]][1];
                // 检查移动后是否仍在 n x n 网格内，越界则立刻中断
                if (0 <= x + a && x + a < n && 0 <= y + b && y + b < n) {
                    x += a;
                    y += b;
                    ++t;
                } else
                    break;
            }
            ans[i] = t;
        }
        return ans;
    }
};