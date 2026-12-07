// ============================================================================
// 2969. 购买水果需要的最少金币数 II - 方法一：动态规划 + 单调队列优化
//
// 【算法思路】
// 定义 f[i] 表示从第 i 个水果开始（1-indexed）买完第 i..n 个水果的最少金币数，状态转移为 f[i] = prices[i - 1] + min(f[j])，其中 j ∈ [i + 1, 2i + 1]（当 2i >= n 时无需再买后续水果，直接取 prices[i - 1]）。
// 从后往前倒序计算 f[i] 并原地复用 prices[i - 1] 存储结果；随着 i 减小，转移窗口右边界 2i + 1 单调左移。
// 使用单调递增双端队列 q 维护窗口内下标：先从队首弹出 > 2i + 1 的过期下标，再用队首最小值更新 prices[i - 1]，最后维护队尾单调性并入队 i。
//
// 【图示推演】
// 以 prices = [3, 1, 2], n = 3 为例：
//   i=3: 3 > (3-1)/2=1 -> f[3]=2，队列 q=[3(2)]
//   i=2: 2 > 1         -> f[2]=1，弹出队尾 3(2)>=1，队列 q=[2(1)]
//   i=1: 1 <= 1，窗口 [2,3] 队首为 2(1) -> f[1]=3+1=4，队列 q=[2(1), 1(4)]
//   最终返回 prices[0] = 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标最多入队、出队各一次。
// 空间复杂度：O(n)，双端队列最多存储 O(n) 个下标。
// ============================================================================

function minimumCoins(prices: number[]): number {
    const n = prices.length;
    const q = new Deque<number>();
    for (let i = n; i; --i) {
        // 弹出超出转移窗口右边界 2i + 1 的过期队首下标
        while (q.getSize() && q.frontValue()! > i * 2 + 1) {
            q.popFront();
        }
        // 当 2i < n 时，加上队首最小后续代价完成原地 DP 转移
        if (i <= (n - 1) >> 1) {
            prices[i - 1] += prices[q.frontValue()! - 1];
        }
        // 维护单调递增队列，弹出队尾代价 >= 当前值的下标
        while (q.getSize() && prices[q.backValue()! - 1] >= prices[i - 1]) {
            q.popBack();
        }
        q.pushBack(i);
    }
    return prices[0];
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
