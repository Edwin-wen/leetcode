// ============================================================================
// 2944. 购买水果需要的最少金币数 - 方法三：动态规划 + 单调队列优化
//
// 【算法思路】
// 方法二在倒序枚举 i 时，每次需要查询区间 [i + 1, 2 * i + 1] 内的最小 DP 值，随着 i 减小，窗口左右边界均单调左移，可用单调递增双端队列 q 优化为 O(1) 均摊查询。
// 倒序遍历 i 从 n 到 1：先弹出队首超出右边界 2 * i + 1 的过期下标；若 i <= (n - 1) / 2 则直接用队首最优值更新 prices[i - 1]；最后维护队列单调递增并将 i 入队。
//
// 【图示推演】
// 以 prices = [1, 10, 1, 1] (n = 4) 为例，倒序维护单调递增队列 q（存 1-based 下标）：
//   i=4: q=[4] (val=1)
//   i=3: prices[2]=1 <= prices[3]=1，弹出 4 -> q=[3] (val=1)
//   i=2: q=[3, 2] (val=1, 10)
//   i=1 (<=1): 队首 3 <= 3 有效，prices[0] += prices[2] = 2 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个下标至多入队、出队各一次。
// 空间复杂度：O(n)，单调队列最多保存 n 个下标。
// ============================================================================

function minimumCoins(prices: number[]): number {
    const n = prices.length;
    const q = new Deque<number>();
    for (let i = n; i; --i) {
        // 弹出队首超出右边界 2*i+1 的过期下标
        while (q.getSize() && q.frontValue()! > i * 2 + 1) {
            q.popFront();
        }
        if (i <= (n - 1) >> 1) {
            // 队首即为区间 [i+1, 2i+1] 内的最小 DP 值，累加到 prices[i-1]
            prices[i - 1] += prices[q.frontValue()! - 1];
        }
        // 维护队列对应的 DP 值单调递增，弹出队尾更劣状态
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
