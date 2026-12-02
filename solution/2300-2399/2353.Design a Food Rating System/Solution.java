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
    private Map<String, TreeSet<Pair<Integer, String>>> d = new HashMap<>();
    private Map<String, Pair<Integer, String>> g = new HashMap<>();
    private final Comparator<Pair<Integer, String>> cmp = (a, b) -> {
        if (!a.getKey().equals(b.getKey())) {
            // 自定义比较器：评分高者优先，同分则食物名字典序小者优先
            return b.getKey().compareTo(a.getKey());
        }
        return a.getValue().compareTo(b.getValue());
    };

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; ++i) {
            String food = foods[i], cuisine = cuisines[i];
            int rating = ratings[i];
            d.computeIfAbsent(cuisine, k -> new TreeSet<>(cmp)).add(new Pair<>(rating, food));
            g.put(food, new Pair<>(rating, cuisine));
        }
    }

    public void changeRating(String food, int newRating) {
        Pair<Integer, String> old = g.get(food);
        int oldRating = old.getKey();
        String cuisine = old.getValue();
        g.put(food, new Pair<>(newRating, cuisine));
        // 在 TreeSet 中删除旧评分二元组并插入新评分二元组
        d.get(cuisine).remove(new Pair<>(oldRating, food));
        d.get(cuisine).add(new Pair<>(newRating, food));
    }

    public String highestRated(String cuisine) {
        // 返回该菜系 TreeSet 的首元素食物名
        return d.get(cuisine).first().getValue();
    }
}

/**
 * Your FoodRatings object will be instantiated and called as such:
 * FoodRatings obj = new FoodRatings(foods, cuisines, ratings);
 * obj.changeRating(food,newRating);
 * String param_2 = obj.highestRated(cuisine);
 */
