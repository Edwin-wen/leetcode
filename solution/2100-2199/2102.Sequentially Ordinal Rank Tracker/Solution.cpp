// clang-format off
// ============================================================================
// 2102. 序列顺序查询 - 方法一：有序集合（顺序统计树）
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