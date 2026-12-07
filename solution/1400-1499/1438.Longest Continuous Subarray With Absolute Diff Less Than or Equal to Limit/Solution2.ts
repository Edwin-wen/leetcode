// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法二：二分查找 + 单调队列
// 【题目描述】
// 给你一个整数数组 nums 和一个整数 limit。
//
// 请你返回 最长非空子数组 的长度，要求该 子数组 中 任意两个元素 之间的差的 绝对值 都 小于或等于 limit。
//
// 示例 1：
//
// 输入： nums = [8,2,4,7], limit = 4
//
// 输出： 2
//
// 解释：
//
// 检查所有子数组，计算每个子数组中任意两个元素之间的最大绝对差：
//
// [8] 的最大绝对差为 |8-8| = 0 <= 4。
//
// [8,2] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4] 的最大绝对差为 |8-2| = 6 > 4。
//
// [8,2,4,7] 的最大绝对差为 |8-2| = 6 > 4。
//
// [2] 的最大绝对差为 |2-2| = 0 <= 4。
//
// [2,4] 的最大绝对差为 |4-2| = 2 <= 4。
//
// [2,4,7] 的最大绝对差为 |7-2| = 5 > 4。注意，元素对 (2, 7) 并不相邻，但仍然需要进行比较。
//
// [4] 的最大绝对差为 |4-4| = 0 <= 4。
//
// [4,7] 的最大绝对差为 |7-4| = 3 <= 4。
//
// [7] 的最大绝对差为 |7-7| = 0 <= 4。
//
// 因此，最长子数组的长度为 2。
//
// 示例 2：
//
// 输入： nums = [10,1,2,4,7,2], limit = 5
//
// 输出： 4
//
// 解释：
//
// 子数组 [2,4,7,2] 满足条件，因为其中任意两个元素之间的绝对差都不超过 5，最大绝对差为 |7-2| = 5。
//
// 该子数组无法向左扩展，因为 [1,2,4,7,2] 包含元素对 (1, 7)，其绝对差为 |7-1| = 6 > 5。因此，最长子数组的长度为 4。
//
// 示例 3：
//
// 输入： nums = [4,2,2,2,4,4,2,2], limit = 0
//
// 输出： 3
//
// 解释：
//
// 由于 limit = 0，子数组中任意两个元素都必须相等，因此只有由相同元素连续组成的子数组才满足条件。
//
// 满足条件的最长子数组为 [2,2,2]，长度为 3。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 0 <= limit <= 10^9
//
// 【算法思路】
// 合法子数组长度具有单调性：若存在长度为 k 的合法子数组，则必存在更短的合法子数组，因此可二分答案长度 k。
// 判定函数 check(k) 使用两个单调双端队列分别维护定长 k 滑动窗口的最大值与最小值下标，检查是否存在某窗口满足 max - min <= limit。
// 【图示推演】
// nums = [10, 1, 2, 4, 7, 2], limit = 5, 二分区间 [1, 6]
// mid = 4: 检查长 4 窗口 -> [2, 4, 7, 2] 极差 7 - 2 = 5 <= 5 -> check(4) = true, l = 4
// mid = 5: 检查长 5 窗口 -> [10,1,2,4,7](9), [1,2,4,7,2](6) 均 > 5 -> check(5) = false, r = 4
// 最终返回 l = 4
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

function longestSubarray(nums: number[], limit: number): number {
    const n = nums.length;
    let [l, r] = [0, n];
    const check = (k: number): boolean => {
        const minq = new Deque<number>();
        const maxq = new Deque<number>();
        for (let i = 0; i < n; ++i) {
            // 弹出已滑出长度为 k 窗口的队首元素
            while (!minq.isEmpty() && i - minq.frontValue()! + 1 > k) {
                minq.popFront();
            }
            while (!maxq.isEmpty() && i - maxq.frontValue()! + 1 > k) {
                maxq.popFront();
            }
            // 维护单调递增队列 minq 与单调递减队列 maxq
            while (!minq.isEmpty() && nums[minq.backValue()!] >= nums[i]) {
                minq.popBack();
            }
            while (!maxq.isEmpty() && nums[maxq.backValue()!] <= nums[i]) {
                maxq.popBack();
            }
            minq.pushBack(i);
            maxq.pushBack(i);
            // 窗口满 k 且极差不超过 limit，判定长度 k 可行
            if (i >= k - 1 && nums[maxq.frontValue()!] - nums[minq.frontValue()!] <= limit) {
                return true;
            }
        }
        return false;
    };
    while (l < r) {
        // 上取整二分搜索最大合法子数组长度
        const mid = (l + r + 1) >> 1;
        if (check(mid)) {
            l = mid;
        } else {
            r = mid - 1;
        }
    }
    return l;
}

class Node<T> {
    value: T;
    next: Node<T> | null;
    prev: Node<T> | null;

    constructor(value: T) {
        this.value = value;
        this.next = null;
        this.prev = null;
    }
}

class Deque<T> {
    private front: Node<T> | null;
    private back: Node<T> | null;
    private size: number;

    constructor() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

    pushFront(val: T): void {
        const newNode = new Node(val);
        if (this.isEmpty()) {
            this.front = newNode;
            this.back = newNode;
        } else {
            newNode.next = this.front;
            this.front!.prev = newNode;
            this.front = newNode;
        }
        this.size++;
    }

    pushBack(val: T): void {
        const newNode = new Node(val);
        if (this.isEmpty()) {
            this.front = newNode;
            this.back = newNode;
        } else {
            newNode.prev = this.back;
            this.back!.next = newNode;
            this.back = newNode;
        }
        this.size++;
    }

    popFront(): T | undefined {
        if (this.isEmpty()) {
            return undefined;
        }
        const value = this.front!.value;
        this.front = this.front!.next;
        if (this.front !== null) {
            this.front.prev = null;
        } else {
            this.back = null;
        }
        this.size--;
        return value;
    }

    popBack(): T | undefined {
        if (this.isEmpty()) {
            return undefined;
        }
        const value = this.back!.value;
        this.back = this.back!.prev;
        if (this.back !== null) {
            this.back.next = null;
        } else {
            this.front = null;
        }
        this.size--;
        return value;
    }

    frontValue(): T | undefined {
        return this.front?.value;
    }

    backValue(): T | undefined {
        return this.back?.value;
    }

    getSize(): number {
        return this.size;
    }

    isEmpty(): boolean {
        return this.size === 0;
    }
}
