// clang-format off
// ============================================================================
// 635. 设计日志存储系统 - 方法一：字符串比较
//
// 【算法思路】
// 日志时间戳固定为 YYYY:MM:DD:HH:MM:SS（共 19 位定长、补零对齐），其字典序与时间先后顺序完全一致。
// 预先将各时间粒度映射到对应的前缀截断长度（Year->4, Month->7, Day->10, Hour->13, Minute->16, Second->19）。put 直接追加记录；retrieve 时只需按粒度截取 start、end 及每条日志的前缀，判断 start[:i] <= ts[:i] <= end[:i] 即可。
//
// 【图示推演】
// 日志: id=1 「2017:01:01:23:59:59」, id=2 「2017:01:02:00:00:00」
// retrieve(「2017:01:01:00:00:00」, 「2017:01:01:23:59:59」, 「Day」):
//   granularity=「Day」 -> 截断长度 i = 10
//   区间前缀: [「2017:01:01」, 「2017:01:01」]
//   id=1 前缀 「2017:01:01」 命中; id=2 前缀 「2017:01:02」 越界 => 返回 [1]
//
// 【复杂度分析】
// 时间复杂度：put 为 O(1)，retrieve 为 O(n)；空间复杂度 O(n)，其中 n 为日志条数。
// ============================================================================
// clang-format on

class LogSystem {
public:
    LogSystem() {
        // 建立时间粒度到定长时间戳前缀长度的映射表
        d["Year"] = 4;
        d["Month"] = 7;
        d["Day"] = 10;
        d["Hour"] = 13;
        d["Minute"] = 16;
        d["Second"] = 19;
    }

    void put(int id, string timestamp) {
        // 直接将 (id, timestamp) 追加存入日志列表
        logs.push_back({id, timestamp});
    }

    vector<int> retrieve(string start, string end, string granularity) {
        vector<int> ans;
        // 查表获取当前粒度对应的前缀截取长度
        int i = d[granularity];
        auto s = start.substr(0, i);
        auto e = end.substr(0, i);
        for (auto& [id, ts] : logs) {
            auto t = ts.substr(0, i);
            // 截取等长前缀后直接按字典序判断是否落在闭区间 [s, e] 内
            if (s <= t && t <= e) {
                ans.emplace_back(id);
            }
        }
        return ans;
    }

private:
    vector<pair<int, string>> logs;
    unordered_map<string, int> d;
};

/**
 * Your LogSystem object will be instantiated and called as such:
 * LogSystem* obj = new LogSystem();
 * obj->put(id,timestamp);
 * vector<int> param_2 = obj->retrieve(start,end,granularity);
 */