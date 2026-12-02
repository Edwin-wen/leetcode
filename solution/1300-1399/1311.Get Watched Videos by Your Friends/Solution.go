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

func watchedVideosByFriends(watchedVideos [][]string, friends [][]int, id int, level int) []string {
	q := []int{id}
	n := len(friends)
	vis := make([]bool, n)
	vis[id] = true
	// 按层执行 level 轮 BFS 扩展
	for level > 0 {
		level--
		nextQ := []int{}
		for _, i := range q {
			for _, j := range friends[i] {
				// 未访问过的好友标记并加入下一层队列
				if !vis[j] {
					vis[j] = true
					nextQ = append(nextQ, j)
				}
			}
		}
		q = nextQ
	}
	cnt := make(map[string]int)
	for _, i := range q {
		for _, v := range watchedVideos[i] {
			// 统计第 level 层好友观看的视频频次
			cnt[v]++
		}
	}
	ans := []string{}
	for key := range cnt {
		ans = append(ans, key)
	}
	sort.Slice(ans, func(i, j int) bool {
		// 频次相同时按视频名称字典序升序排序
		if cnt[ans[i]] == cnt[ans[j]] {
			return ans[i] < ans[j]
		}
		return cnt[ans[i]] < cnt[ans[j]]
	})
	return ans
}
