// clang-format off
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
// clang-format on

class FoodRatings {
public:
    FoodRatings(vector<string>& foods, vector<string>& cuisines, vector<int>& ratings) {
        for (int i = 0; i < foods.size(); ++i) {
            string food = foods[i], cuisine = cuisines[i];
            int rating = ratings[i];
            // 存入 (-rating, food)，利用 set 默认升序实现评分降序、名字字典序升序
            d[cuisine].insert({-rating, food});
            g[food] = {rating, cuisine};
        }
    }

    void changeRating(string food, int newRating) {
        auto [oldRating, cuisine] = g[food];
        g[food] = {newRating, cuisine};
        // 从对应菜系有序集合中删除旧评分记录并插入新评分记录
        d[cuisine].erase({-oldRating, food});
        d[cuisine].insert({-newRating, food});
    }

    string highestRated(string cuisine) {
        // 直接取该菜系有序集合的首元素即最高评分食物
        return d[cuisine].begin()->second;
    }

private:
    unordered_map<string, set<pair<int, string>>> d;
    unordered_map<string, pair<int, string>> g;
};

/**
 * Your FoodRatings object will be instantiated and called as such:
 * FoodRatings* obj = new FoodRatings(foods, cuisines, ratings);
 * obj->changeRating(food,newRating);
 * string param_2 = obj->highestRated(cuisine);
 */
