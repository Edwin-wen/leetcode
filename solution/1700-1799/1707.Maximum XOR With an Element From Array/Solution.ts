// ============================================================================
// 1707. 与数组中元素的最大异或值 - 方法一：离线查询 + 0-1 字典树
// 【算法思路】
// 将 nums 升序排列，并将所有查询按上限 m_i 升序离线排序（保留原始查询下标 idx）。
// 按 m_i 从小到大处理每个查询：用指针 j 将所有不超过 m_i 的 nums[j] 插入 0-1 字典树（从第 30 位到第 0 位），再在字典树上贪心优先走与 x_i 当前位相反的分支以最大化异或值；若树为空则返回 -1。
// 【图示推演】
// 以 nums = [0, 1, 2, 3, 4], queries = [[3, 1], [1, 3]] 为例：
// 1. 查询 [3, 1]：插入 <= 1 的 {0, 1} 到 0-1 Trie -> 3(11) 优先走 0 -> 3 XOR 0 = 3
// 2. 查询 [1, 3]：继续插入 <= 3 的 {2, 3} -> 1(01) 优先走 10(2) -> 1 XOR 2 = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + q log q + (n + q) log M)；空间复杂度：O(n log M)，其中 M = max(nums) <= 10^9。
// ============================================================================

class Trie {
    children: (Trie | null)[];

    constructor() {
        this.children = [null, null];
    }

    insert(x: number): void {
        let node: Trie | null = this;
        for (let i = 30; ~i; i--) {
            const v = (x >> i) & 1;
            if (node.children[v] === null) {
                node.children[v] = new Trie();
            }
            node = node.children[v] as Trie;
        }
    }

    search(x: number): number {
        let node: Trie | null = this;
        let ans = 0;
        for (let i = 30; ~i; i--) {
            const v = (x >> i) & 1;
            // 贪心优先走相反比特分支以最大化异或值
            if (node.children[v ^ 1] !== null) {
                ans |= 1 << i;
                node = node.children[v ^ 1] as Trie;
            } else if (node.children[v] !== null) {
                node = node.children[v] as Trie;
            } else {
                return -1;
            }
        }
        return ans;
    }
}

function maximizeXor(nums: number[], queries: number[][]): number[] {
    nums.sort((a, b) => a - b);
    const n = queries.length;
    const idx = Array.from({ length: n }, (_, i) => i);
    // 按上限 m 升序离线排序查询下标
    idx.sort((i, j) => queries[i][1] - queries[j][1]);
    const ans: number[] = [];
    const trie = new Trie();
    let j = 0;
    for (const i of idx) {
        const x = queries[i][0];
        const m = queries[i][1];
        // 将所有不超过 m 的元素插入 0-1 字典树
        while (j < nums.length && nums[j] <= m) {
            trie.insert(nums[j++]);
        }
        ans[i] = trie.search(x);
    }
    return ans;
}
