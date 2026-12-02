// ============================================================================
// 1948. 删除系统中的重复文件夹 - 方法一：字典树 + 子树序列化 DFS
//
// 【算法思路】
// 将所有文件夹绝对路径插入一棵字典树（Trie），每个节点记录子文件夹映射 children 与删除标记 deleted。
// 第一次后序 DFS 对每个非叶子节点的子树结构进行规范化序列化：将每个子目录编码为 「name(子树编码)」，排序后拼接为唯一签名 s。
// 用哈希表 g 记录首次出现签名 s 的节点；若签名 s 再次出现，则将当前节点与 g[s] 均标记为 deleted。
// 第二次 DFS 从根出发，跳过所有 deleted 节点，收集剩余有效节点的路径作为答案。
//
// 【图示推演】
// 以 paths = [[a],[c],[d],[a,b],[c,b],[d,a]] 为例：
//   Trie 节点 a、c 的子树编码均为 「b()」 → 哈希表冲突，a 和 c 均标记 deleted=true
//   Trie 节点 d 的子树编码为 「a()」 → 唯一，保留
//   第二次 DFS 跳过已删的 a、c，收集剩余路径：[[d], [d, a]]。
//
// 【复杂度分析】
// 时间复杂度：O(L log L)（最坏情况受子树序列化字符串总长影响，其中 L 为路径总字符数）。
// 空间复杂度：O(L)，用于存储字典树节点与子树序列化哈希表。
// ============================================================================

function deleteDuplicateFolder(paths: string[][]): string[][] {
    class Trie {
        children: { [key: string]: Trie } = {};
        deleted: boolean = false;
    }

    const root = new Trie();

    for (const path of paths) {
        let cur = root;
        for (const name of path) {
            // 将所有路径插入字典树还原文件系统层级
            if (!cur.children[name]) {
                cur.children[name] = new Trie();
            }
            cur = cur.children[name];
        }
    }

    const g: { [key: string]: Trie } = {};

    const dfs = (node: Trie): string => {
        if (Object.keys(node.children).length === 0) return '';

        const subs: string[] = [];
        for (const [name, child] of Object.entries(node.children)) {
            // 后序递归编码子树结构并排序，保证同构子树签名一致
            subs.push(`${name}(${dfs(child)})`);
        }
        subs.sort();
        const s = subs.join('');

        // 签名冲突时将当前节点与历史节点同时标记为 deleted
        if (g[s]) {
            node.deleted = true;
            g[s].deleted = true;
        } else {
            g[s] = node;
        }
        return s;
    };

    dfs(root);

    const ans: string[][] = [];
    const path: string[] = [];

    const dfs2 = (node: Trie): void => {
        // 第二次 DFS 跳过已删除节点，收集剩余文件夹路径
        if (node.deleted) return;
        if (path.length > 0) {
            ans.push([...path]);
        }
        for (const [name, child] of Object.entries(node.children)) {
            path.push(name);
            dfs2(child);
            path.pop();
        }
    };

    dfs2(root);

    return ans;
}
