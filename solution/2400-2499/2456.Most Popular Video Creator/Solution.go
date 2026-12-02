// ============================================================================
// 2456. 最流行的视频创作者 - 方法一：哈希表
//
// 【算法思路】
// 使用两个哈希表：cnt[c] 累计创作者 c 的总播放量（注意总播放量可能超过 32 位整型上限，需使用 64 位整数），d[c] 记录创作者 c 播放量最高（播放量相同时视频 id 字典序最小）的视频下标。
// 遍历所有视频同步更新 cnt 和 d；随后找出所有创作者中的最大总播放量 mx，最后收集所有满足 cnt[c] == mx 的 [c, ids[d[c]]] 即可。
//
// 【图示推演】
// 示例：creators = [「alice」,「bob」,「alice」,「chris」], ids = [「one」,「two」,「three」,「four」], views = [5,10,5,4]
// 聚合结果: cnt = {alice:10, bob:10, chris:4}
// 最优视频: d[alice]=0(「one」<「three」), d[bob]=1(「two」), d[chris]=3
// 最大流行度 mx = 10 -> 返回 [[「alice」,「one」], [「bob」,「two」]]
//
// 【复杂度分析】
// - 时间复杂度：O(n * L)，其中 n 为视频数，L 为字符串平均长度（哈希与比较开销）。
// - 空间复杂度：O(n * L)，两个哈希表存储创作者映射。
// ============================================================================

func mostPopularCreator(creators []string, ids []string, views []int) (ans [][]string) {
	cnt := map[string]int{}
	d := map[string]int{}
	for k, c := range creators {
		i, v := ids[k], views[k]
		// 累加创作者总播放量
		cnt[c] += v
		// 若当前视频播放量更高，或相同且 id 字典序更小，则更新代表视频下标
		if j, ok := d[c]; !ok || views[j] < v || (views[j] == v && ids[j] > i) {
			d[c] = k
		}
	}
	mx := 0
	for _, x := range cnt {
		if mx < x {
			mx = x
		}
	}
	for c, x := range cnt {
		// 筛选出所有流行度并列第一的创作者
		if x == mx {
			ans = append(ans, []string{c, ids[d[c]]})
		}
	}
	return
}