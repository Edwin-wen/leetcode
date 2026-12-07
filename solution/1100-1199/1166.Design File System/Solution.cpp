// clang-format off
// ============================================================================
// 1166. 设计文件系统 - 方法一：前缀树
// 【题目描述】
// 你需要设计一个文件系统，你可以创建新的路径并将它们与不同的值关联。
//
// 路径的格式是一个或多个连接在一起的字符串，形式为： / ，后面跟着一个或多个小写英文字母。例如， " /leetcode" 和 "/leetcode/problems" 是有效路径，而空字符串 "" 和 "/" 不是。
//
// 实现 FileSystem 类:
//
// - bool createPath(string path, int value) 创建一个新的 path ，并在可能的情况下关联一个 value ，然后返回 true 。如果路径已经存在或其父路径不存在，则返回 false 。
//
// - int get(string path) 返回与 path 关联的值，如果路径不存在则返回 -1 。
//
// 示例 1：
//
// 输入：
// ["FileSystem","create","get"]
// [[],["/a",1],["/a"]]
// 输出：
// [null,true,1]
// 解释：
// FileSystem fileSystem = new FileSystem();
//
// fileSystem.create("/a", 1); // 返回 true
// fileSystem.get("/a"); // 返回 1
//
// 示例 2：
//
// 输入：
// ["FileSystem","createPath","createPath","get","createPath","get"]
// [[],["/leet",1],["/leet/code",2],["/leet/code"],["/c/d",1],["/c"]]
// 输出：
// [null,true,true,2,false,-1]
// 解释：
// FileSystem fileSystem = new FileSystem();
//
// fileSystem.createPath("/leet", 1); // 返回 true
// fileSystem.createPath("/leet/code", 2); // 返回 true
// fileSystem.get("/leet/code"); // 返回 2
// fileSystem.createPath("/c/d", 1); // 返回 false 因为父路径 "/c" 不存在。
// fileSystem.get("/c"); // 返回 -1 因为该路径不存在。
//
// 提示：
//
// - 对两个函数的调用次数加起来小于等于 10^4
//
// - 2 <= path.length <= 100
//
// - 1 <= value <= 10^9
//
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
public:
    unordered_map<string, Trie*> children;
    int v;

    Trie(int v) {
        this->v = v;
    }

    bool insert(string& w, int v) {
        Trie* node = this;
        auto ps = split(w, '/');
        for (int i = 1; i < ps.size() - 1; ++i) {
            auto p = ps[i];
            // 任一父路径段不存在时无法创建，返回 false
            if (!node->children.count(p)) {
                return false;
            }
            node = node->children[p];
        }
        // 目标路径已存在时返回 false
        if (node->children.count(ps.back())) {
            return false;
        }
        node->children[ps.back()] = new Trie(v);
        return true;
    }

    int search(string& w) {
        Trie* node = this;
        auto ps = split(w, '/');
        for (int i = 1; i < ps.size(); ++i) {
            auto p = ps[i];
            // 查询路径中任一段不存在则返回 -1
            if (!node->children.count(p)) {
                return -1;
            }
            node = node->children[p];
        }
        return node->v;
    }

private:
    vector<string> split(string& s, char delim) {
        stringstream ss(s);
        string item;
        vector<string> res;
        while (getline(ss, item, delim)) {
            res.emplace_back(item);
        }
        return res;
    }
};

class FileSystem {
public:
    FileSystem() {
        trie = new Trie(-1);
    }

    bool createPath(string path, int value) {
        return trie->insert(path, value);
    }

    int get(string path) {
        return trie->search(path);
    }

private:
    Trie* trie;
};

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem* obj = new FileSystem();
 * bool param_1 = obj->createPath(path,value);
 * int param_2 = obj->get(path);
 */