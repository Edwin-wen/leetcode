# ============================================================================
# 1912. 设计电影租借系统 - 方法一：哈希表 + 有序集合
#
# 【算法思路】
# 维护三个数据结构：available[movie] 为按 (price, shop) 升序排列的有序集合，存未借出该电影的商店；rented 为按 (price, shop, movie) 升序排列的有序集合，存所有已借出电影；priceMap 将 (shop, movie) 映射为 price，支持 O(1) 获取排序键。
# rent(shop, movie) 查出 price 后，从 available[movie] 删除 (price, shop) 并插入 rented；drop(shop, movie) 执行完全相反的操作。
# search(movie) 与 report() 只需分别取 available[movie] 与 rented 的前 5 个元素即可。
#
# 【图示推演】
# 初始化 entries -> 填充 available[movie] 与 priceMap[(shop,movie)]
# search(m) -> 取 available[m] 前 5 个 shop
# rent(s,m) -> available[m].erase((p,s)), rented.insert((p,s,m))
# drop(s,m) -> rented.erase((p,s,m)), available[m].insert((p,s))
# report()  -> 取 rented 前 5 个 [shop, movie]
#
# 【复杂度分析】
# - 时间复杂度：初始化 O(m log m)，rent/drop 为 O(log m)，search/report 为 O(1)（至多取 5 项），m 为 entries 长度。
# - 空间复杂度：O(m)，存储全部电影拷贝的索引与价格映射。
# ============================================================================

class MovieRentingSystem:

    def __init__(self, n: int, entries: list[list[int]]):
        self.available = defaultdict(lambda: SortedList())
        self.price_map = {}
        for shop, movie, price in entries:
            self.available[movie].add((price, shop))
            self.price_map[self.f(shop, movie)] = price
        self.rented = SortedList()

    def search(self, movie: int) -> list[int]:
        # 直接切片取有序列表 available[movie] 前 5 个商店
        return [shop for _, shop in self.available[movie][:5]]

    def rent(self, shop: int, movie: int) -> None:
        price = self.price_map[self.f(shop, movie)]
        # 借出：从 available 移除并插入全局已借出集合 rented
        self.available[movie].remove((price, shop))
        self.rented.add((price, shop, movie))

    def drop(self, shop: int, movie: int) -> None:
        price = self.price_map[self.f(shop, movie)]
        # 归还：从 rented 移除并重新插回 available
        self.rented.remove((price, shop, movie))
        self.available[movie].add((price, shop))

    def report(self) -> list[list[int]]:
        return [[shop, movie] for _, shop, movie in self.rented[:5]]

    def f(self, shop: int, movie: int) -> int:
        return shop << 30 | movie


# Your MovieRentingSystem object will be instantiated and called as such:
# obj = MovieRentingSystem(n, entries)
# param_1 = obj.search(movie)
# obj.rent(shop,movie)
# obj.drop(shop,movie)
# param_4 = obj.report()
