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

class UnionFind {
    private p: number[];
    private size: number[];

    constructor(n: number) {
        this.p = new Array(n);
        this.size = new Array(n);
        for (let i = 0; i < n; ++i) {
            this.p[i] = i;
            this.size[i] = 1;
        }
    }

    find(x: number): number {
        if (this.p[x] !== x) {
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    union(a: number, b: number): boolean {
        let pa = this.find(a),
            pb = this.find(b);
        if (pa === pb) {
            return false;
        }
        // 按集合大小合并并查集节点
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
        return true;
    }
}

function accountsMerge(accounts: string[][]): string[][] {
    const n = accounts.length;
    const uf = new UnionFind(n);
    const d = new Map<string, number>();

    for (let i = 0; i < n; ++i) {
        for (let j = 1; j < accounts[i].length; ++j) {
            const email = accounts[i][j];
            // 若邮箱已出现过，将当前账户与之前记录的账户合并
            if (d.has(email)) {
                uf.union(i, d.get(email)!);
            } else {
                d.set(email, i);
            }
        }
    }

    const g = new Map<number, Set<string>>();
    for (let i = 0; i < n; ++i) {
        // 按根节点归并同一用户所有去重后的邮箱
        const root = uf.find(i);
        if (!g.has(root)) {
            g.set(root, new Set<string>());
        }
        const emailSet = g.get(root)!;
        for (let j = 1; j < accounts[i].length; ++j) {
            emailSet.add(accounts[i][j]);
        }
    }

    const ans: string[][] = [];
    for (const [root, emails] of g.entries()) {
        // 对邮箱按字典序排序并在首位加入对应账户姓名
        const emailList = Array.from(emails).sort();
        const mergedAccount = [accounts[root][0], ...emailList];
        ans.push(mergedAccount);
    }

    return ans;
}
