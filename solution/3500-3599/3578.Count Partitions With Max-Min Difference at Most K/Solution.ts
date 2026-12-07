// ============================================================================
// 3578. 统计极差最大为 K 的分割方式数 - 方法一：动态规划 + 双指针 + 有序集合
//
// 【算法思路】
// 定义 f[r] 表示将前 r 个元素合法分割的方案数，g[r] 为 f[0..r] 的前缀和。
// 使用双指针 [l, r] 维护以 r 结尾的最长合法子段，并借助有序集合动态维护窗口内的最大值与最小值。
// 当窗口极差大于 k 时不断右移左指针 l 并移除 nums[l - 1]，此时最后一段起点可在 [l, r] 任选，故 f[r] = g[r - 1] - g[l - 2]（l >= 2 时）。
//
// 【图示推演】
// 以 nums = [9, 4, 1, 3, 7], k = 4 为例（1-based）：
// 初始: f[0]=1, g[0]=1, l=1
// r=1 (x=9): 窗口[9], l=1 -> f[1]=g[0]=1, g[1]=2
// r=2 (x=4): 9-4=5>4 缩窗至 l=2 [4] -> f[2]=g[1]-g[0]=1, g[2]=3
// r=3 (x=1): 窗口[4,1], l=2 -> f[3]=g[2]-g[0]=2, g[3]=5
// r=4 (x=3): 窗口[4,1,3], l=2 -> f[4]=g[3]-g[0]=4, g[4]=9
// r=5 (x=7): 7-1=6>4 缩窗至 l=4 [3,7] -> f[5]=g[4]-g[2]=6, g[5]=15
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

import { AvlTree } from 'datastructures-js';

function countPartitions(nums: number[], k: number): number {
    const mod = 1_000_000_007;
    const n = nums.length;

    const cnt = new Map<number, number>();
    // 配合哈希计数 Map 与 AvlTree 维护滑动窗口内的有序元素集合
    const st = new AvlTree<number>((a, b) => a - b);

    function insert(x: number) {
        const c = (cnt.get(x) || 0) + 1;
        cnt.set(x, c);
        if (c === 1) {
            st.insert(x);
        }
    }

    function erase(x: number) {
        const c = cnt.get(x)! - 1;
        cnt.set(x, c);
        if (c === 0) {
            st.remove(x);
        }
    }

    const f = Array(n + 1).fill(0);
    const g = Array(n + 1).fill(0);
    f[0] = 1;
    g[0] = 1;

    for (let l = 1, r = 1; r <= n; ++r) {
        const x = nums[r - 1];
        insert(x);

        // 当窗口极差超过 k 时，移除左端元素并右移左指针
        while (st.max()!.getValue() - st.min()!.getValue() > k) {
            erase(nums[l - 1]);
            l++;
        }

        // 利用前缀和数组 g 在 O(1) 时间内计算 f[r] = sum(f[l-1..r-1])
        f[r] = (g[r - 1] - (l >= 2 ? g[l - 2] : 0) + mod) % mod;
        // 更新前缀和数组 g[r]
        g[r] = (g[r - 1] + f[r]) % mod;
    }

    return f[n];
}
