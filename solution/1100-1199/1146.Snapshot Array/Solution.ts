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

class SnapshotArray {
    private arr: [number, number][][];
    private i: number = 0;
    constructor(length: number) {
        this.arr = Array.from({ length }, () => []);
    }

    set(index: number, val: number): void {
        // 追加 (当前快照号, val) 到 index 的历史记录
        this.arr[index].push([this.i, val]);
    }

    snap(): number {
        return this.i++;
    }

    get(index: number, snap_id: number): number {
        let [l, r] = [0, this.arr[index].length];
        // 二分定位第一个快照号 > snap_id 的位置
        while (l < r) {
            const mid = (l + r) >> 1;
            if (this.arr[index][mid][0] > snap_id) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        --l;
        // 取前一条记录的值，若无历史修改则返回 0
        return l < 0 ? 0 : this.arr[index][l][1];
    }
}

/**
 * Your SnapshotArray object will be instantiated and called as such:
 * var obj = new SnapshotArray(length)
 * obj.set(index,val)
 * var param_2 = obj.snap()
 * var param_3 = obj.get(index,snap_id)
 */
