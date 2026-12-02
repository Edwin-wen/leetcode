// clang-format off
// ============================================================================
// 1311. 获取你好友已观看的视频 - 方法一：BFS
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
    public List<String> watchedVideosByFriends(
        List<List<String>> watchedVideos, int[][] friends, int id, int level) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(id);
        int n = friends.length;
        boolean[] vis = new boolean[n];
        vis[id] = true;
        // 按层执行 level 轮 BFS，定位距离为 level 的好友
        while (level-- > 0) {
            for (int k = q.size(); k > 0; --k) {
                int i = q.poll();
                for (int j : friends[i]) {
                    // 避免重复访问，保证距离最短
                    if (!vis[j]) {
                        vis[j] = true;
                        q.offer(j);
                    }
                }
            }
        }
        Map<String, Integer> cnt = new HashMap<>();
        for (int i : q) {
            for (var v : watchedVideos.get(i)) {
                // 累加第 level 层好友观看视频的次数
                cnt.merge(v, 1, Integer::sum);
            }
        }
        List<String> ans = new ArrayList<>(cnt.keySet());
        ans.sort((a, b) -> {
            int x = cnt.get(a), y = cnt.get(b);
            // 优先按频次升序，频次相同按字典序升序
            return x == y ? a.compareTo(b) : Integer.compare(x, y);
        });
        return ans;
    }
}
