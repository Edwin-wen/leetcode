// clang-format off
// ============================================================================
// 2102. 序列顺序查询 - 方法一：有序集合（顺序统计树）
//
// 【题目描述】
// 一个观光景点由它的名字 name 和景点评分 score 组成，其中 name 是所有观光景点中 唯一 的字符串，score 是一个整数。景点按照最好到最坏排序。景点评分 越高 ，这个景点越好。如果有两个景点的评分一样，那么 字典序较小 的景点更好。
//
// 你需要搭建一个系统，查询景点的排名。初始时系统里没有任何景点。这个系统支持：
//
// - 添加 景点，每次添加 一个 景点。
//
// - 查询 已经添加景点中第 i 好 的景点，其中 i 是系统目前位置查询的次数（包括当前这一次）。
//
// - 比方说，如果系统正在进行第 4 次查询，那么需要返回所有已经添加景点中第 4 好的。
//
// 注意，测试数据保证 任意查询时刻 ，查询次数都 不超过 系统中景点的数目。
//
// 请你实现 SORTracker 类：
//
// - SORTracker() 初始化系统。
//
// - void add(string name, int score) 向系统中添加一个名为 name 评分为 score 的景点。
//
// - string get() 查询第 i 好的景点，其中 i 是目前系统查询的次数（包括当前这次查询）。
//
// 示例：
//
// 输入：
// ["SORTracker", "add", "add", "get", "add", "get", "add", "get", "add", "get", "add", "get", "get"]
// [[], ["bradford", 2], ["branford", 3], [], ["alps", 2], [], ["orland", 2], [], ["orlando", 3], [], ["alpine", 2], [], []]
// 输出：
// [null, null, null, "branford", null, "alps", null, "bradford", null, "bradford", null, "bradford", "orland"]
//
// 解释：
// SORTracker tracker = new SORTracker(); // 初始化系统
// tracker.add("bradford", 2); // 添加 name="bradford" 且 score=2 的景点。
// tracker.add("branford", 3); // 添加 name="branford" 且 score=3 的景点。
// tracker.get(); // 从好到坏的景点为：branford ，bradford 。
//  // 注意到 branford 比 bradford 好，因为它的 评分更高 (3 > 2) 。
//  // 这是第 1 次调用 get() ，所以返回最好的景点："branford" 。
// tracker.add("alps", 2); // 添加 name="alps" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, alps, bradford 。
//  // 注意 alps 比 bradford 好，虽然它们评分相同，都为 2 。
//  // 这是因为 "alps" 字典序 比 "bradford" 小。
//  // 返回第 2 好的地点 "alps" ，因为当前为第 2 次调用 get() 。
// tracker.add("orland", 2); // 添加 name="orland" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, alps, bradford, orland 。
//  // 返回 "bradford" ，因为当前为第 3 次调用 get() 。
// tracker.add("orlando", 3); // 添加 name="orlando" 且 score=3 的景点。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alps, bradford, orland 。
//  // 返回 "bradford".
// tracker.add("alpine", 2); // 添加 name="alpine" 且 score=2 的景点。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alpine, alps, bradford, orland 。
//  // 返回 "bradford" 。
// tracker.get(); // 从好到坏的景点为：branford, orlando, alpine, alps, bradford, orland 。
//  // 返回 "orland" 。
//
// 提示：
//
// - name 只包含小写英文字母，且每个景点名字互不相同。
//
// - 1 <= name.length <= 10
//
// - 1 <= score <= 10^5
//
// - 任意时刻，调用 get 的次数都不超过调用 add 的次数。
//
// - 总共 调用 add 和 get 不超过 4 * 10^4
//
// 【算法思路】
// 1. 景点排序规则为「评分高者优先，同分名字字典序小者优先」，将 (-score, name) 作为排序键即可直接按升序排列，从好到坏依次存放。
// 2. 使用支持按排名（下标）O(log n) 查询的有序集合（C++ pb_ds 红黑树 / Python SortedList）维护所有已添加景点，并用计数器 i 记录当前查询次数（初始 -1）。
// 3. add 时插入 (-score, name)；get 时先将 i 自增 1，再直接返回有序集合中第 i 个元素的景点名。
//
// 【图示推演】
// add(「bradford」, 2) -> [(-2, 「bradford」)]
// add(「branford」, 3) -> [(-3, 「branford」), (-2, 「bradford」)]
// get() (i=0) -> 「branford」
// add(「alps」, 2)     -> [(-3, 「branford」), (-2, 「alps」), (-2, 「bradford」)]
// get() (i=1) -> 「alps」
//
// 【复杂度分析】
// 时间复杂度：单次 add 与 get 均为 O(log n)，其中 n 为已添加景点数。
// 空间复杂度：O(n)，有序集合存储全部已添加景点。
// ============================================================================
// clang-format on

#include <ext/pb_ds/assoc_container.hpp>
#include <ext/pb_ds/hash_policy.hpp>
using namespace __gnu_pbds;

template <class T>
// 使用 GNU pb_ds 红黑树实现支持按排名查询的顺序统计树
using ordered_set = tree<T, null_type, less<T>, rb_tree_tag, tree_order_statistics_node_update>;

class SORTracker {
public:
    SORTracker() {
    }

    void add(string name, int score) {
        // 将 (-score, name) 插入有序集合，按评分降序、名字升序排列
        st.insert({-score, name});
    }

    string get() {
        // 查询次数递增，O(log n) 定位第 i 好的景点名
        return st.find_by_order(++i)->second;
    }

private:
    ordered_set<pair<int, string>> st;
    int i = -1;
};

/**
 * Your SORTracker object will be instantiated and called as such:
 * SORTracker* obj = new SORTracker();
 * obj->add(name,score);
 * string param_2 = obj->get();
 */