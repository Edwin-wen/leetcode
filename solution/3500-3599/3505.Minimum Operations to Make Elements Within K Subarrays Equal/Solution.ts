// ============================================================================
// 3505. 使 K 个子数组内元素相等的最少操作数 - 方法一：有序集合（对顶结构） + 动态规划
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 x 和 k。你可以执行以下操作任意次（包括零次）：
//
// - 将 nums 中的任意一个元素加 1 或减 1。
//
// 返回为了使 nums 中 至少 包含 k 个长度 恰好 为 x 的不重叠子数组（每个子数组中的所有元素都相等）所需要的 最少 操作数。
//
// 子数组 是数组中连续、非空的一段元素。
//
// 示例 1：
//
// 输入： nums = [5,-2,1,3,7,3,6,4,-1], x = 3, k = 2
//
// 输出： 8
//
// 解释：
//
// - 进行 3 次操作，将 nums[1] 加 3；进行 2 次操作，将 nums[3] 减 2。得到的数组为 [5, 1, 1, 1, 7, 3, 6, 4, -1]。
//
// - 进行 1 次操作，将 nums[5] 加 1；进行 2 次操作，将 nums[6] 减 2。得到的数组为 [5, 1, 1, 1, 7, 4, 4, 4, -1]。
//
// - 现在，子数组 [1, 1, 1]（下标 1 到 3）和 [4, 4, 4]（下标 5 到 7）中的所有元素都相等。总共进行了 8 次操作，因此输出为 8。
//
// 示例 2：
//
// 输入： nums = [9,-2,-2,-2,1,5], x = 2, k = 2
//
// 输出： 3
//
// 解释：
//
// - 进行 3 次操作，将 nums[4] 减 3。得到的数组为 [9, -2, -2, -2, -2, 5]。
//
// - 现在，子数组 [-2, -2]（下标 1 到 2）和 [-2, -2]（下标 3 到 4）中的所有元素都相等。总共进行了 3 次操作，因此输出为 3。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - -10^6 <= nums[i] <= 10^6
//
// - 2 <= x <= nums.length
//
// - 1 <= k <= 15
//
// - 2 <= k * x <= nums.length
//
// 【算法思路】
// 将长度为 x 的子数组变为所有元素相等，最少操作数是将所有元素变为该子数组的中位数 mid，代价为 |l| * mid - s1 + s2 - |r| * mid。
// 设计 MedianCost 数据结构，用两个有序多重集合 l（较小一半，元素和 s1）与 r（较大一半，元素和 s2）维护大小为 x 的滑动窗口，始终保持 0 <= |l| - |r| <= 1，使 l 的最大值即为中位数，从而 O(log x) 增删元素、O(1) 查询当前窗口代价 w。
// 随后用动态规划求解选 k 个不重叠长度为 x 子数组的最小总代价：f[i][j] 表示前 i 个元素选出 j 个子数组的最小操作数，转移为 f[i][j] = min(f[i-1][j], f[i-x][j-1] + w)，最终返回 f[n][k]。
// 【图示推演】
// 以 nums = [5, -2, 1, 3, 7, 3, 6, 4, -1], x = 3, k = 2 为例：
//   滑动窗口求各长度为 3 子数组变为中位数的最小代价 w：
//     [5,-2,1]  mid=1 -> w=7;   [-2,1,3] mid=1 -> w=5
//     [1,3,7]   mid=3 -> w=6;   [3,7,3]  mid=3 -> w=4
//     [7,3,6]   mid=6 -> w=4;   [3,6,4]  mid=4 -> w=3
//   DP 选 2 个不重叠窗口：选 [-2,1,3](w=5) 与 [3,6,4](w=3) -> 总代价 5 + 3 = 8。
// 【复杂度分析】
// 时间复杂度：O(n * (log x + k))，其中 n 为数组长度，滑动窗口维护耗时 O(n log x)，DP 转移耗时 O(n * k)。
// 空间复杂度：O(n * k + x)，用于存储 DP 表 f 与滑动窗口有序集合。
//
// 【语言实现说明】
// TypeScript 版本手写了带计数的 Treap（平衡二叉搜索树）替代有序多重集合，实现 O(log x) 的插入、删除及极值查询。
// ============================================================================

class Node {
    key: number;
    pri: number;
    cnt: number;
    left: Node | null = null;
    right: Node | null = null;

    constructor(key: number) {
        this.key = key;
        this.pri = Math.random();
        this.cnt = 1;
    }
}

