// ============================================================================
// 1233. 删除子文件夹 - 方法二：字典树
//
// 【算法思路】
// 按 '/' 将每条路径切分为目录分量并依次插入字典树，在路径终点节点记录该文件夹的下标 fid（非终点为 -1）。
// 构建完成后从根节点进行 DFS：一旦遇到 fid != -1 的节点，说明该路径是一个顶层保留文件夹，直接将其下标加入答案并剪枝返回，不再访问其子树（子树均为其子文件夹）。
// 最后根据收集到的下标列表还原对应的文件夹路径返回。
//
// 【图示推演】
// 输入: [「/a」, 「/a/b」, 「/c/d」, 「/c/d/e」]
// Trie: root -> a(fid=0) -> b(fid=1)
//       root -> c(-1) -> d(fid=2) -> e(fid=3)
// DFS 遇 a(fid=0) 收集并剪枝(跳过 b); 经 c 遇 d(fid=2) 收集并剪枝(跳过 e)
//
// 【复杂度分析】
// 时间复杂度：O(nm)，其中 n 为文件夹数量，m 为路径最大长度，每个路径分量仅插入与访问一次。
// 空间复杂度：O(nm)，用于存储字典树节点与路径分量。
// ============================================================================

class Trie {
    children: Record<string, Trie>;
    fid: number;

    constructor() {
        this.children = {};
        this.fid = -1;
    }

    insert(i: number, f: string): void {
        let node: Trie = this;
        // 按斜杠拆分目录分量并逐级插入字典树
        const ps = f.split('/');
        for (let j = 1; j < ps.length; ++j) {
            const p = ps[j];
            if (!(p in node.children)) {
                node.children[p] = new Trie();
            }
            node = node.children[p];
        }
        // 在终点节点记录文件夹索引 fid
        node.fid = i;
    }

    search(): number[] {
        const ans: number[] = [];
        const dfs = (root: Trie): void => {
            // DFS 遇到有效终点即收集并剪枝返回
            if (root.fid !== -1) {
                ans.push(root.fid);
                return;
            }
            for (const child of Object.values(root.children)) {
                dfs(child);
            }
        };
        dfs(this);
        return ans;
    }
}

function removeSubfolders(folder: string[]): string[] {
    const trie = new Trie();
    for (let i = 0; i < folder.length; ++i) {
        trie.insert(i, folder[i]);
    }
    return trie.search().map(i => folder[i]);
}
