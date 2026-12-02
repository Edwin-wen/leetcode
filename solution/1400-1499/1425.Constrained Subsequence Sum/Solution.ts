// ============================================================================
// 1425. 带限制的子序列和 - 方法一：动态规划 + 单调队列
// 【算法思路】
// 定义 f[i] 表示以 nums[i] 结尾的合法非空子序列的最大元素和，转移方程为 f[i] = nums[i] + max(0, max_{i-k <= j < i} f[j])，允许不接任何前缀而单独以 nums[i] 开头。
// 直接枚举窗口 [i - k, i - 1] 会导致 O(n * k) 超时，因此使用单调递减双端队列 q 维护滑动窗口内 f 值的候选下标（队首对应当前窗口内最大的 f 值）。
// 遍历下标 i：先从队首弹出超出距离限制 (i - q.front() > k) 的过期下标；用队首计算 f[i] 并更新全局最大值 ans；再从队尾弹出所有 f 值不大于 f[i] 的下标以维持单调递减性，最后将 i 入队。
// 【图示推演】
// nums = [10, 2, -10, 5, 20], k = 2, 初始哨兵 q=[0], f[0]=0
// i=0 (10):  f[0]=10, ans=10, q=[0]
// i=1 (2):   f[1]=10+2=12, ans=12, 弹出 0 -> q=[1]
// i=2 (-10): f[2]=12-10=2, ans=12 -> q=[1, 2]
// i=3 (5):   f[3]=12+5=17, ans=17, 弹出 2,1 -> q=[3]
// i=4 (20):  f[4]=17+20=37, ans=37 -> 返回 37
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队和出队各一次。
// 空间复杂度：O(n)，用于存储 DP 数组 f 和单调队列 q。
// ============================================================================

function constrainedSubsetSum(nums: number[], k: number): number {
    const q = new Deque<number>();
    const n = nums.length;
    q.pushBack(0);
    let ans = nums[0];
    const f: number[] = Array(n).fill(0);
    for (let i = 0; i < n; ++i) {
        // 从队首移除距离超过 k 的过期下标
        while (i - q.frontValue()! > k) {
            q.popFront();
        }
        // 以队首最大 f 值为前驱（若为负则取 0）更新 f[i]
        f[i] = Math.max(0, f[q.frontValue()!]!) + nums[i];
        ans = Math.max(ans, f[i]);
        // 弹出队尾不大于 f[i] 的下标，保持单调递减
        while (!q.isEmpty() && f[q.backValue()!]! <= f[i]) {
            q.popBack();
        }
        q.pushBack(i);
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
