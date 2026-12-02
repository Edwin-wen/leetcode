// clang-format off
// ============================================================================
// 2034. 股票价格波动 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 使用哈希表 d 记录每个时间戳 timestamp 对应的最新价格，变量 last 维护出现过的最大时间戳，有序多重集合（或红黑树/TreeMap）ls 维护当前所有有效价格。
// update(timestamp, price) 时，若 timestamp 已存在则先从 ls 中移除其旧价格，再写入新价格并更新 last = max(last, timestamp)。
// current() 直接返回 d[last]；maximum() 与 minimum() 直接取 ls 的最大值与最小值。
//
// 【图示推演】
// 操作序列：update(1,10), update(2,5), update(1,3)：
//   (1,10) -> d={1:10}, ls=[10], last=1
//   (2,5)  -> d={1:10, 2:5}, ls=[5,10], last=2 (current=5, max=10)
//   (1,3)  -> 删旧价10, 插新价3 -> ls=[3,5] (max=5, min=3)
//
// 【复杂度分析】
// 时间复杂度：update 为 O(log n)，current 为 O(1)，maximum/minimum 为 O(1) 或 O(log n)。
// 空间复杂度：O(n)，其中 n 为 update 次数。
// ============================================================================
// clang-format on

class StockPrice {
public:
    StockPrice() {
    }

    void update(int timestamp, int price) {
        if (d.count(timestamp)) {
            // 若该时间戳已有旧记录，仅从 multiset 中删除一个旧价格实例
            ls.erase(ls.find(d[timestamp]));
        }
        d[timestamp] = price;
        ls.insert(price);
        // 更新当前已出现的最大时间戳 last
        last = max(last, timestamp);
    }

    int current() {
        return d[last];
    }

    int maximum() {
        // multiset 末尾元素即为最高价，首元素即为最低价
        return *ls.rbegin();
    }

    int minimum() {
        return *ls.begin();
    }

private:
    unordered_map<int, int> d;
    multiset<int> ls;
    int last = 0;
};

/**
 * Your StockPrice object will be instantiated and called as such:
 * StockPrice* obj = new StockPrice();
 * obj->update(timestamp,price);
 * int param_2 = obj->current();
 * int param_3 = obj->maximum();
 * int param_4 = obj->minimum();
 */