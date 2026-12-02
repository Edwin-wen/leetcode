// clang-format off
// ============================================================================
// 721. 账户合并 - 方法一：并查集 + 哈希表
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
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        // 按集合大小合并并查集，保持树高平衡
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    vector<vector<string>> accountsMerge(vector<vector<string>>& accounts) {
        int n = accounts.size();
        UnionFind uf(n);
        unordered_map<string, int> d;
        for (int i = 0; i < n; ++i) {
            for (int j = 1; j < accounts[i].size(); ++j) {
                const string& email = accounts[i][j];
                // 若邮箱已在其他账户出现过，用并查集合并这两个账户
                if (d.find(email) != d.end()) {
                    uf.unite(i, d[email]);
                } else {
                    d[email] = i;
                }
            }
        }
        unordered_map<int, set<string>> g;
        for (int i = 0; i < n; ++i) {
            int root = uf.find(i);
            // 利用 std::set 自动去重并按 ASCII 升序存储同一连通分量的所有邮箱
            g[root].insert(accounts[i].begin() + 1, accounts[i].end());
        }
        vector<vector<string>> ans;
        for (const auto& [root, s] : g) {
            vector<string> emails(s.begin(), s.end());
            // 在有序邮箱列表开头插入账户姓名
            emails.insert(emails.begin(), accounts[root][0]);
            ans.push_back(emails);
        }
        return ans;
    }
};