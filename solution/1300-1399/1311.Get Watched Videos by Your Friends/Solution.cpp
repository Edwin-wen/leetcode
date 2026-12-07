// clang-format off
// ============================================================================
// 1311. 获取你好友已观看的视频 - 方法一：BFS
// 【题目描述】
// 有 n 个人，每个人都有一个 0 到 n-1 的唯一 id 。
//
// 给你数组 watchedVideos 和 friends ，其中 watchedVideos[i] 和 friends[i] 分别表示 id = i 的人观看过的视频列表和他的好友列表。
//
// Level 1 的视频包含所有你好友观看过的视频，level 2 的视频包含所有你好友的好友观看过的视频，以此类推。一般的，Level 为 k 的视频包含所有从你出发，最短距离为 k 的好友观看过的视频。
//
// 给定你的 id 和一个 level 值，请你找出所有指定 level 的视频，并将它们按观看频率升序返回。如果有频率相同的视频，请将它们按字母顺序从小到大排列。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1
// 输出：["B","C"]
// 解释：
// 你的 id 为 0（绿色），你的朋友包括（黄色）：
// id 为 1 -> watchedVideos = ["C"]
// id 为 2 -> watchedVideos = ["B","C"]
// 你朋友观看过视频的频率为：
// B -> 1
// C -> 2
//
// 示例 2：
//
// [图示见题面]
//
// 输入：watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2
// 输出：["D"]
// 解释：
// 你的 id 为 0（绿色），你朋友的朋友只有一个人，他的 id 为 3（黄色）。
//
// 提示：
//
// - n == watchedVideos.length == friends.length
//
// - 2 <= n <= 100
//
// - 1 <= watchedVideos[i].length <= 100
//
// - 1 <= watchedVideos[i][j].length <= 8
//
// - 0 <= friends[i].length < n
//
// - 0 <= friends[i][j] < n
//
// - 0 <= id < n
//
// - 1 <= level < n
//
// - 如果 friends[i] 包含 j ，那么 friends[j] 包含 i
//
// 【算法思路】
// 从起点 id 出发进行广度优先搜索（BFS），精确扩展 level 层，并借助访问标记数组 vis 避免重复入队，确保每个好友按最短距离被访问一次。
// level 轮层序遍历结束后，队列中恰好保存所有距离为 level 的好友；统计这些好友观看视频的频次，最后按「频次升序、名称字典序升序」排序返回。
// 【图示推演】
// 示例：id = 0, level = 1, friends = [[1,2],[0,3],[0,3],[1,2]]
// 第 0 层队列: [0], vis = {0}
// 第 1 层扩展: 弹出 0 -> 邻居 1, 2 入队，队列变为 [1, 2]
// 统计视频频次: 1->[C], 2->[B, C] => cnt = {B: 1, C: 2} -> 排序输出 [B, C]
// 【复杂度分析】
// 时间复杂度：O(n + m + v log v)，其中 n 为人数，m 为好友关系边数，v 为目标层观看的视频总数。
// 空间复杂度：O(n + v)，用于队列、访问标记数组及视频频次哈希表。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> watchedVideosByFriends(vector<vector<string>>& watchedVideos, vector<vector<int>>& friends, int id, int level) {
        queue<int> q{{id}};
        int n = friends.size();
        vector<bool> vis(n);
        vis[id] = true;
        // 按层进行 level 轮 BFS，找到最短距离恰好为 level 的好友
        while (level--) {
            for (int k = q.size(); k; --k) {
                int i = q.front();
                q.pop();
                for (int j : friends[i]) {
                    // 跳过已访问节点，保证首次到达即最短路径
                    if (!vis[j]) {
                        vis[j] = true;
                        q.push(j);
                    }
                }
            }
        }
        unordered_map<string, int> cnt;
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (const auto& v : watchedVideos[i]) {
                // 统计第 level 层所有好友观看视频的频次
                cnt[v]++;
            }
        }
        vector<string> ans;
        for (const auto& [key, _] : cnt) {
            ans.push_back(key);
        }
        sort(ans.begin(), ans.end(), [&cnt](const string& a, const string& b) {
            // 按频次升序排列，频次相同时按字典序升序
            return cnt[a] == cnt[b] ? a < b : cnt[a] < cnt[b];
        });
        return ans;
    }
};
