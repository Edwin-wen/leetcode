// clang-format off
// ============================================================================
// 1912. 设计电影租借系统 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 维护三个数据结构：available[movie] 为按 (price, shop) 升序排列的有序集合，存未借出该电影的商店；rented 为按 (price, shop, movie) 升序排列的有序集合，存所有已借出电影；priceMap 将 (shop, movie) 映射为 price，支持 O(1) 获取排序键。
// rent(shop, movie) 查出 price 后，从 available[movie] 删除 (price, shop) 并插入 rented；drop(shop, movie) 执行完全相反的操作。
// search(movie) 与 report() 只需分别取 available[movie] 与 rented 的前 5 个元素即可。
//
// 【图示推演】
// 初始化 entries -> 填充 available[movie] 与 priceMap[(shop,movie)]
// search(m) -> 取 available[m] 前 5 个 shop
// rent(s,m) -> available[m].erase((p,s)), rented.insert((p,s,m))
// drop(s,m) -> rented.erase((p,s,m)), available[m].insert((p,s))
// report()  -> 取 rented 前 5 个 [shop, movie]
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(m log m)，rent/drop 为 O(log m)，search/report 为 O(1)（至多取 5 项），m 为 entries 长度。
// - 空间复杂度：O(m)，存储全部电影拷贝的索引与价格映射。
// ============================================================================
// clang-format on

class MovieRentingSystem {
private:
    unordered_map<int, set<pair<int, int>>> available; // movie -> {(price, shop)}
    unordered_map<long long, int> priceMap;
    set<tuple<int, int, int>> rented; // {(price, shop, movie)}

    long long f(int shop, int movie) {
        // 将 (shop, movie) 位拼接压缩为 64 位整数作为哈希键
        return ((long long) shop << 30) | movie;
    }

public:
    MovieRentingSystem(int n, vector<vector<int>>& entries) {
        for (auto& e : entries) {
            int shop = e[0], movie = e[1], price = e[2];
            available[movie].insert({price, shop});
            priceMap[f(shop, movie)] = price;
        }
    }

    vector<int> search(int movie) {
        vector<int> res;
        if (!available.count(movie)) {
            return res;
        }
        int cnt = 0;
        // 从有序集合 available[movie] 中取最便宜的前 5 家商店
        for (auto& [price, shop] : available[movie]) {
            res.push_back(shop);
            if (++cnt == 5) {
                break;
            }
        }
        return res;
    }

    void rent(int shop, int movie) {
        int price = priceMap[f(shop, movie)];
        // 借出操作：从 available 移出并加入已借出集合 rented
        available[movie].erase({price, shop});
        rented.insert({price, shop, movie});
    }

    void drop(int shop, int movie) {
        int price = priceMap[f(shop, movie)];
        rented.erase({price, shop, movie});
        available[movie].insert({price, shop});
    }

    vector<vector<int>> report() {
        vector<vector<int>> res;
        int cnt = 0;
        for (auto& [price, shop, movie] : rented) {
            res.push_back({shop, movie});
            if (++cnt == 5) {
                break;
            }
        }
        return res;
    }
};

/**
 * Your MovieRentingSystem object will be instantiated and called as such:
 * MovieRentingSystem* obj = new MovieRentingSystem(n, entries);
 * vector<int> param_1 = obj->search(movie);
 * obj->rent(shop,movie);
 * obj->drop(shop,movie);
 * vector<vector<int>> param_4 = obj->report();
 */
