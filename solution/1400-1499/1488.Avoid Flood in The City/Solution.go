// ============================================================================
// 1488. 避免洪水泛滥 - 方法一：贪心 + 二分查找
//
// 【算法思路】
// 1. 使用有序集合 sunny 记录所有晴天（rains[i] == 0）的下标，使用哈希表 rainy 记录每个湖泊最近一次下雨的日期。
// 2. 顺序遍历每一天 i：
//    - 若为晴天（rains[i] == 0），暂不知抽干哪个湖，先将 i 加入 sunny，并预设 ans[i] = 1。
//    - 若第 v 个湖下雨（rains[i] > 0），且 v 之前已经下过雨（在 rainy 中），则必须在 (rainy[v], i) 之间找一天晴天把湖 v 抽干。贪心地在 sunny 中二分查找大于 rainy[v] 的最早晴天 t：若不存在则必然洪水，返回空数组；否则令 ans[t] = v 并从 sunny 中移除 t。最后更新 rainy[v] = i。
//
// 【图示推演】
// 示例：rains = [1, 2, 0, 0, 2, 1]
//   i=0(v=1): rainy={1:0}
//   i=1(v=2): rainy={1:0, 2:1}
//   i=2(v=0): sunny={2}, ans[2]=1
//   i=3(v=0): sunny={2, 3}, ans[3]=1
//   i=4(v=2): 湖 2 上次在 1 -> sunny 中找 >1 的最早晴天 t=2 -> ans[2]=2, sunny={3}, rainy[2]=4
//   i=5(v=1): 湖 1 上次在 0 -> sunny 中找 >0 的最早晴天 t=3 -> ans[3]=1, sunny={},  rainy[1]=5
//   返回 [-1, -1, 2, 1, -1, -1]
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，有序集合的插入、二分查找与删除均为 O(log n)。
// - 空间复杂度：O(n)，用于存储有序集合 sunny 与哈希表 rainy。
// ============================================================================

func avoidFlood(rains []int) []int {
	n := len(rains)
	ans := make([]int, n)
	for i := range ans {
		ans[i] = -1
	}

	sunny := redblacktree.New[int, struct{}]()
	rainy := map[int]int{}

	for i, v := range rains {
		if v > 0 {
			if last, ok := rainy[v]; ok {
				// 在红黑树中查找严格晚于 last 的最早晴天
				node, found := sunny.Ceiling(last + 1)
				if !found {
					return []int{}
				}
				t := node.Key
				// 分配该晴天抽干湖泊 v 并从树中删除
				ans[t] = v
				sunny.Remove(t)
			}
			rainy[v] = i
		} else {
			// 将晴天下标加入红黑树并预设默认抽干湖泊 1
			sunny.Put(i, struct{}{})
			ans[i] = 1
		}
	}
	return ans
}
