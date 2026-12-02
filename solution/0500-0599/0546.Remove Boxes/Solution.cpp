// clang-format off
// ============================================================================
// 546. 移除盒子 - 方法一：区间记忆化搜索
//
// 【算法思路】
// 由于先消去中间盒子会让两侧同色盒子合并从而获得更高平方收益，普通二维区间 DP [i, j] 无法记录外部衔接信息；需增设第三维状态 k。
// 定义 dfs(i, j, k) 为消除区间 [i, j] 且已知 boxes[j] 右侧紧连着 k 个与 boxes[j] 同色的盒子时可获得的最大积分；先合并 j 左侧紧邻的同色盒子到 k 中以简化状态。
// 两种转移：1) 直接把 boxes[j] 与右侧 k 个同色一起消除，得 dfs(i, j - 1, 0) + (k + 1)^2；2) 在 [i, j - 1] 内枚举同色位置 h，先消空 [h + 1, j - 1]，再让 h 与右侧 k + 1 个同色拼接，得 dfs(h + 1, j - 1, 0) + dfs(i, h, k + 1)。
//
// 【图示推演】
// 示例：boxes = [1, 3, 2, 2, 2, 3, 4, 3, 1]
// 状态 dfs(0, 8, 0)：boxes[8]=1，左侧枚举 h=0 (boxes[0]=1) -> 拆为：
//   先消中间 [1..7]: 消 [2,2,2] 得 9 -> 剩 [3,3,4,3]，消 [4] 得 1 -> 消 [3,3,3] 得 9（共 19 分）
//   再合两侧 dfs(0, 0, 1) -> boxes[0]=1 与右侧 1 个同色合消得 (1+1)^2 = 4 分 -> 总计 23 分
//
// 【复杂度分析】
// - 时间复杂度：O(n^4)，三维状态共 O(n^3) 个，每个状态内部枚举分割点 h 耗时 O(n)。
// - 空间复杂度：O(n^3)，三维记忆化数组 f 与递归栈最多占用 O(n^3) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int removeBoxes(vector<int>& boxes) {
        int n = boxes.size();
        vector<vector<vector<int>>> f(n, vector<vector<int>>(n, vector<int>(n)));
        function<int(int, int, int)> dfs;
        dfs = [&](int i, int j, int k) {
            if (i > j) return 0;
            // 剪枝合并：将与末尾 boxes[j] 连续同色的盒子并入计数 k，减少冗余状态
            while (i < j && boxes[j] == boxes[j - 1]) {
                --j;
                ++k;
            }
            if (f[i][j][k]) return f[i][j][k];
            // 决策一：立刻消除末尾 boxes[j] 及右侧相连的 k 个同色盒子
            int ans = dfs(i, j - 1, 0) + (k + 1) * (k + 1);
            for (int h = i; h < j; ++h) {
                if (boxes[h] == boxes[j]) {
                    // 决策二：先清空 [h+1, j-1]，让同色的 boxes[h] 与右侧 k+1 个同色合并
                    ans = max(ans, dfs(h + 1, j - 1, 0) + dfs(i, h, k + 1));
                }
            }
            f[i][j][k] = ans;
            return ans;
        };
        return dfs(0, n - 1, 0);
    }
};