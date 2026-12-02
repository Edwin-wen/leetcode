// ============================================================================
// 1166. 设计文件系统 - 方法一：前缀树
// 【算法思路】
// 将文件路径按 「/」 切分为若干段，使用前缀树（Trie）存储层级目录结构，每个节点用哈希表 children 映射子目录名到子节点，并保存当前路径对应的值 v。
// createPath 时沿父路径逐段下行，若任一父段不存在或末段已存在则返回 false，否则新建节点并存值；get 时沿路径逐段查找，任一段缺失即返回 -1。
// 【图示推演】
// 依次执行 createPath(「/leet」, 1), createPath(「/leet/code」, 2), get(「/leet/code」)：
//   root(-1) --「leet」--> node(1) --「code」--> node(2)
//   createPath(「/c/d」, 1): 父段 「c」 不存在 -> 返回 false
//   get(「/leet/code」): 沿 「leet」->「code」 到达节点 -> 返回 2。
// 【复杂度分析】
// 时间复杂度：单次 createPath/get 为 O(|path|)；空间复杂度：O(Σ|path|)，为所有已创建路径的总长度。
// ============================================================================

class Trie {
    children: Map<string, Trie>;
    v: number;

    constructor(v: number) {
        this.children = new Map<string, Trie>();
        this.v = v;
    }

    insert(w: string, v: number): boolean {
        let node: Trie = this;
        const ps = w.split('/').slice(1);
        for (let i = 0; i < ps.length - 1; ++i) {
            const p = ps[i];
            // 任一父路径段不存在时返回 false
            if (!node.children.has(p)) {
                return false;
            }
            node = node.children.get(p)!;
        }
        // 目标路径已存在时返回 false
        if (node.children.has(ps[ps.length - 1])) {
            return false;
        }
        node.children.set(ps[ps.length - 1], new Trie(v));
        return true;
    }

    search(w: string): number {
        let node: Trie = this;
        const ps = w.split('/').slice(1);
        for (const p of ps) {
            // 查找路径时若某段缺失则返回 -1
            if (!node.children.has(p)) {
                return -1;
            }
            node = node.children.get(p)!;
        }
        return node.v;
    }
}

class FileSystem {
    trie: Trie;

    constructor() {
        this.trie = new Trie(-1);
    }

    createPath(path: string, value: number): boolean {
        return this.trie.insert(path, value);
    }

    get(path: string): number {
        return this.trie.search(path);
    }
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * var obj = new FileSystem()
 * var param_1 = obj.createPath(path,value)
 * var param_2 = obj.get(path)
 */
