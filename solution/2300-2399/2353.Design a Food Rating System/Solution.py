# ============================================================================
# 2353. 设计食物评分系统 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 维护两个哈希表：d[cuisine] 存储该菜系下所有食物的有序集合，按「评分降序、食物名字典序升序」排列；g[food] 记录食物当前的 (rating, cuisine)。
# 修改评分 changeRating 时，先通过 g[food] 查出旧评分与菜系，从 d[cuisine] 删除旧二元组并插入新二元组，再更新 g[food]；查询 highestRated 时直接返回 d[cuisine] 首元素的食物名。
#
# 【图示推演】
# 初始：d[japanese] = {(-12, miso), (-8, sushi)}，g[sushi] = (8, japanese)
# 1. highestRated(japanese) -> 取首元 (-12, miso) -> 返回 miso
# 2. changeRating(sushi, 16) -> 删 (-8, sushi)，插 (-16, sushi)
#    d[japanese] = {(-16, sushi), (-12, miso)}
# 3. highestRated(japanese) -> 取首元 (-16, sushi) -> 返回 sushi
#
# 【复杂度分析】
# 时间复杂度：初始化 O(n log n)，changeRating 为 O(log n)，highestRated 为 O(1)（或 O(log n)）。
# 空间复杂度：O(n)，其中 n 为食物总数。
# ============================================================================

class FoodRatings:
    def __init__(self, foods: list[str], cuisines: list[str], ratings: list[int]):
        self.d = defaultdict(SortedList)
        self.g = {}
        for food, cuisine, rating in zip(foods, cuisines, ratings):
            # 以 (-rating, food) 存入有序列表，自动按评分降序、名字升序排列
            self.d[cuisine].add((-rating, food))
            self.g[food] = (rating, cuisine)

    def changeRating(self, food: str, newRating: int) -> None:
        oldRating, cuisine = self.g[food]
        self.g[food] = (newRating, cuisine)
        # 从有序列表中移除旧记录并插入更新后的评分记录
        self.d[cuisine].remove((-oldRating, food))
        self.d[cuisine].add((-newRating, food))

    def highestRated(self, cuisine: str) -> str:
        # 取有序列表首元素的食物名
        return self.d[cuisine][0][1]


# Your FoodRatings object will be instantiated and called as such:
# obj = FoodRatings(foods, cuisines, ratings)
# obj.changeRating(food,newRating)
# param_2 = obj.highestRated(cuisine)
