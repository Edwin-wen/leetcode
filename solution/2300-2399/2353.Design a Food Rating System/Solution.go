// ============================================================================
// 2353. 设计食物评分系统 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 设计一个支持下述操作的食物评分系统：
//
// - 修改 系统中列出的某种食物的评分。
//
// - 返回系统中某一类烹饪方式下评分最高的食物。
//
// 实现 FoodRatings 类：
//
// - FoodRatings(String[] foods, String[] cuisines, int[] ratings) 初始化系统。食物由 foods、cuisines 和 ratings 描述，长度均为 n 。
//
// - foods[i] 是第 i 种食物的名字。
//
// - cuisines[i] 是第 i 种食物的烹饪方式。
//
// - ratings[i] 是第 i 种食物的最初评分。
//
// - void changeRating(String food, int newRating) 修改名字为 food 的食物的评分。
//
// - String highestRated(String cuisine) 返回指定烹饪方式 cuisine 下评分最高的食物的名字。如果存在并列，返回 字典序较小 的名字。
//
// 注意，字符串 x 的字典序比字符串 y 更小的前提是：x 在字典中出现的位置在 y 之前，也就是说，要么 x 是 y 的前缀，或者在满足 x[i] != y[i] 的第一个位置 i 处，x[i] 在字母表中出现的位置在 y[i] 之前。
//
// 示例：
//
// 输入
// ["FoodRatings", "highestRated", "highestRated", "changeRating", "highestRated", "changeRating", "highestRated"]
// [[["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]], ["korean"], ["japanese"], ["sushi", 16], ["japanese"], ["ramen", 16], ["japanese"]]
// 输出
// [null, "kimchi", "ramen", null, "sushi", null, "ramen"]
//
// 解释
// FoodRatings foodRatings = new FoodRatings(["kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"], ["korean", "japanese", "japanese", "greek", "japanese", "korean"], [9, 12, 8, 15, 14, 7]);
// foodRatings.highestRated("korean"); // 返回 "kimchi"
//  // "kimchi" 是分数最高的韩式料理，评分为 9 。
// foodRatings.highestRated("japanese"); // 返回 "ramen"
//  // "ramen" 是分数最高的日式料理，评分为 14 。
// foodRatings.changeRating("sushi", 16); // "sushi" 现在评分变更为 16 。
// foodRatings.highestRated("japanese"); // 返回 "sushi"
//  // "sushi" 是分数最高的日式料理，评分为 16 。
// foodRatings.changeRating("ramen", 16); // "ramen" 现在评分变更为 16 。
// foodRatings.highestRated("japanese"); // 返回 "ramen"
//  // "sushi" 和 "ramen" 的评分都是 16 。
//  // 但是，"ramen" 的字典序比 "sushi" 更小。
//
// 提示：
//
// - 1 <= n <= 2 * 10^4
//
// - n == foods.length == cuisines.length == ratings.length
//
// - 1 <= foods[i].length, cuisines[i].length <= 10
//
// - foods[i]、cuisines[i] 由小写英文字母组成
//
// - 1 <= ratings[i] <= 10^8
//
// - foods 中的所有字符串 互不相同
//
// - 在对 changeRating 的所有调用中，food 是系统中食物的名字。
//
// - 在对 highestRated 的所有调用中，cuisine 是系统中 至少一种 食物的烹饪方式。
//
// - 最多调用 changeRating 和 highestRated 总计 2 * 10^4 次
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