class Treap {
    root: Node | null = null;

    rotateRight(o: Node): Node {
        const p = o.left!;
        o.left = p.right;
        p.right = o;
        return p;
    }

    rotateLeft(o: Node): Node {
        const p = o.right!;
        o.right = p.left;
        p.left = o;
        return p;
    }

    merge(a: Node | null, b: Node | null): Node | null {
        if (!a) return b;
        if (!b) return a;
        if (a.pri > b.pri) {
            a.right = this.merge(a.right, b);
            return a;
        }
        b.left = this.merge(a, b.left);
        return b;
    }

    insert(o: Node | null, x: number): Node {
        if (!o) return new Node(x);

        if (x === o.key) {
            o.cnt++;
        } else if (x < o.key) {
            o.left = this.insert(o.left, x);
            if (o.left.pri > o.pri) {
                o = this.rotateRight(o);
            }
        } else {
            o.right = this.insert(o.right, x);
            if (o.right.pri > o.pri) {
                o = this.rotateLeft(o);
            }
        }
        return o;
    }

    erase(o: Node | null, x: number): Node | null {
        if (!o) return null;

        if (x < o.key) {
            o.left = this.erase(o.left, x);
        } else if (x > o.key) {
            o.right = this.erase(o.right, x);
        } else {
            if (o.cnt > 1) {
                o.cnt--;
            } else {
                return this.merge(o.left, o.right);
            }
        }
        return o;
    }

    add(x: number): void {
        this.root = this.insert(this.root, x);
    }

    remove(x: number): void {
        this.root = this.erase(this.root, x);
    }

    contains(x: number): boolean {
        let o = this.root;
        while (o) {
            if (x === o.key) return true;
            o = x < o.key ? o.left : o.right;
        }
        return false;
    }

    first(): number {
        let o = this.root!;
        while (o.left) o = o.left;
        return o.key;
    }

    last(): number {
        let o = this.root!;
        while (o.right) o = o.right;
        return o.key;
    }
}

class MedianCost {
    l = new Treap();
    r = new Treap();
    n1 = 0;
    n2 = 0;
    s1 = 0;
    s2 = 0;

    // 调整两个 Treap 的元素个数，保持 0 <= n1 - n2 <= 1 以维护中位数
    adjust(): void {
        while (this.n1 - this.n2 > 1) {
            const x = this.l.last();
            this.l.remove(x);
            this.n1--;
            this.s1 -= x;

            this.r.add(x);
            this.n2++;
            this.s2 += x;
        }

        while (this.n2 > this.n1) {
            const x = this.r.first();
            this.r.remove(x);
            this.n2--;
            this.s2 -= x;

            this.l.add(x);
            this.n1++;
            this.s1 += x;
        }
    }

    add(x: number): void {
        this.r.add(x);
        this.n2++;
        this.s2 += x;

        const y = this.r.first();
        this.r.remove(y);
        this.n2--;
        this.s2 -= y;

        this.l.add(y);
        this.n1++;
        this.s1 += y;

        this.adjust();
    }

    remove(x: number): void {
        if (this.l.contains(x)) {
            this.l.remove(x);
            this.n1--;
            this.s1 -= x;
        } else {
            this.r.remove(x);
            this.n2--;
            this.s2 -= x;
        }
        this.adjust();
    }

    query(): number {
        const mid = this.l.last();
        // 利用左右两半的元素个数与元素和 O(1) 计算当前窗口代价
        return this.n1 * mid - this.s1 + this.s2 - this.n2 * mid;
    }
}

function minOperations(nums: number[], x: number, k: number): number {
    const n = nums.length;
    const INF = Number.MAX_SAFE_INTEGER;

    const f: number[][] = Array.from({ length: n + 1 }, () => new Array(k + 1).fill(INF));
    f[0][0] = 0;

    const mc = new MedianCost();

    for (let i = 1; i <= n; i++) {
        mc.add(nums[i - 1]);
        const w = mc.query();

        for (let j = 0; j <= k; j++) {
            f[i][j] = f[i - 1][j];
            if (j > 0 && i >= x) {
                // DP 转移：取不选当前窗口与选 [i-x..i-1] 为第 j 个子数组的较小值
                f[i][j] = Math.min(f[i][j], f[i - x][j - 1] + w);
            }
        }

        if (i >= x) {
            mc.remove(nums[i - x]);
        }
    }

    return f[n][k];
}
