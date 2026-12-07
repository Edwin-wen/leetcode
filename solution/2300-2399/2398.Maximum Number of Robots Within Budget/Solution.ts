// ============================================================================
// 2398. 预算内的最多机器人数目 - 方法一：双指针 + 单调队列
// 【题目描述】
// 你有 n 个机器人，给你两个下标从 0 开始的整数数组 chargeTimes 和 runningCosts ，两者长度都为 n 。第 i 个机器人充电时间为 chargeTimes[i] 单位时间，花费 runningCosts[i] 单位时间运行。再给你一个整数 budget 。
//
// 运行 k 个机器人 总开销 是 max(chargeTimes) + k * sum(runningCosts) ，其中 max(chargeTimes) 是这 k 个机器人中最大充电时间，sum(runningCosts) 是这 k 个机器人的运行时间之和。
//
// 请你返回在 不超过 budget 的前提下，你 最多 可以运行的 连续 的机器人数目为多少。
//
// 示例 1：
//
// 输入：chargeTimes = [3,6,1,3,4], runningCosts = [2,1,3,4,5], budget = 25
// 输出：3
// 解释：
// 可以在 budget 以内运行所有单个机器人或者连续运行 2 个机器人。
// 选择前 3 个机器人，可以得到答案最大值 3 。总开销是 max(3,6,1) + 3 * sum(2,1,3) = 6 + 3 * 6 = 24 ，小于 25 。
// 可以看出无法在 budget 以内连续运行超过 3 个机器人，所以我们返回 3 。
//
// 示例 2：
//
// 输入：chargeTimes = [11,12,19], runningCosts = [10,8,7], budget = 19
// 输出：0
// 解释：即使运行任何一个单个机器人，还是会超出 budget，所以我们返回 0 。
//
// 提示：
//
// - chargeTimes.length == runningCosts.length == n
//
// - 1 <= n <= 5 * 10^4
//
// - 1 <= chargeTimes[i], runningCosts[i] <= 10^5
//
// - 1 <= budget <= 10^15
//
// 【算法思路】
// 连续子数组 [l, r] 的总开销为 max(chargeTimes[l..r]) + (r - l + 1) * sum(runningCosts[l..r])，该开销随区间扩张单调不减，因此可用滑动窗口维护最长合法区间。
// 右指针 r 向右扩张时，累加运行开销 s，并用单调递减双端队列 q 维护窗口内 chargeTimes 的最大值下标；若总开销超过 budget，则不断弹出过期队头并右移左指针 l，每步更新最大窗口长度。
// 【图示推演】
// 以 chargeTimes = [3, 6, 1, 3, 4], runningCosts = [2, 1, 3, 4, 5], budget = 25 为例：
//   r=0: 窗口[0,0], max=3, s=2, 开销=3+1*2=5 <= 25   -> ans=1
//   r=1: 窗口[0,1], max=6, s=3, 开销=6+2*3=12 <= 25  -> ans=2
//   r=2: 窗口[0,2], max=6, s=6, 开销=6+3*6=24 <= 25  -> ans=3
//   r=3: 窗口[0,3], max=6, s=10, 开销=46 > 25 -> 收缩 l 至 2，窗口[2,3] 开销=3+2*7=17 <= 25
//   r=4: 窗口[2,4], 开销超预算 -> 收缩至 [3,4]，最终 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队和出队各一次，左右指针均单调右移。
// 空间复杂度：O(n)，单调队列最多存储 n 个下标。
// ============================================================================

function maximumRobots(chargeTimes: number[], runningCosts: number[], budget: number): number {
    const q = new Deque<number>();
    const n = chargeTimes.length;
    let [ans, s] = [0, 0];
    for (let l = 0, r = 0; r < n; ++r) {
        s += runningCosts[r];
        // 维护单调递减双端队列，队头始终为窗口内最大充电时间下标
        while (!q.isEmpty() && chargeTimes[q.backValue()!] <= chargeTimes[r]) {
            q.popBack();
        }
        q.pushBack(r);
        // 窗口总开销超过预算时收缩左端点并同步弹出过期队头
        while (!q.isEmpty() && (r - l + 1) * s + chargeTimes[q.frontValue()!] > budget) {
            if (q.frontValue() === l) {
                q.popFront();
            }
            s -= runningCosts[l++];
        }
        // 更新预算内可连续运行的最多机器人数
        ans = Math.max(ans, r - l + 1);
    }
    return ans;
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
