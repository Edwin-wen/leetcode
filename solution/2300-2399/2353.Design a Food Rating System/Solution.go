// ============================================================================
// 2353. 设计食物评分系统 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 维护两个哈希表：d[cuisine] 存储该菜系下所有食物的有序集合，按「评分降序、食物名字典序升序」排列；g[food] 记录食物当前的 (rating, cuisine)。
// 修改评分 changeRating 时，先通过 g[food] 查出旧评分与菜系，从 d[cuisine] 删除旧二元组并插入新二元组，再更新 g[food]；查询 highestRated 时直接返回 d[cuisine] 首元素的食物名。
//
// 【图示推演】
// 初始：d[japanese] = {(-12, miso), (-8, sushi)}，g[sushi] = (8, japanese)
// 1. highestRated(japanese) -> 取首元 (-12, miso) -> 返回 miso
// 2. changeRating(sushi, 16) -> 删 (-8, sushi)，插 (-16, sushi)
//    d[japanese] = {(-16, sushi), (-12, miso)}
// 3. highestRated(japanese) -> 取首元 (-16, sushi) -> 返回 sushi
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n log n)，changeRating 为 O(log n)，highestRated 为 O(1)（或 O(log n)）。
// 空间复杂度：O(n)，其中 n 为食物总数。
// ============================================================================

import (
	"github.com/emirpasic/gods/v2/trees/redblacktree"
)

type pair struct {
	rating int
	food   string
}

type FoodRatings struct {
	d map[string]*redblacktree.Tree[pair, struct{}]
	g map[string]pair
}

func Constructor(foods []string, cuisines []string, ratings []int) FoodRatings {
	d := make(map[string]*redblacktree.Tree[pair, struct{}])
	g := make(map[string]pair)

	for i, food := range foods {
		rating, cuisine := ratings[i], cuisines[i]
		g[food] = pair{rating, cuisine}

		if d[cuisine] == nil {
			d[cuisine] = redblacktree.NewWith[pair, struct{}](func(a, b pair) int {
				// 自定义比较器：按评分降序排列，评分相同时按食物名字典序升序
				return cmp.Or(b.rating-a.rating, strings.Compare(a.food, b.food))
			})
		}
		d[cuisine].Put(pair{rating, food}, struct{}{})
	}

	return FoodRatings{d, g}
}

func (this *FoodRatings) ChangeRating(food string, newRating int) {
	p := this.g[food]
	t := this.d[p.food]

	// 先从红黑树移除旧评分节点，再插入新评分节点
	t.Remove(pair{p.rating, food})
	t.Put(pair{newRating, food}, struct{}{})

	p.rating = newRating
	this.g[food] = p
}

func (this *FoodRatings) HighestRated(cuisine string) string {
	// 红黑树最左节点即为该菜系评分最高的食物
	return this.d[cuisine].Left().Key.food
}

/**
 * Your FoodRatings object will be instantiated and called as such:
 * obj := Constructor(foods, cuisines, ratings);
 * obj.ChangeRating(food,newRating);
 * param_2 := obj.HighestRated(cuisine);
 */
