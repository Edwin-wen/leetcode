// clang-format off
// ============================================================================
// 3327. 判断 DFS 字符串是否是回文串 - 方法二：显式栈 + 字符串哈希
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能触发栈溢出。改用显式栈模拟后序遍历：栈中保存 (节点 i, 状态 state)。
// 首次弹出 (i, 0) 时记录子树左端点 l = len(dfsStr) + 1，先压入出栈标记 (i, 1)，再逆序压入所有子节点 (child, 0)，确保子节点按编号升序被访问；再次弹出 (i, 1) 时追加 s[i] 并记录右端点 r。
// 随后对正串 dfsStr 与反转串分别建立滚动哈希，O(1) 校验每个节点区间 [l, r] 的前半与反串对应前半是否一致。
//
// 【图示推演】
// 显式栈模拟后序遍历（以节点 0 的孩子 [1, 2] 为例）：
//   弹出 (0,0) -> 记录 l[0]=1，压入 (0,1)、(2,0)、(1,0)
//   先处理完子树 1，再处理完子树 2
//   弹出 (0,1) -> 追加 s[0]，记录 r[0]=len(dfsStr)，与递归后序完全一致。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次，哈希构建与查询均为 O(n)。
// 空间复杂度：O(n)，显式栈、邻接表及哈希数组均占用线性空间。
// ============================================================================
// clang-format on

class Hashing {
    private final long[] p;
    private final long[] h;
    private final long mod;

    public Hashing(String word, long base, int mod) {
        int n = word.length();
        p = new long[n + 1];
        h = new long[n + 1];
        p[0] = 1;
        this.mod = mod;
        for (int i = 1; i <= n; i++) {
            p[i] = p[i - 1] * base % mod;
            h[i] = (h[i - 1] * base + word.charAt(i - 1)) % mod;
        }
    }

    public long query(int l, int r) {
        // O(1) 计算子串 [l, r] 的滚动哈希值
        return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
    }
}

class Solution {
    public boolean[] findAnswer(int[] parent, String s) {
        int n = s.length();
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parent[i]].add(i);
        }
        StringBuilder dfsStr = new StringBuilder();
        int[][] pos = new int[n][2];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], state = cur[1];
            if (state == 0) {
                pos[i][0] = dfsStr.length() + 1;
                stk.push(new int[] {i, 1});
                // 逆序压入子节点，保证出栈顺序按节点编号升序遍历
                for (int t = g[i].size() - 1; t >= 0; --t) {
                    stk.push(new int[] {g[i].get(t), 0});
                }
            } else {
                dfsStr.append(s.charAt(i));
                pos[i][1] = dfsStr.length();
            }
        }
        final int base = 13331;
        final int mod = 998244353;
        Hashing h1 = new Hashing(dfsStr.toString(), base, mod);
        Hashing h2 = new Hashing(new StringBuilder(dfsStr).reverse().toString(), base, mod);
        boolean[] ans = new boolean[n];
        for (int i = 0; i < n; ++i) {
            int l = pos[i][0], r = pos[i][1];
            int k = r - l + 1;
            // 比较区间前半段与反转串对应前半段的哈希值判断是否回文
            long v1 = h1.query(l, l + k / 2 - 1);
            long v2 = h2.query(n + 1 - r, n + 1 - r + k / 2 - 1);
            ans[i] = v1 == v2;
        }
        return ans;
    }
}
