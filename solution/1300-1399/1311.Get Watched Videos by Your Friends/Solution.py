# ============================================================================
# 1311. 获取你好友已观看的视频 - 方法一：BFS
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
