// clang-format off
// ============================================================================
// 1649. 通过指令创建有序数组 - 方法一：树状数组
//
// 【算法思路】
// 依次插入 instructions[i] = x 时，需要统计已插入元素中严格小于 x 和严格大于 x 的个数。
// 使用树状数组维护各数值的出现频次：query(x - 1) 即严格小于 x 的元素个数，
// i - query(x) 即严格大于 x 的元素个数，取两者较小值累加至答案，再执行 update(x, 1)。
//
// 【图示推演】
// 示例：instructions = [1, 5, 6, 2]
//   i=0, x=1: query(0)=0, 0-query(1)=0 -> cost=0，插入 1
//   i=1, x=5: query(4)=1, 1-query(5)=0 -> cost=0，插入 5
//   i=2, x=6: query(5)=2, 2-query(6)=0 -> cost=0，插入 6
//   i=3, x=2: query(1)=1, 3-query(2)=2 -> cost=min(1,2)=1，总代价=1
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为指令长度，M 为元素最大值。
// 空间复杂度：O(M)，树状数组存储空间。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] += v;
            // 通过 lowbit 向上更新树状数组节点
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            // 通过 lowbit 向下查询前缀频次和
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int createSortedArray(int[] instructions) {
        int m = 0;
        for (int x : instructions) {
            m = Math.max(m, x);
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m);
        int ans = 0;
        final int mod = (int) 1e9 + 7;
        for (int i = 0; i < instructions.length; ++i) {
            int x = instructions[i];
            // 计算插入 x 的最小代价：严格小于与严格大于个数取较小值
            int cost = Math.min(tree.query(x - 1), i - tree.query(x));
            ans = (ans + cost) % mod;
            // 将元素 x 的计数加 1
            tree.update(x, 1);
        }
        return ans;
    }
}