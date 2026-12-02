// clang-format off
// ============================================================================
// 2061. 扫地机器人清扫过的空间个数 - 方法二：迭代模拟
// 【算法思路】
// 与方法一的状态定义和转移规则完全一致，但使用 while 循环替代递归 DFS，避免在房间较大（300 x 300）时出现递归栈过深的问题。
// 只要当前状态 (i, j, k) 未被访问过就持续循环：标记状态、首次清扫计数、尝试前进或原地右转。
// 【图示推演】
// 循环维护 (i, j, k)，初始 (0, 0, 0)：
//   while (!vis[i][j][k])：
//     标记 vis[i][j][k]；若 room[i][j]==0 则 ans++ 并置 -1；
//     前方无障碍则 (i,j)=(x,y)，否则 k=(k+1)%4。
// 【复杂度分析】
// 时间复杂度：O(m * n)，最多迭代 4 * m * n 步。
// 空间复杂度：O(m * n)，用于存储状态访问标记（无递归栈开销）。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfCleanRooms(vector<vector<int>>& room) {
        int dirs[5] = {0, 1, 0, -1, 0};
        int i = 0, j = 0, k = 0;
        int m = room.size(), n = room[0].size();
        bool vis[m][n][4];
        memset(vis, false, sizeof(vis));
        int ans = 0;
        // 迭代模拟直到出现重复的 (位置, 朝向) 状态
        while (!vis[i][j][k]) {
            vis[i][j][k] = true;
            // 首次清扫该空地时累加计数并标记为 -1
            ans += room[i][j] == 0 ? 1 : 0;
            room[i][j] = -1;
            int x = i + dirs[k], y = j + dirs[k + 1];
            // 前方无障碍则更新坐标前进，否则顺时针转向
            if (x >= 0 && x < m && y >= 0 && y < n && room[x][y] != 1) {
                i = x;
                j = y;
            } else {
                k = (k + 1) % 4;
            }
        }
        return ans;
    }
};