// clang-format off
// ============================================================================
// 1409. 查询带键的排列 - 方法二：树状数组
// 【题目描述】
// 给定一个正整数数组 queries ，其取值范围在 1 到 m 之间。 请你根据以下规则按顺序处理所有 queries[i]（从 i=0 到 i=queries.length-1）：
//
// - 首先，你有一个排列 P=[1,2,3,...,m]。
//
// - 对于当前的 i ，找到 queries[i] 在排列 P 中的位置（从 0 开始索引），然后将它移到排列 P 的开头（即下标为 0 处）。注意， queries[i] 的查询结果是 queries[i] 在 P 中移动前的位置。
//
// 返回一个数组，包含从给定 queries 中查询到的结果。
//
// 示例 1：
//
// 输入：queries = [3,1,2,1], m = 5
// 输出：[2,1,2,1]
// 解释：处理 queries 的过程如下：
// 对于 i=0: queries[i]=3, P=[1,2,3,4,5], 3 在 P 中的位置是 2，然后我们把 3 移动到 P 的开头，得到 P=[3,1,2,4,5] 。
// 对于 i=1: queries[i]=1, P=[3,1,2,4,5], 1 在 P 中的位置是 1，然后我们把 1 移动到 P 的开头，得到 P=[1,3,2,4,5] 。
// 对于 i=2: queries[i]=2, P=[1,3,2,4,5], 2 在 P 中的位置是 2，然后我们把 2 移动到 P 的开头，得到 P=[2,1,3,4,5] 。
// 对于 i=3: queries[i]=1, P=[2,1,3,4,5], 1 在 P 中的位置是 1，然后我们把 1 移动到 P 的开头，得到 P=[1,2,3,4,5] 。
// 因此，包含结果的数组为 [2,1,2,1] 。
//
// 示例 2：
//
// 输入：queries = [4,1,2,2], m = 4
// 输出：[3,1,2,0]
//
// 示例 3：
//
// 输入：queries = [7,5,5,8,3], m = 8
// 输出：[6,5,0,7,5]
//
// 提示：
//
// - 1 <= m <= 10^3
//
// - 1 <= queries.length <= m
//
// - 1 <= queries[i] <= m
//
// 【算法思路】
// 开辟长度为 m + n 的虚拟位置空间，初始将 1..m 依次放置在后半段下标 [n+1, n+m]，并用 pos[v] 记录元素 v 当前所在位置，树状数组维护每个位置是否被占用（1 表示有元素，0 表示空）。
// 处理第 i 次查询 v 时：先在旧位置 j = pos[v] 置 0（update(j, -1)），此时前缀和 query(j) 恰好等于 v 左侧的元素个数（即 0-based 下标）；再将 v 搬移到前半段预留空位 n - i（pos[v] = n - i 并 update(n - i, 1)）。
// 【图示推演】
// 以 queries = [3, 1], m = 3, n = 2 为例，空间大小 5：
// 初始：[_, _, 1, 2, 3]，pos={1:3, 2:4, 3:5}
// i=0 查 3 (j=5)：删位置 5，query(5)=2；搬到 n-0=2 -> [_, 3, 1, 2, _]
// i=1 查 1 (j=3)：删位置 3，query(3)=1；搬到 n-1=1 -> [1, 3, _, 2, _]
// 返回 [2, 1]
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += lowbit(x);
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    public static int lowbit(int x) {
        return x & -x;
    }
}

class Solution {
    public int[] processQueries(int[] queries, int m) {
        int n = queries.length;
        BinaryIndexedTree tree = new BinaryIndexedTree(m + n);
        int[] pos = new int[m + 1];
        for (int i = 1; i <= m; ++i) {
            // 将初始排列放在虚拟空间后半段 [n+1, n+m]
            pos[i] = n + i;
            tree.update(n + i, 1);
        }
        int[] ans = new int[n];
        int k = 0;
        for (int i = 0; i < n; ++i) {
            int v = queries[i];
            int j = pos[v];
            // 移除旧位置占用，前缀和 query(j) 即为左侧元素个数
            tree.update(j, -1);
            ans[k++] = tree.query(j);
            // 将当前元素搬移到前半段新空位 n - i
            pos[v] = n - i;
            tree.update(n - i, 1);
        }
        return ans;
    }
}