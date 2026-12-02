// clang-format off
// ============================================================================
// 1728. 猫和老鼠 II - 方法一：逆向拓扑排序（博弈论状态图）
//
// 【算法思路】
// 将二维网格展平为一维编号 v = i * n + j，分别预处理老鼠和猫从每个合法格子可一步跳达的邻接表 gMouse 与 gCat。
// 定义博弈状态 (m, c, t)：老鼠在 m、猫在 c、当前轮到 t 移动（0 表示鼠，1 表示猫）；ans[m][c][t] 为 1 表示鼠胜，2 表示猫胜，0 表示未决；degree[m][c][t] 记录该状态的合法后继状态数。
// 从所有已知终局（鼠先到食物、猫先到食物、猫鼠同格）入队出发做逆向拓扑排序：若前驱状态的行动方与当前胜方一致，则前驱状态立即必胜；否则将前驱状态出度减 1，若出度归零说明所有走法皆导致对方胜，故前驱状态必败。
//
// 【图示推演】
// 终局初始化（入队）：
//   (food, i, 1) -> ans=1（鼠刚跳到食物，鼠胜）
//   (i, food, 0) -> ans=2（猫刚跳到食物，猫胜）
//   (i, i, 0/1)  -> ans=2（猫鼠同格，猫胜）
// 逆推前驱 (pm, pc, pt) <- (m, c, t)（胜方 res）：
//   若 pt == res - 1：行动方可主动走到必胜态 -> ans[pm][pc][pt] = res 入队
//   否则：degree[pm][pc][pt]--，归 0 时说明无路可逃 -> ans[pm][pc][pt] = res 入队
// 最终判断初始态 ans[mouseStart][catStart][0] == 1
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2 * (m + n))，状态总数为 2 * (m*n)^2，每个状态最多沿四个方向扩展 O(m + n) 条边。
// - 空间复杂度：O(m^2 * n^2)，用于存储 degree、ans 状态表及拓扑队列。
// ============================================================================
// clang-format on

class Solution {
private:
    const int dirs[5] = {-1, 0, 1, 0, -1};

    int calc(vector<vector<int>>& gMouse, vector<vector<int>>& gCat, int mouseStart, int catStart, int hole) {
        int n = gMouse.size();
        vector<vector<vector<int>>> degree(n, vector<vector<int>>(n, vector<int>(2)));
        vector<vector<vector<int>>> ans(n, vector<vector<int>>(n, vector<int>(2)));
        queue<tuple<int, int, int>> q;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                degree[i][j][0] = gMouse[i].size();
                degree[i][j][1] = gCat[j].size();
            }
        }

        for (int i = 0; i < n; i++) {
            // 初始化终局：鼠在食物且轮到猫走为鼠胜(1)，猫在食物或同格为猫胜(2)
            ans[hole][i][1] = 1;
            ans[i][hole][0] = 2;
            ans[i][i][1] = 2;
            ans[i][i][0] = 2;
            q.push(make_tuple(hole, i, 1));
            q.push(make_tuple(i, hole, 0));
            q.push(make_tuple(i, i, 0));
            q.push(make_tuple(i, i, 1));
        }

        while (!q.empty()) {
            auto state = q.front();
            q.pop();
            int m = get<0>(state), c = get<1>(state), t = get<2>(state);
            int result = ans[m][c][t];
            for (auto& prevState : getPrevStates(gMouse, gCat, state, ans)) {
                int pm = get<0>(prevState), pc = get<1>(prevState), pt = get<2>(prevState);
                // 前驱行动方与当前胜方一致，直接判定前驱为必胜态并入队
                if (pt == result - 1) {
                    ans[pm][pc][pt] = result;
                    q.push(prevState);
                } else {
                    // 前驱行动方与当前胜方相反，扣减出度，出度归 0 时判定必败并入队
                    degree[pm][pc][pt]--;
                    if (degree[pm][pc][pt] == 0) {
                        ans[pm][pc][pt] = result;
                        q.push(prevState);
                    }
                }
            }
        }

        return ans[mouseStart][catStart][0];
    }

    vector<tuple<int, int, int>> getPrevStates(vector<vector<int>>& gMouse, vector<vector<int>>& gCat, tuple<int, int, int>& state, vector<vector<vector<int>>>& ans) {
        int m = get<0>(state), c = get<1>(state), t = get<2>(state);
        int pt = t ^ 1;
        vector<tuple<int, int, int>> pre;
        if (pt == 1) {
            for (int pc : gCat[c]) {
                if (ans[m][pc][1] == 0) {
                    pre.push_back(make_tuple(m, pc, pt));
                }
            }
        } else {
            for (int pm : gMouse[m]) {
                if (ans[pm][c][0] == 0) {
                    pre.push_back(make_tuple(pm, c, 0));
                }
            }
        }
        return pre;
    }

public:
    bool canMouseWin(vector<string>& grid, int catJump, int mouseJump) {
        int m = grid.size();
        int n = grid[0].length();
        int catStart = 0, mouseStart = 0, food = 0;
        vector<vector<int>> gMouse(m * n);
        vector<vector<int>> gCat(m * n);

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char c = grid[i][j];
                if (c == '#') {
                    continue;
                }
                int v = i * n + j;
                if (c == 'C') {
                    catStart = v;
                } else if (c == 'M') {
                    mouseStart = v;
                } else if (c == 'F') {
                    food = v;
                }

                for (int d = 0; d < 4; ++d) {
                    // 沿四个方向枚举老鼠与猫在跳跃上限内不遇墙可达的所有格子
                    for (int k = 0; k <= mouseJump; k++) {
                        int x = i + k * dirs[d];
                        int y = j + k * dirs[d + 1];
                        if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] == '#') {
                            break;
                        }
                        gMouse[v].push_back(x * n + y);
                    }
                    for (int k = 0; k <= catJump; k++) {
                        int x = i + k * dirs[d];
                        int y = j + k * dirs[d + 1];
                        if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] == '#') {
                            break;
                        }
                        gCat[v].push_back(x * n + y);
                    }
                }
            }
        }

        return calc(gMouse, gCat, mouseStart, catStart, food) == 1;
    }
};
