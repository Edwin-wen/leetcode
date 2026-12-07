# ============================================================================
# 1311. 获取你好友已观看的视频 - 方法一：BFS
# 【题目描述】
# 有 n 个人，每个人都有一个 0 到 n-1 的唯一 id 。
#
# 给你数组 watchedVideos 和 friends ，其中 watchedVideos[i] 和 friends[i] 分别表示 id = i 的人观看过的视频列表和他的好友列表。
#
# Level 1 的视频包含所有你好友观看过的视频，level 2 的视频包含所有你好友的好友观看过的视频，以此类推。一般的，Level 为 k 的视频包含所有从你出发，最短距离为 k 的好友观看过的视频。
#
# 给定你的 id 和一个 level 值，请你找出所有指定 level 的视频，并将它们按观看频率升序返回。如果有频率相同的视频，请将它们按字母顺序从小到大排列。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1
# 输出：["B","C"]
# 解释：
# 你的 id 为 0（绿色），你的朋友包括（黄色）：
# id 为 1 -> watchedVideos = ["C"]
# id 为 2 -> watchedVideos = ["B","C"]
# 你朋友观看过视频的频率为：
# B -> 1
# C -> 2
#
# 示例 2：
#
# [图示见题面]
#
# 输入：watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2
# 输出：["D"]
# 解释：
# 你的 id 为 0（绿色），你朋友的朋友只有一个人，他的 id 为 3（黄色）。
#
# 提示：
#
# - n == watchedVideos.length == friends.length
#
# - 2 <= n <= 100
#
# - 1 <= watchedVideos[i].length <= 100
#
# - 1 <= watchedVideos[i][j].length <= 8
#
# - 0 <= friends[i].length < n
#
# - 0 <= friends[i][j] < n
#
# - 0 <= id < n
#
# - 1 <= level < n
#
# - 如果 friends[i] 包含 j ，那么 friends[j] 包含 i
#
# 【算法思路】
# 从起点 id 出发进行广度优先搜索（BFS），精确扩展 level 层，并借助访问标记数组 vis 避免重复入队，确保每个好友按最短距离被访问一次。
# level 轮层序遍历结束后，队列中恰好保存所有距离为 level 的好友；统计这些好友观看视频的频次，最后按「频次升序、名称字典序升序」排序返回。
# 【图示推演】
# 示例：id = 0, level = 1, friends = [[1,2],[0,3],[0,3],[1,2]]
# 第 0 层队列: [0], vis = {0}
# 第 1 层扩展: 弹出 0 -> 邻居 1, 2 入队，队列变为 [1, 2]
# 统计视频频次: 1->[C], 2->[B, C] => cnt = {B: 1, C: 2} -> 排序输出 [B, C]
# 【复杂度分析】
# 时间复杂度：O(n + m + v log v)，其中 n 为人数，m 为好友关系边数，v 为目标层观看的视频总数。
# 空间复杂度：O(n + v)，用于队列、访问标记数组及视频频次哈希表。
# ============================================================================

class Solution:
    def watchedVideosByFriends(
        self,
        watchedVideos: list[list[str]],
        friends: list[list[int]],
        id: int,
        level: int,
    ) -> list[str]:
        q = deque([id])
        # 精确扩展 level 层，队列中最终只剩目标层好友
        vis = {id}
        for _ in range(level):
            for _ in range(len(q)):
                i = q.popleft()
                # 仅将未访问的好友入队，确保最短路径
                for j in friends[i]:
                    if j not in vis:
                        vis.add(j)
                        q.append(j)
        cnt = Counter()
        for i in q:
            # 统计目标层好友观看的视频频次
            for v in watchedVideos[i]:
                # 按 (频次, 视频名称) 升序排序返回
                cnt[v] += 1
        return sorted(cnt.keys(), key=lambda k: (cnt[k], k))
