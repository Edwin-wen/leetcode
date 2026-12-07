// clang-format off
// ============================================================================
// 1146. 快照数组 - 方法一：数组 + 二分查找
// 【题目描述】
// 实现支持下列接口的「快照数组」- SnapshotArray：
//
// - SnapshotArray(int length) - 初始化一个与指定长度相等的 类数组 的数据结构。初始时，每个元素都等于 0。
//
// - void set(index, val) - 会将指定索引 index 处的元素设置为 val。
//
// - int snap() - 获取该数组的快照，并返回快照的编号 snap_id（快照号是调用 snap() 的总次数减去 1）。
//
// - int get(index, snap_id) - 根据指定的 snap_id 选择快照，并返回该快照指定索引 index 的值。
//
// 示例：
//
// 输入：["SnapshotArray","set","snap","set","get"]
// [[3],[0,5],[],[0,6],[0,0]]
// 输出：[null,null,0,null,5]
// 解释：
// SnapshotArray snapshotArr = new SnapshotArray(3); // 初始化一个长度为 3 的快照数组
// snapshotArr.set(0,5); // 令 array[0] = 5
// snapshotArr.snap(); // 获取快照，返回 snap_id = 0
// snapshotArr.set(0,6);
// snapshotArr.get(0,0); // 获取 snap_id = 0 的快照中 array[0] 的值，返回 5
//
// 提示：
//
// - 1 <= length <= 50000
//
// - 题目最多进行50000 次set，snap，和 get的调用 。
//
// - 0 <= index < length
//
// - 0 <= snap_id < 我们调用 snap() 的总次数
//
// - 0 <= val <= 10^9
//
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
    private List<int[]>[] arr;
    private int idx;

    public SnapshotArray(int length) {
        arr = new List[length];
        Arrays.setAll(arr, k -> new ArrayList<>());
    }

    public void set(int index, int val) {
        // 向 index 的历史列表追加 (当前快照号, val)
        arr[index].add(new int[] {idx, val});
    }

    public int snap() {
        return idx++;
    }

    public int get(int index, int snap_id) {
        int l = 0, r = arr[index].size();
        // 二分查找第一个快照号严格大于 snap_id 的位置 l
        while (l < r) {
            int mid = (l + r) >> 1;
            if (arr[index].get(mid)[0] > snap_id) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        --l;
        // 回退一位得到 <= snap_id 的最后一次修改，无记录则返回 0
        return l < 0 ? 0 : arr[index].get(l)[1];
    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * SnapshotArray obj = new SnapshotArray(length);
 * obj.set(index,val);
 * int param_2 = obj.snap();
 * int param_3 = obj.get(index,snap_id);
 */