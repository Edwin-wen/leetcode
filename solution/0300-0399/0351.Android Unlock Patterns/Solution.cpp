// clang-format off
// ============================================================================
// 351. 安卓系统手势解锁 - 方法一：DFS 回溯 + 对称剪枝
//
// 【算法思路】
// 九宫格中两键 i 和 j 之间如果存在穿过的中心键（如 1-3 穿过 2，1-9 穿过 5 等），则只有当该中间键已被访问过（vis[cross[i][j]] == true）时，才允许从 i 直接连到 j。
// 预处理 cross[10][10] 记录每对键之间的必经中间键（无中间键则为 0）。设计 dfs(i, cnt) 统计当前停在键 i 且已选 cnt 个键时的有效解锁模式数：
// 当 cnt > n 时剪枝返回 0；若 cnt >= m 则当前路径本身记 1 种方案；随后枚举未访问的下一键 j，满足 cross[i][j] == 0 或 vis[cross[i][j]] 即可递归。利用九宫格的几何对称性，只需分别从 1、2、5 出发，将前两者乘 4 求和即可。
//
// 【图示推演】
// 九宫格对称分组：角点 {1, 3, 7, 9} 等价，边中点 {2, 4, 6, 8} 等价，中心 {5} 独立。
//   1  2  3    cross[1][3]=2, cross[1][7]=4, cross[1][9]=5
//   4  5  6    cross[2][8]=5, cross[4][6]=5, cross[3][7]=5
//   7  8  9    cross[3][9]=6, cross[7][9]=8
//   总方案数 = dfs(1, 1) * 4 + dfs(2, 1) * 4 + dfs(5, 1)
//
// 【复杂度分析】
// 时间复杂度：O(n!)，最多 9 个按键的全排列级回溯（对称优化后常数减小约 3 倍）。
// 空间复杂度：O(n)，递归栈与访问数组仅占常数级空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfPatterns(int m, int n) {
        int cross[10][10];
        memset(cross, 0, sizeof(cross));
        bool vis[10];
        memset(vis, false, sizeof(vis));
        // 预处理共线两点之间必须经过的中间键编号
        cross[1][3] = cross[3][1] = 2;
        cross[1][7] = cross[7][1] = 4;
        cross[1][9] = cross[9][1] = 5;
        cross[2][8] = cross[8][2] = 5;
        cross[3][7] = cross[7][3] = 5;
        cross[3][9] = cross[9][3] = 6;
        cross[4][6] = cross[6][4] = 5;
        cross[7][9] = cross[9][7] = 8;

        function<int(int, int)> dfs = [&](int i, int cnt) {
            // 步数超过上限 n 时终止搜索
            if (cnt > n) {
                return 0;
            }
            vis[i] = true;
            // 当前步数落入 [m, n] 区间时计为 1 条合法模式
            int ans = cnt >= m ? 1 : 0;
            for (int j = 1; j < 10; ++j) {
                int x = cross[i][j];
                // 下一键未访问且中间键不存在或已被访问过才允许跳转
                if (!vis[j] && (x == 0 || vis[x])) {
                    ans += dfs(j, cnt + 1);
                }
            }
            vis[i] = false;
            return ans;
        };

        // 利用四角与四边中点的对称性合并计算总方案数
        return dfs(1, 1) * 4 + dfs(2, 1) * 4 + dfs(5, 1);
    }
};