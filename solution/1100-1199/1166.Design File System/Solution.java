// clang-format off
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
// clang-format on

class Trie {
    Map<String, Trie> children = new HashMap<>();
    int v;

    Trie(int v) {
        this.v = v;
    }

    boolean insert(String w, int v) {
        Trie node = this;
        var ps = w.split("/");
        for (int i = 1; i < ps.length - 1; ++i) {
            var p = ps[i];
            // 父路径段缺失时直接返回 false
            if (!node.children.containsKey(p)) {
                return false;
            }
            node = node.children.get(p);
        }
        // 目标路径已存在时返回 false
        if (node.children.containsKey(ps[ps.length - 1])) {
            return false;
        }
        node.children.put(ps[ps.length - 1], new Trie(v));
        return true;
    }

    int search(String w) {
        Trie node = this;
        var ps = w.split("/");
        for (int i = 1; i < ps.length; ++i) {
            var p = ps[i];
            // 查询过程中任一段不存在则返回 -1
            if (!node.children.containsKey(p)) {
                return -1;
            }
            node = node.children.get(p);
        }
        return node.v;
    }
}

class FileSystem {
    private Trie trie = new Trie(-1);

    public FileSystem() {
    }

    public boolean createPath(String path, int value) {
        return trie.insert(path, value);
    }

    public int get(String path) {
        return trie.search(path);
    }
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem obj = new FileSystem();
 * boolean param_1 = obj.createPath(path,value);
 * int param_2 = obj.get(path);
 */