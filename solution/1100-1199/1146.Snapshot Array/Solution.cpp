// clang-format off
// ============================================================================
// 1146. 快照数组 - 方法一：数组 + 二分查找
// 【算法思路】
// 若每次 snap 都拷贝整个数组会超时超内存；改为对每个下标 index 单独维护一个按快照号递增的修改历史列表 arr[index]，记录二元组 (snap_id, val)。
// set(index, val) 直接在 arr[index] 末尾追加 (当前快照号, val)；snap() 只需将快照号自增 1 并返回旧值；get(index, snap_id) 在 arr[index] 中二分查找第一个快照号严格大于 snap_id 的位置，其前一个记录即为 snap_id 时刻的最新值（若不存在则返回初始值 0）。
// 【图示推演】
// 操作序列：set(0,5) -> snap()=0 -> set(0,6) -> get(0,0)
// arr[0] 修改历史：[(0, 5), (1, 6)]
// get(0, 0): 二分找第一个 snap_id > 0 的位置 idx=1 -> 取前一项 idx-1=0 -> 返回 5
// 【复杂度分析】
// 时间复杂度：set 与 snap 均为 O(1)，get 为 O(log S)，其中 S 为该下标的修改次数。
// 空间复杂度：O(length + Q)，其中 Q 为 set 调用总次数。
// ============================================================================
// clang-format on

class SnapshotArray {
public:
    SnapshotArray(int length) {
        arr.resize(length);
    }

    void set(int index, int val) {
        // 追加当前快照号与新值到 index 的修改历史
        arr[index].emplace_back(i, val);
    }

    int snap() {
        // 递增快照号并返回本次快照编号
        return i++;
    }

    int get(int index, int snap_id) {
        // 二分查找第一个快照号大于 snap_id 的记录，前一位即为目标值
        auto it = upper_bound(arr[index].begin(), arr[index].end(), make_pair(snap_id, INT_MAX));
        return it == arr[index].begin() ? 0 : prev(it)->second;
    }

private:
    vector<vector<pair<int, int>>> arr;
    int i = 0;
};

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray* obj = new SnapshotArray(length);
 * obj->set(index,val);
 * int param_2 = obj->snap();
 * int param_3 = obj->get(index,snap_id);
 */