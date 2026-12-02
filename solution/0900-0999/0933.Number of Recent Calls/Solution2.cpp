// clang-format off
// ============================================================================
// 933. 最近的请求次数 - 方法二：二分查找
//
// 【算法思路】
// 因为时间戳 t 严格单调递增，若将历次请求的时间戳顺序保存在线性数组 s 中，则 s 天然有序。
// 每次调用 ping(t) 时，先将 t 追加到数组末尾，再在有序数组 s 中二分查找第一个大于等于 t - 3000 的下标 idx（lower_bound）。
// 下标 idx 及其之后的所有元素都落在闭区间 [t - 3000, t] 内，因此总长度减去 idx 即为所求请求次数。
//
// 【图示推演】
// 假设已有历史数组 s = [1, 100, 3001]，此时调用 ping(3002)：
//   1. 追加 3002 ──> s = [1, 100, 3001, 3002], 长度为 4
//   2. 二分查找下界 target = 3002 - 3000 = 2：
//      s[0]=1 < 2, s[1]=100 >= 2 ──> lower_bound 下标 idx = 1
//   3. 有效后缀长度 = 4 - 1 = 3（对应请求 100, 3001, 3002）。
//
// 【复杂度分析】
// 时间复杂度：每次查询 O(log n)，其中 n 为累计调用 ping 的总次数；空间复杂度：O(n)，保存历史所有请求时间戳。
// ============================================================================
// clang-format on

class RecentCounter {
public:
    // 有序数组 s 按时间递增顺序保存历次请求时间戳
    vector<int> s;

    RecentCounter() {
    }

    int ping(int t) {
        // 把新时间戳追加至有序数组尾部
        s.push_back(t);
        // 利用 lower_bound 定位第一个 >= t - 3000 的元素，后缀长度即为答案
        return s.size() - (lower_bound(s.begin(), s.end(), t - 3000) - s.begin());
    }
};

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter* obj = new RecentCounter();
 * int param_1 = obj->ping(t);
 */