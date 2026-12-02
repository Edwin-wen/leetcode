# ============================================================================
# 2456. 最流行的视频创作者 - 方法一：哈希表
#
# 【算法思路】
# 使用两个哈希表：cnt[c] 累计创作者 c 的总播放量（注意总播放量可能超过 32 位整型上限，需使用 64 位整数），d[c] 记录创作者 c 播放量最高（播放量相同时视频 id 字典序最小）的视频下标。
# 遍历所有视频同步更新 cnt 和 d；随后找出所有创作者中的最大总播放量 mx，最后收集所有满足 cnt[c] == mx 的 [c, ids[d[c]]] 即可。
#
# 【图示推演】
# 示例：creators = [「alice」,「bob」,「alice」,「chris」], ids = [「one」,「two」,「three」,「four」], views = [5,10,5,4]
# 聚合结果: cnt = {alice:10, bob:10, chris:4}
# 最优视频: d[alice]=0(「one」<「three」), d[bob]=1(「two」), d[chris]=3
# 最大流行度 mx = 10 -> 返回 [[「alice」,「one」], [「bob」,「two」]]
#
# 【复杂度分析】
# - 时间复杂度：O(n * L)，其中 n 为视频数，L 为字符串平均长度（哈希与比较开销）。
# - 空间复杂度：O(n * L)，两个哈希表存储创作者映射。
# ============================================================================

class Solution:
    def mostPopularCreator(
        self, creators: list[str], ids: list[str], views: list[int]
    ) -> list[list[str]]:
        cnt = defaultdict(int)
        d = defaultdict(int)
        for k, (c, i, v) in enumerate(zip(creators, ids, views)):
            cnt[c] += v
            # 更新创作者播放量最高、相同时 id 字典序最小的视频下标
            if c not in d or views[d[c]] < v or (views[d[c]] == v and ids[d[c]] > i):
                d[c] = k
        mx = max(cnt.values())
        # 收集所有总播放量等于最大值 mx 的创作者及其最优视频 id
        return [[c, ids[d[c]]] for c, x in cnt.items() if x == mx]
