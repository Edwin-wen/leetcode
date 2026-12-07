// ============================================================================
// 2276. 统计区间中的整数数目 - 方法一：线段树（动态开点）
//
// 【题目描述】
// 给你区间的 空 集，请你设计并实现满足要求的数据结构：
//
// - 新增：添加一个区间到这个区间集合中。
//
// - 统计：计算出现在 至少一个 区间中的整数个数。
//
// 实现 CountIntervals 类：
//
// - CountIntervals() 使用区间的空集初始化对象
//
// - void add(int left, int right) 添加区间 [left, right] 到区间集合之中。
//
// - int count() 返回出现在 至少一个 区间中的整数个数。
//
// 注意：区间 [left, right] 表示满足 left <= x <= right 的所有整数 x 。
//
// 示例 1：
//
// 输入
// ["CountIntervals", "add", "add", "count", "add", "count"]
// [[], [2, 3], [7, 10], [], [5, 8], []]
// 输出
// [null, null, null, 6, null, 8]
//
// 解释
// CountIntervals countIntervals = new CountIntervals(); // 用一个区间空集初始化对象
// countIntervals.add(2, 3); // 将 [2, 3] 添加到区间集合中
// countIntervals.add(7, 10); // 将 [7, 10] 添加到区间集合中
// countIntervals.count(); // 返回 6
//  // 整数 2 和 3 出现在区间 [2, 3] 中
//  // 整数 7、8、9、10 出现在区间 [7, 10] 中
// countIntervals.add(5, 8); // 将 [5, 8] 添加到区间集合中
// countIntervals.count(); // 返回 8
//  // 整数 2 和 3 出现在区间 [2, 3] 中
//  // 整数 5 和 6 出现在区间 [5, 8] 中
//  // 整数 7 和 8 出现在区间 [5, 8] 和区间 [7, 10] 中
//  // 整数 9 和 10 出现在区间 [7, 10] 中
//
// 提示：
//
// - 1 <= left <= right <= 10^9
//
// - 最多调用 add 和 count 方法 总计 10^5 次
//
// - 调用 count 方法至少一次
//
// 【算法思路】
// 坐标范围高达 [1, 10^9]，无法预先建树，采用动态开点线段树按需创建子节点。
// 每个节点维护所辖区间 [l, r] 内已被覆盖的整数个数 v，以及区间全覆盖懒标记 add。
// add(left, right) 将区间 [left, right] 标记为全覆盖（v = r - l + 1）并在递归访问子节点前通过 pushdown 动态开点及下传懒标记；count() 直接查询根节点覆盖总数。
//
// 【图示推演】
// 操作序列：add(2,3), add(7,10), count(), add(5,8), count()：
//   add(2,3)  -> [2,3] 覆盖数 = 2，根 v = 2
//   add(7,10) -> [7,10] 覆盖数 = 4，根 v = 6 -> count() 返回 6
//   add(5,8)  -> [5,6] 新增 2，[7,8] 已覆盖不重复计 -> 根 v = 8 -> count() 返回 8
//
// 【复杂度分析】
// 时间复杂度：单次 add 为 O(log n)，单次 count 为 O(1) 或 O(log n)，其中 n = 10^9 为值域范围。
// 空间复杂度：O(m log n)，其中 m 为 add 操作次数，每次最多动态创建 O(log n) 个节点。
//
// 【语言实现说明】
// 本实现将动态开点线段树直接封装在 CountIntervals 节点中，利用 sum == end - start + 1 进行满覆盖剪枝，省去了显式懒标记。
// ============================================================================

class CountIntervals {
    left: null | CountIntervals;
    right: null | CountIntervals;
    start: number;
    end: number;
    sum: number;
    constructor(start: number = 0, end: number = 10 ** 9) {
        this.left = null;
        this.right = null;
        this.start = start;
        this.end = end;
        this.sum = 0;
    }

    add(left: number, right: number): void {
        // 剪枝：当前区间已全部覆盖，无需继续递归
        if (this.sum == this.end - this.start + 1) return;
        // 当前节点区间完全被 [left, right] 包含，直接标记为全覆盖
        if (left <= this.start && right >= this.end) {
            this.sum = this.end - this.start + 1;
            return;
        }
        let mid = (this.start + this.end) >> 1;
        if (!this.left) this.left = new CountIntervals(this.start, mid);
        if (!this.right) this.right = new CountIntervals(mid + 1, this.end);
        if (left <= mid) this.left.add(left, right);
        if (right > mid) this.right.add(left, right);
        // 向上汇总左右子区间的已覆盖整数总数
        this.sum = this.left.sum + this.right.sum;
    }

    count(): number {
        return this.sum;
    }
}

/**
 * Your CountIntervals object will be instantiated and called as such:
 * var obj = new CountIntervals()
 * obj.add(left,right)
 * var param_2 = obj.count()
 */
