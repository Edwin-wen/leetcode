// clang-format off
// ============================================================================
// 3327. 判断 DFS 字符串是否是回文串 - 方法一：DFS + 字符串哈希
//
// 【题目描述】
// 给你一棵 n 个节点的树，树的根节点为 0 ，n 个节点的编号为 0 到 n - 1 。这棵树用一个长度为 n 的数组 parent 表示，其中 parent[i] 是节点 i 的父节点。由于节点 0 是根节点，所以 parent[0] == -1 。
//
// 给你一个长度为 n 的字符串 s ，其中 s[i] 是节点 i 对应的字符。
//
// 一开始你有一个空字符串 dfsStr ，定义一个递归函数 dfs(int x) ，它的输入是节点 x ，并依次执行以下操作：
//
// - 按照 节点编号升序 遍历 x 的所有孩子节点 y ，并调用 dfs(y) 。
//
// - 将 字符 s[x] 添加到字符串 dfsStr 的末尾。
//
// 注意，所有递归函数 dfs 都共享全局变量 dfsStr 。
//
// 你需要求出一个长度为 n 的布尔数组 answer ，对于 0 到 n - 1 的每一个下标 i ，你需要执行以下操作：
//
// - 清空字符串 dfsStr 并调用 dfs(i) 。
//
// - 如果结果字符串 dfsStr 是一个 回文串 ，answer[i] 为 true ，否则 answer[i] 为 false 。
//
// 请你返回数组 answer 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：parent = [-1,0,0,1,1,2], s = "aababa"
//
// 输出：[true,true,false,true,true,true]
//
// 解释：
//
// - 调用 dfs(0) ，得到字符串 dfsStr = "abaaba" ，是一个回文串。
//
// - 调用 dfs(1) ，得到字符串dfsStr = "aba" ，是一个回文串。
//
// - 调用 dfs(2) ，得到字符串dfsStr = "ab" ，不 是回文串。
//
// - 调用 dfs(3) ，得到字符串dfsStr = "a" ，是一个回文串。
//
// - 调用 dfs(4) ，得到字符串 dfsStr = "b" ，是一个回文串。
//
// - 调用 dfs(5) ，得到字符串 dfsStr = "a" ，是一个回文串。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：parent = [-1,0,0,0,0], s = "aabcb"
//
// 输出：[true,true,true,true,true]
//
// 解释：
//
// 每一次调用 dfs(x) 都得到一个回文串。
//
// 提示：
//
// - n == parent.length == s.length
//
// - 1 <= n <= 10^5
//
// - 对于所有 i >= 1 ，都有 0 <= parent[i] <= n - 1 。
//
// - parent[0] == -1
//
// - parent 表示一棵合法的树。
//
// - s 只包含小写英文字母。
//
// 【算法思路】
// 从根节点 0 执行一次后序 DFS（按节点编号升序访问子节点，离开节点时追加字符 s[i]），即可得到整棵树的遍历串 dfsStr，同时记录每个节点 i 对应的子树区间 [l, r]（1-indexed）。
// 每个节点 i 单独调用 dfs(i) 得到的字符串恰好就是 dfsStr[l..r]。
// 对正串 dfsStr 与反转串分别构建多项式滚动哈希 h1 与 h2，判断区间 [l, r] 是否回文只需 O(1) 比较其前半段 [l, l + k/2 - 1] 与反转串对应前半段 [n - r + 1, n - r + k/2] 的哈希值是否相等。
//
// 【图示推演】
// 以 parent = [-1,0,0,1,1,2], s = 「aababa」 为例：
//   后序 DFS 顺序：3('a'), 4('b'), 1('a'), 5('a'), 2('b'), 0('a')
//   dfsStr = 「abaaba」，各节点区间：pos[0]=[1,6], pos[1]=[1,3], pos[2]=[4,5]...
//   对节点 1([1,3], k=3)：比对正串 [1,1](「a」) 与反串 [4,4](「a」) 哈希相等 -> true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图、DFS 遍历、构建正反串哈希及 O(1) 查询均为线性。
// 空间复杂度：O(n)，存储邻接表、DFS 序列、区间位置及哈希数组。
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
    private char[] s;
    private int[][] pos;
    private List<Integer>[] g;
    private StringBuilder dfsStr = new StringBuilder();

    public boolean[] findAnswer(int[] parent, String s) {
        this.s = s.toCharArray();
        int n = s.length();
        g = new List[n];
        pos = new int[n][0];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            g[parent[i]].add(i);
        }
        dfs(0);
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

    private void dfs(int i) {
        // 记录当前子树在 dfsStr 中的起始位置 l（1-indexed）
        int l = dfsStr.length() + 1;
        for (int j : g[i]) {
            dfs(j);
        }
        dfsStr.append(s[i]);
        int r = dfsStr.length();
        pos[i] = new int[] {l, r};
    }
}
