// clang-format off
// ============================================================================
// 721. 账户合并 - 方法一：并查集 + 哈希表
//
// 【题目描述】
// 给定一个列表 accounts，每个元素 accounts[i] 是一个字符串列表，其中第一个元素 accounts[i][0] 是 名称 (name)，其余元素是 emails 表示该账户的邮箱地址。
//
// 现在，我们想合并这些账户。如果两个账户都有一些共同的邮箱地址，则两个账户必定属于同一个人。请注意，即使两个账户具有相同的名称，它们也可能属于不同的人，因为人们可能具有相同的名称。一个人最初可以拥有任意数量的账户，但其所有账户都具有相同的名称。
//
// 合并账户后，按以下格式返回账户：每个账户的第一个元素是名称，其余元素是 按字符 ASCII 顺序排列 的邮箱地址。账户本身可以以 任意顺序 返回。
//
// 示例 1：
//
// 输入：accounts = [["John", "johnsmith@mail.com", "john00@mail.com"], ["John", "johnnybravo@mail.com"], ["John", "johnsmith@mail.com", "john_newyork@mail.com"], ["Mary", "mary@mail.com"]]
// 输出：[["John", 'john00@mail.com', 'john_newyork@mail.com', 'johnsmith@mail.com'], ["John", "johnnybravo@mail.com"], ["Mary", "mary@mail.com"]]
// 解释：
// 第一个和第三个 John 是同一个人，因为他们有共同的邮箱地址 "johnsmith@mail.com"。
// 第二个 John 和 Mary 是不同的人，因为他们的邮箱地址没有被其他帐户使用。
// 可以以任何顺序返回这些列表，例如答案 [['Mary'，'mary@mail.com']，['John'，'johnnybravo@mail.com']，
// ['John'，'john00@mail.com'，'john_newyork@mail.com'，'johnsmith@mail.com']] 也是正确的。
//
// 示例 2：
//
// 输入：accounts = [["Gabe","Gabe0@m.co","Gabe3@m.co","Gabe1@m.co"],["Kevin","Kevin3@m.co","Kevin5@m.co","Kevin0@m.co"],["Ethan","Ethan5@m.co","Ethan4@m.co","Ethan0@m.co"],["Hanzo","Hanzo3@m.co","Hanzo1@m.co","Hanzo0@m.co"],["Fern","Fern5@m.co","Fern1@m.co","Fern0@m.co"]]
// 输出：[["Ethan","Ethan0@m.co","Ethan4@m.co","Ethan5@m.co"],["Gabe","Gabe0@m.co","Gabe1@m.co","Gabe3@m.co"],["Hanzo","Hanzo0@m.co","Hanzo1@m.co","Hanzo3@m.co"],["Kevin","Kevin0@m.co","Kevin3@m.co","Kevin5@m.co"],["Fern","Fern0@m.co","Fern1@m.co","Fern5@m.co"]]
//
// 提示：
//
// - 1 <= accounts.length <= 1000
//
// - 2 <= accounts[i].length <= 10
//
// - 1 <= accounts[i][j].length <= 30
//
// - accounts[i][0] 由英文字母组成
//
// - accounts[i][j] (for j > 0) 是有效的邮箱地址
//
// 【算法思路】
// 两个账户只要共享至少一个邮箱，就必然属于同一个人，且这种同属关系具有传递性，适合使用并查集在「账户下标 0..n-1」这一层维护连通分量。
// 具体分三步：
// 1) 建图合并：遍历每个账户 i 的所有邮箱 email，利用哈希表 d 记录「email -> 首次出现的账户下标」。若该邮箱已出现过，说明账户 i 与 d[email] 属于同一人，调用 uf.unite(i, d[email]) 合并；否则记录 d[email] = i。
// 2) 按连通分量归集邮箱：再次遍历账户 i，查询其并查集根节点 root = uf.find(i)，将账户 i 的全部邮箱并入集合 g[root] 中去重。
// 3) 排序组装输出：对每个连通分量 root，将 g[root] 中的邮箱按 ASCII 字典序升序排列，在头部拼上账户姓名 accounts[root][0] 即可。
//
// 【图示推演】
// 示例：accounts = [[「John」,「a@」,「b@」], [「John」,「c@」], [「John」,「a@」,「d@」]]
// 1) 遍历邮箱：
//    i=0: d={「a@」:0, 「b@」:0}
//    i=1: d={..., 「c@」:1}
//    i=2: 「a@」已在 d[「a@」]=0 -> union(2, 0)；记录「d@」:2
// 2) 归集：账户 0 和 2 同属一个根，合并邮箱 {「a@」,「b@」,「d@」}；账户 1 独立 {「c@」}
// 3) 排序输出：[[「John」,「a@」,「b@」,「d@」], [「John」,「c@」]]
//
// 【复杂度分析】
// - 时间复杂度：O(M log M)，其中 M 为所有账户的邮箱总数，并查集操作近似 O(M * alpha(n))，对归集后的邮箱排序耗时 O(M log M)。
// - 空间复杂度：O(M)，哈希表 d 与归集映射 g 共存储不超过 M 个邮箱字符串。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        // 按集合大小合并两棵并查集树
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        UnionFind uf = new UnionFind(n);
        Map<String, Integer> d = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            for (int j = 1; j < accounts.get(i).size(); ++j) {
                String email = accounts.get(i).get(j);
                // 发现共享邮箱时将当前账户下标与历史记录账户下标合并
                if (d.containsKey(email)) {
                    uf.union(i, d.get(email));
                } else {
                    d.put(email, i);
                }
            }
        }
        Map<Integer, Set<String>> g = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            // 按并查集根节点将同属一人的邮箱汇总到同一集合
            int root = uf.find(i);
            g.computeIfAbsent(root, k -> new HashSet<>())
                .addAll(accounts.get(i).subList(1, accounts.get(i).size()));
        }
        List<List<String>> ans = new ArrayList<>();
        for (var e : g.entrySet()) {
            List<String> emails = new ArrayList<>(e.getValue());
            // 对邮箱集合按 ASCII 顺序排序并在前端拼接户主姓名
            Collections.sort(emails);
            ans.add(new ArrayList<>());
            ans.get(ans.size() - 1).add(accounts.get(e.getKey()).get(0));
            ans.get(ans.size() - 1).addAll(emails);
        }
        return ans;
    }
}