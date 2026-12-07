// clang-format off
// ============================================================================
// 3829. 设计共享出行系统 - 方法一：有序集合 + 哈希表
//
// 【算法思路】
// 为同时支持「按到达顺序匹配最早的司机与乘客」和「按 riderId 快速取消未匹配乘客」，引入全局自增时间戳 t，用两个有序集合 riders、drivers 分别存储 (t, id)，保证最小元素即为最早到达者。
// 另用哈希表 d 记录 riderId -> t 的映射：添加乘客时双写；匹配时弹出两个有序集合的最小元；取消乘客时通过 d 查到对应时间戳 t 并从 riders 中 O(log n) 移除。
//
// 【图示推演】
// 操作序列示意：
//   addRider(3)  -> t=0: riders={(0,3)}, d={3:0}
//   addDriver(2) -> t=1: drivers={(1,2)}
//   addRider(1)  -> t=2: riders={(0,3),(2,1)}, d={3:0,1:2}
//   match()      -> 弹出 drivers 最小元 (1,2) 与 riders 最小元 (0,3) -> 返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：addRider、addDriver、matchDriverWithRider、cancelRider 均为 O(log n)，其中 n 为当前系统中的乘客或司机数。
// - 空间复杂度：O(n)，用于存储有序集合与哈希表。
// ============================================================================
// clang-format on

class RideSharingSystem {
private:
    int t;
    set<pair<int, int>> riders;
    set<pair<int, int>> drivers;
    unordered_map<int, int> d;

public:
    RideSharingSystem() {
        t = 0;
    }

    void addRider(int riderId) {
        // 记录乘客到达时间戳并插入有序集合 riders
        d[riderId] = t;
        riders.insert({t, riderId});
        t++;
    }

    void addDriver(int driverId) {
        drivers.insert({t, driverId});
        t++;
    }

    vector<int> matchDriverWithRider() {
        if (riders.empty() || drivers.empty()) {
            return {-1, -1};
        }
        // 取出并移除最早到达的司机与乘客（有序集合首元素）
        int driverId = drivers.begin()->second;
        int riderId = riders.begin()->second;
        drivers.erase(drivers.begin());
        riders.erase(riders.begin());
        return {driverId, riderId};
    }

    void cancelRider(int riderId) {
        auto it = d.find(riderId);
        if (it != d.end()) {
            // 通过哈希表定位时间戳，从有序集合中移除该乘客
            riders.erase({it->second, riderId});
        }
    }
};

/**
 * Your RideSharingSystem object will be instantiated and called as such:
 * RideSharingSystem* obj = new RideSharingSystem();
 * obj->addRider(riderId);
 * obj->addDriver(driverId);
 * vector<int> param_3 = obj->matchDriverWithRider();
 * obj->cancelRider(riderId);
 */
