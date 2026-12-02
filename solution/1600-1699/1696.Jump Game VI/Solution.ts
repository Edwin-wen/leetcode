// ============================================================================
// 1696. 跳跃游戏 VI - 方法一：动态规划 + 单调队列优化
// 【算法思路】
// 定义 f[i] 为到达下标 i 时的最大得分，状态转移为 f[i] = nums[i] + max_{i-k <= j < i} f[j]。
// 使用单调递减队列 q 维护窗口 [i-k, i-1] 内的下标：队首超出窗口时出队，队首即为最优前驱；算出 f[i] 后从队尾弹出不大于 f[i] 的下标以保持单调性。
// 【图示推演】
// 以 nums = [1, -1, -2, 4, -7, 3], k = 2 为例：
// i=0: f[0]=1,  q=[0(1)]
// i=1: f[1]=0,  q=[0(1), 1(0)]
// i=2: f[2]=-1, q=[0(1), 1(0), 2(-1)]
// i=3: 0 过期出队 -> f[3]=4+f[1]=4, 弹出 2,1 -> q=[3(4)]
// i=4: f[4]=-3, q=[3(4), 4(-3)]
// i=5: f[5]=3+f[3]=7 -> 返回 7
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(n)，其中 n 为数组长度。
//
// 【语言实现说明】
// TypeScript 无内置双端队列，本实现使用双向链表手写 Deque 类以保证 O(1) 两端入队与出队。
// ============================================================================

function maxResult(nums: number[], k: number): number {
    const n = nums.length;
    const f: number[] = Array(n).fill(0);
    const q = new Deque<number>();
    q.pushBack(0);
    for (let i = 0; i < n; ++i) {
        // 队首下标滑出窗口范围 k 时出队
        if (i - q.frontValue()! > k) {
            q.popFront();
        }
        // 取队首最大 f 值转移得到 f[i]
        f[i] = nums[i] + f[q.frontValue()!];
        // 弹出队尾不大于 f[i] 的下标以保持单调递减
        while (!q.isEmpty() && f[i] >= f[q.backValue()!]) {
            q.popBack();
        }
        q.pushBack(i);
    }
    return f[n - 1];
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
