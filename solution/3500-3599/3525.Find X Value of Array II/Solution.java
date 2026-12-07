// clang-format off
// ============================================================================
// 3525. 求出数组的 X 值 II - 方法一：线段树
// 【算法思路】
// 每次查询先持久化修改 nums[index] = value，再强制移除前缀 nums[0..start-1]，之后可移除任意后缀，因此等价于统计区间 [start, n-1] 中有多少非空前缀的乘积模 k 等于 x。
// 由于 k <= 5 且支持单点修改与区间查询，使用线段树维护每个区间的信息：prod 表示整个区间的元素乘积模 k，cnt[r] 表示该区间内乘积模 k 为 r 的非空前缀个数。
// 合并左右子区间 a 和 b 时：c.prod = (a.prod * b.prod) % k；左区间前缀直接继承 a.cnt，跨过左区间到达右区间的前缀则将 b.cnt[r] 累加到 c.cnt[(a.prod * r) % k]。
// 【图示推演】
// 设 k = 3，左区间 a = [1, 2] (prod=2, cnt=[0,1,1])，右区间 b = [2, 4] (prod=2, cnt=[0,0,2])：
// 1. 合并整段乘积：c.prod = (2 * 2) % 3 = 1
// 2. 继承左段前缀：c.cnt = [0, 1, 1]
// 3. 合并右段前缀：r=2 时 (2 * 2) % 3 = 1，c.cnt[1] += b.cnt[2](2) -> c.cnt = [0, 3, 1]
// 4. 查询 [start+1, n] 后直接读取返回结点的 cnt[x] 即可
// 【复杂度分析】
// 时间复杂度：O((n + q) * k * log n)，建树 O(n * k)，每次修改与查询耗时 O(k * log n)。
// 空间复杂度：O(n * k)，线段树节点数组占用 4n 个节点。
// ============================================================================
// clang-format on

class Node {
    int l, r, prod;
    int[] cnt;

    Node(int l, int r, int k) {
        this.l = l;
        this.r = r;
        this.prod = 1;
        this.cnt = new int[k];
    }
}

class SegmentTree {
    private int k;
    private Node[] tr;

    SegmentTree(int[] nums, int k) {
        this.k = k;
        int n = nums.length;
        tr = new Node[n << 2];
        build(1, 1, n, nums);
    }

    // 合并左右子区间：先继承左段前缀计数，再映射累加右段前缀计数
    private Node merge(Node a, Node b) {
        Node c = new Node(0, 0, k);
        c.prod = a.prod * b.prod % k;
        System.arraycopy(a.cnt, 0, c.cnt, 0, k);
        for (int r = 0; r < k; ++r) {
            // 跨过左段的前缀余数为 (a.prod * r) % k
            c.cnt[a.prod * r % k] += b.cnt[r];
        }
        return c;
    }

    private void pushup(int u) {
        Node p = merge(tr[u << 1], tr[u << 1 | 1]);
        tr[u].prod = p.prod;
        tr[u].cnt = p.cnt;
    }

    private void build(int u, int l, int r, int[] nums) {
        tr[u] = new Node(l, r, k);
        if (l == r) {
            int v = nums[l - 1] % k;
            tr[u].prod = v;
            tr[u].cnt[v] = 1;
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid, nums);
        build(u << 1 | 1, mid + 1, r, nums);
        pushup(u);
    }

    void modify(int u, int x, int v) {
        if (tr[u].l == tr[u].r) {
            // 更新叶子节点的区间乘积与单元素前缀计数
            v %= k;
            tr[u].prod = v;
            Arrays.fill(tr[u].cnt, 0);
            tr[u].cnt[v] = 1;
            return;
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (x <= mid) {
            modify(u << 1, x, v);
        } else {
            modify(u << 1 | 1, x, v);
        }
        pushup(u);
    }

    Node query(int u, int l, int r) {
        if (tr[u].l >= l && tr[u].r <= r) {
            return tr[u];
        }
        int mid = (tr[u].l + tr[u].r) >> 1;
        if (r <= mid) {
            return query(u << 1, l, r);
        }
        if (l > mid) {
            return query(u << 1 | 1, l, r);
        }
        return merge(query(u << 1, l, r), query(u << 1 | 1, l, r));
    }
}

class Solution {
    public int[] resultArray(int[] nums, int k, int[][] queries) {
        int n = nums.length;
        SegmentTree tree = new SegmentTree(nums, k);
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; ++i) {
            int idx = queries[i][0], val = queries[i][1], start = queries[i][2], x = queries[i][3];
            tree.modify(1, idx + 1, val);
            // 单点修改后查询 [start+1, n] 区间余数为 x 的前缀方案数
            ans[i] = tree.query(1, start + 1, n).cnt[x];
        }
        return ans;
    }
}
