// clang-format off
// ============================================================================
// 1912. 设计电影租借系统 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 你有一个电影租借公司和 n 个电影商店。你想要实现一个电影租借系统，它支持查询、预订和返还电影的操作。同时系统还能生成一份当前被借出电影的报告。
//
// 所有电影用二维整数数组 entries 表示，其中 entries[i] = [shop_i, movie_i, price_i] 表示商店 shop_i 有一份电影 movie_i 的拷贝，租借价格为 price_i 。每个商店有 至多一份 编号为 movie_i 的电影拷贝。
//
// 系统需要支持以下操作：
//
// - Search：找到拥有指定电影且 未借出 的商店中 最便宜的 5 个 。商店需要按照 价格 升序排序，如果价格相同，则 shop_i 较小 的商店排在前面。如果查询结果少于 5 个商店，则将它们全部返回。如果查询结果没有任何商店，则返回空列表。
//
// - Rent：从指定商店借出指定电影，题目保证指定电影在指定商店 未借出 。
//
// - Drop：在指定商店返还 之前已借出 的指定电影。
//
// - Report：返回 最便宜的 5 部已借出电影 （可能有重复的电影 ID），将结果用二维列表 res 返回，其中 res[j] = [shop_j, movie_j] 表示第 j 便宜的已借出电影是从商店 shop_j 借出的电影 movie_j 。res 中的电影需要按 价格 升序排序；如果价格相同，则 shop_j 较小 的排在前面；如果仍然相同，则 movie_j 较小 的排在前面。如果当前借出的电影小于 5 部，则将它们全部返回。如果当前没有借出电影，则返回一个空的列表。
//
// 请你实现 MovieRentingSystem 类：
//
// - MovieRentingSystem(int n, int[][] entries) 将 MovieRentingSystem 对象用 n 个商店和 entries 表示的电影列表初始化。
//
// - List<Integer> search(int movie) 如上所述，返回 未借出 指定 movie 的商店列表。
//
// - void rent(int shop, int movie) 从指定商店 shop 借出指定电影 movie 。
//
// - void drop(int shop, int movie) 在指定商店 shop 返还之前借出的电影 movie 。
//
// - List<List<Integer>> report() 如上所述，返回最便宜的 已借出 电影列表。
//
// 注意：测试数据保证 rent 操作中指定商店拥有 未借出 的指定电影，且 drop 操作指定的商店 之前已借出 指定电影。
//
// 示例 1：
//
// 输入：
// ["MovieRentingSystem", "search", "rent", "rent", "report", "drop", "search"]
// [[3, [[0, 1, 5], [0, 2, 6], [0, 3, 7], [1, 1, 4], [1, 2, 7], [2, 1, 5]]], [1], [0, 1], [1, 2], [], [1, 2], [2]]
// 输出：
// [null, [1, 0, 2], null, null, [[0, 1], [1, 2]], null, [0, 1]]
//
// 解释：
// MovieRentingSystem movieRentingSystem = new MovieRentingSystem(3, [[0, 1, 5], [0, 2, 6], [0, 3, 7], [1, 1, 4], [1, 2, 7], [2, 1, 5]]);
// movieRentingSystem.search(1); // 返回 [1, 0, 2] ，商店 1，0 和 2 有未借出的 ID 为 1 的电影。商店 1 最便宜，商店 0 和 2 价格相同，所以按商店编号排序。
// movieRentingSystem.rent(0, 1); // 从商店 0 借出电影 1 。现在商店 0 未借出电影编号为 [2,3] 。
// movieRentingSystem.rent(1, 2); // 从商店 1 借出电影 2 。现在商店 1 未借出的电影编号为 [1] 。
// movieRentingSystem.report(); // 返回 [[0, 1], [1, 2]] 。商店 0 借出的电影 1 最便宜，然后是商店 1 借出的电影 2 。
// movieRentingSystem.drop(1, 2); // 在商店 1 返还电影 2 。现在商店 1 未借出的电影编号为 [1,2] 。
// movieRentingSystem.search(2); // 返回 [0, 1] 。商店 0 和 1 有未借出的 ID 为 2 的电影。商店 0 最便宜，然后是商店 1 。
//
// 提示：
//
// - 1
//
// - 1
//
// - 0
//
// - 1
//
// - 每个商店 至多 有一份电影 movie_i 的拷贝。
//
// - search，rent，drop 和 report 的调用 总共 不超过 10^5 次。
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
    private Map<Integer, TreeSet<int[]>> available = new HashMap<>();
    private Map<Long, Integer> priceMap = new HashMap<>();
    private TreeSet<int[]> rented = new TreeSet<>((a, b) -> {
        if (a[0] != b[0]) {
            return a[0] - b[0];
        }
        if (a[1] != b[1]) {
            return a[1] - b[1];
        }
        return a[2] - b[2];
    });

    public MovieRentingSystem(int n, int[][] entries) {
        for (int[] entry : entries) {
            int shop = entry[0], movie = entry[1], price = entry[2];
            available
                .computeIfAbsent(movie, k -> new TreeSet<>((a, b) -> {
                    if (a[0] != b[0]) {
                        return a[0] - b[0];
                    }
                    return a[1] - b[1];
                }))
                .add(new int[] {price, shop});
            priceMap.put(f(shop, movie), price);
        }
    }

    public List<Integer> search(int movie) {
        List<Integer> res = new ArrayList<>();
        if (!available.containsKey(movie)) {
            return res;
        }
        int cnt = 0;
        // 遍历 TreeSet 取出前 5 家最便宜的未借出商店
        for (int[] item : available.get(movie)) {
            res.add(item[1]);
            if (++cnt == 5) {
                break;
            }
        }
        return res;
    }

    public void rent(int shop, int movie) {
        int price = priceMap.get(f(shop, movie));
        // 借出：将记录从 available 转移到 rented
        available.get(movie).remove(new int[] {price, shop});
        rented.add(new int[] {price, shop, movie});
    }

    public void drop(int shop, int movie) {
        int price = priceMap.get(f(shop, movie));
        // 归还：将记录从 rented 移回 available
        rented.remove(new int[] {price, shop, movie});
        available.get(movie).add(new int[] {price, shop});
    }

    public List<List<Integer>> report() {
        List<List<Integer>> res = new ArrayList<>();
        int cnt = 0;
        for (int[] item : rented) {
            res.add(Arrays.asList(item[1], item[2]));
            if (++cnt == 5) {
                break;
            }
        }
        return res;
    }

    private long f(int shop, int movie) {
        return ((long) shop << 30) | movie;
    }
}

/**
 * Your MovieRentingSystem object will be instantiated and called as such:
 * MovieRentingSystem obj = new MovieRentingSystem(n, entries);
 * List<Integer> param_1 = obj.search(movie);
 * obj.rent(shop,movie);
 * obj.drop(shop,movie);
 * List<List<Integer>> param_4 = obj.report();
 */
