// clang-format off
// ============================================================================
// 1654. 到家的最少跳跃次数 - 方法一：BFS
//
// 【算法思路】
// 将跳蚤的状态表示为 (i, k)，其中 i 为当前位置，k 为方向标记（1 表示上一步往前跳，允许下一步往后跳；0 表示上一步往后跳，不能再连续往后跳）。
// 由于每步代价均为 1，使用 BFS 求从 (0, 1) 到位置 x 的最短路径；综合 a、b、x 及禁区上界，右边界取 6000 即可覆盖所有有效状态。
// 每次从队头扩展 (i + a, 1)，若 k == 1 则额外扩展 (i - b, 0)，过滤越界、禁区和已访问状态。
//
// 【图示推演】
// 示例：forbidden = [1,6,2,14,5,17,4], a = 16, b = 9, x = 7
//   步 0：队列 [(0, 1)]
//   步 1：0+16=16 合法 -> 队列 [(16, 1)]；0-9=-9 越界
//   步 2：16+16=32 -> (32, 1)；16-9=7 -> (7, 0)
//   出队 (7, 0) 命中 x = 7，返回最少步数 2
//
// 【复杂度分析】
// 时间复杂度：O(M)，其中 M = 6000 为状态位置上界，每个位置最多有 2 种方向状态。
// 空间复杂度：O(M)，队列、禁区集合与访问标记数组的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumJumps(vector<int>& forbidden, int a, int b, int x) {
        // 将禁止位置存入哈希集合，便于 O(1) 判重
        unordered_set<int> s(forbidden.begin(), forbidden.end());
        queue<pair<int, int>> q;
        q.emplace(0, 1);
        const int n = 6000;
        bool vis[n][2];
        memset(vis, false, sizeof(vis));
        vis[0][1] = true;
        for (int ans = 0; q.size(); ++ans) {
            for (int t = q.size(); t; --t) {
                auto [i, k] = q.front();
                q.pop();
                if (i == x) {
                    return ans;
                }
                // 下一步可选择往前跳到 i + a（方向标记为 1）
                vector<pair<int, int>> nxts = {{i + a, 1}};
                if (k & 1) {
                    // 仅当上一步不是后跳（k == 1）时，允许往后跳到 i - b
                    nxts.emplace_back(i - b, 0);
                }
                for (auto [j, l] : nxts) {
                    // 过滤越界、禁区及已访问过的 (位置, 方向) 状态
                    if (j >= 0 && j < n && !s.count(j) && !vis[j][l]) {
                        vis[j][l] = true;
                        q.emplace(j, l);
                    }
                }
            }
        }
        return -1;
    }
};