// clang-format off
// ============================================================================
// 3568. 清理教室的最少移动 - 方法一：状态压缩 BFS
// 【题目描述】
// 给你一个 m x n 的网格图 classroom，其中一个学生志愿者负责清理散布在教室里的垃圾。网格图中的每个单元格是以下字符之一：
//
// - 'S' ：学生的起始位置
//
// - 'L' ：必须收集的垃圾（收集后，该单元格变为空白）
//
// - 'R' ：重置区域，可以将学生的能量恢复到最大值，无论学生当前的能量是多少（可以多次使用）
//
// - 'X' ：学生无法通过的障碍物
//
// - '.' ：空白空间
//
// 同时给你一个整数 energy，表示学生的最大能量容量。学生从起始位置 'S' 开始，带着 energy 的能量出发。
//
// 每次移动到相邻的单元格（上、下、左或右）会消耗 1 单位能量。如果能量为 0，学生此时只有处在 'R' 格子时可以继续移动，此区域会将能量恢复到 最大 能量值 energy。
//
// 返回收集所有垃圾所需的 最少 移动次数，如果无法完成，返回 -1。
//
// 示例 1：
//
// 输入: classroom = ["S.", "XL"], energy = 2
//
// 输出: 2
//
// 解释:
//
// - 学生从单元格 (0, 0) 开始，带着 2 单位的能量。
//
// - 由于单元格 (1, 0) 有一个障碍物 'X'，学生无法直接向下移动。
//
// - 收集所有垃圾的有效移动序列如下：
//
// - 移动 1：从 (0, 0) → (0, 1)，消耗 1 单位能量，剩余 1 单位。
//
// - 移动 2：从 (0, 1) → (1, 1)，收集垃圾 'L'。
//
// - 学生通过 2 次移动收集了所有垃圾。因此，输出为 2。
//
// 示例 2：
//
// 输入: classroom = ["LS", "RL"], energy = 4
//
// 输出: 3
//
// 解释:
//
// - 学生从单元格 (0, 1) 开始，带着 4 单位的能量。
//
// - 收集所有垃圾的有效移动序列如下：
//
// - 移动 1：从 (0, 1) → (0, 0)，收集第一个垃圾 'L'，消耗 1 单位能量，剩余 3 单位。
//
// - 移动 2：从 (0, 0) → (1, 0)，到达 'R' 重置区域，恢复能量为 4。
//
// - 移动 3：从 (1, 0) → (1, 1)，收集第二个垃圾 'L'。
//
// - 学生通过 3 次移动收集了所有垃圾。因此，输出是 3。
//
// 示例 3：
//
// 输入: classroom = ["L.S", "RXL"], energy = 3
//
// 输出: -1
//
// 解释:
//
// 没有有效路径可以收集所有 'L'。
//
// 提示：
//
// - 1 <= m == classroom.length <= 20
//
// - 1 <= n == classroom[i].length <= 20
//
// - classroom[i][j] 是 'S'、'L'、'R'、'X' 或 '.' 之一
//
// - 1 <= energy <= 50
//
// - 网格图中恰好有 一个 'S'。
//
// - 网格图中 最多 有 10 个 'L' 单元格。
//
// 【算法思路】
// 由于垃圾数量 cnt 较小，可用二进制掩码 mask 表示尚未收集的垃圾集合（初始全 1，收集完为 0）。
// 将状态定义为四元组 (i, j, cur_energy, mask)，使用分层 BFS 按步数扩展：遇到障碍 「X」 跳过，遇到重置点 「R」 恢复满能量 energy，否则能量减 1；遇到垃圾 「L」 则将对应位清零。
// 【图示推演】
// 以 classroom = [「S.」, 「XL」], energy = 2 为例（垃圾 (1,1) 编号 0，初始 mask = 1）：
// 步数 0: 状态 (0, 0, e=2, mask=1)
// 步数 1: (0,0) 向右 -> (0, 1, e=1, mask=1)（向下为 「X」 不可达）
// 步数 2: (0,1) 向下 -> (1, 1, e=0, mask=0)，mask == 0 触发返回，最少移动 2 次。
// 【复杂度分析】
// 时间复杂度：O(m · n · energy · 2^cnt)，每个状态最多入队一次。
// 空间复杂度：O(m · n · energy · 2^cnt)，用于四维访问标记数组与 BFS 队列。
// ============================================================================
// clang-format on

class Solution {
public:
    int minMoves(vector<string>& classroom, int energy) {
        int m = classroom.size(), n = classroom[0].size();
        vector<vector<int>> d(m, vector<int>(n, 0));
        int x = 0, y = 0, cnt = 0;
        for (int i = 0; i < m; ++i) {
            string& row = classroom[i];
            for (int j = 0; j < n; ++j) {
                char c = row[j];
                if (c == 'S') {
                    x = i;
                    y = j;
                } else if (c == 'L') {
                    // 为每个垃圾格分配唯一编号，用于位掩码索引
                    d[i][j] = cnt;
                    cnt++;
                }
            }
        }
        if (cnt == 0) {
            return 0;
        }
        // 四维访问数组 vis[i][j][能量][未收垃圾掩码] 防止重复搜索
        vector<vector<vector<vector<bool>>>> vis(m, vector<vector<vector<bool>>>(n, vector<vector<bool>>(energy + 1, vector<bool>(1 << cnt, false))));
        queue<tuple<int, int, int, int>> q;
        // 起点入队，初始满能量且所有垃圾位均为 1
        q.emplace(x, y, energy, (1 << cnt) - 1);
        vis[x][y][energy][(1 << cnt) - 1] = true;
        vector<int> dirs = {-1, 0, 1, 0, -1};
        int ans = 0;
        while (!q.empty()) {
            int sz = q.size();
            while (sz--) {
                auto [i, j, cur_energy, mask] = q.front();
                q.pop();
                // 所有垃圾均已收集，当前层数即为最少移动次数
                if (mask == 0) {
                    return ans;
                }
                if (cur_energy <= 0) {
                    continue;
                }
                for (int k = 0; k < 4; ++k) {
                    int nx = i + dirs[k], ny = j + dirs[k + 1];
                    if (nx >= 0 && nx < m && ny >= 0 && ny < n && classroom[nx][ny] != 'X') {
                        // 踩到重置格 R 恢复满能量，否则消耗 1 点能量
                        int nxt_energy = classroom[nx][ny] == 'R' ? energy : cur_energy - 1;
                        int nxt_mask = mask;
                        if (classroom[nx][ny] == 'L') {
                            // 踩到垃圾格 L 时将对应二进制位清零
                            nxt_mask &= ~(1 << d[nx][ny]);
                        }
                        if (!vis[nx][ny][nxt_energy][nxt_mask]) {
                            vis[nx][ny][nxt_energy][nxt_mask] = true;
                            q.emplace(nx, ny, nxt_energy, nxt_mask);
                        }
                    }
                }
            }
            ans++;
        }
        return -1;
    }
};
