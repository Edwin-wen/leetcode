// clang-format off
// ============================================================================
// 380. O(1) 时间插入、删除和获取随机元素 - 方法一：哈希表 + 动态数组（尾交换删除）
//
// 【算法思路】
// 为了同时满足 O(1) 插入、O(1) 删除与 O(1) 等概率随机读取，将动态数组 q 与哈希表 d 配合使用：
//   - q 连续存储当前集合中的所有元素，用于 O(1) 按随机下标读取；
//   - d 记录每个元素 val 在数组 q 中对应的下标，用于 O(1) 判重与定位。
// 核心操作：
//   1）insert(val)：若 val 已在 d 中返回 false；否则记录 d[val] = len(q)，并把 val 追加到 q 末尾；
//   2）remove(val)：若 val 不在 d 中返回 false；否则查出下标 i = d[val]，
//      用 q 的末尾元素 last 覆盖 q[i]，并更新 d[last] = i，然后弹出 q 末尾并从 d 中删除 val
//      （注意先更新 d[last] 再删除 val，即使 val 本身就是末尾元素也能正确移除）；
//   3）getRandom()：在 [0, len(q) - 1] 内均匀随机生成一个下标并返回 q[idx]。
//
// 【图示推演】
// 操作序列：insert(10), insert(20), insert(30), remove(10)：
//   三次 insert 后：q = [10, 20, 30], d = {10:0, 20:1, 30:2}
//   remove(10)：查得 i = 0，末尾元素为 30
//     更新 d[30] = 0，覆盖 q[0] = 30 -> q = [30, 20, 30]
//     弹出 q 尾并删除 d[10] -> q = [30, 20], d = {30:0, 20:1}。
//
// 【复杂度分析】
// 时间复杂度：insert、remove、getRandom 均为均摊 O(1)；空间复杂度：O(n)，其中 n 为当前集合元素个数。
// ============================================================================
// clang-format on

class RandomizedSet {
public:
    RandomizedSet() {
    }

    bool insert(int val) {
        if (d.count(val)) {
            return false;
        }
        // 先记录新元素在数组末尾的下标，再压入动态数组 q
        d[val] = q.size();
        q.push_back(val);
        return true;
    }

    bool remove(int val) {
        if (!d.count(val)) {
            return false;
        }
        // 获取待删元素下标 i，将末尾元素换到位置 i 以实现 O(1) 删除
        int i = d[val];
        d[q.back()] = i;
        q[i] = q.back();
        // 弹出数组末尾并删除 val 映射；先更新 d[q.back()] 再擦除 val 可兼容删除尾元素本身
        q.pop_back();
        d.erase(val);
        return true;
    }

    int getRandom() {
        // 对紧凑数组 q 等概率随机选取下标
        return q[rand() % q.size()];
    }

private:
    unordered_map<int, int> d;
    vector<int> q;
};

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet* obj = new RandomizedSet();
 * bool param_1 = obj->insert(val);
 * bool param_2 = obj->remove(val);
 * int param_3 = obj->getRandom();
 */