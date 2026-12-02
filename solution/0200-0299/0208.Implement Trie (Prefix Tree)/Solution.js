// ============================================================================
// 208. 实现 Trie (前缀树) - 方法一：26 叉前缀树
//
// 【算法思路】
// 前缀树（字典树）按字符自顶向下逐层共享公共前缀，每个节点维护子节点映射（26 叉数组或哈希表）和单词结尾标记 isEnd。
// insert(word)：从根节点出发逐字符向下走，若对应子节点不存在则新建节点，最后将末尾节点的 isEnd 置为 true。
// searchPrefix(s)：沿字符路径向下查找，中途缺边则返回空；startsWith 只需路径存在即可，search 还要求终点节点 isEnd 为 true。
//
// 【图示推演】
// 依次执行 insert(「apple」)、search(「app」)、startsWith(「app」)：
//   root -a-> o -p-> o -p-> o(isEnd=F) -l-> o -e-> o(isEnd=T)
//   search(「app」)     -> 停在第 3 个 o，isEnd=F => 返回 false
//   startsWith(「app」) -> 停在第 3 个 o，节点存在 => 返回 true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(1)；插入与查询操作均为 O(m)，其中 m 为单词或前缀长度。
// 空间复杂度：O(T · |Σ|)，T 为所有插入字符建出的树节点总数，|Σ| = 26 为字符集大小。
//
// 【语言实现说明】
// JavaScript 实现使用普通对象 {} 按字符动态挂载子节点，searchPrefix 在失配时返回 false。
// ============================================================================

/**
 * Initialize your data structure here.
 */
var Trie = function () {
    this.children = {};
};

/**
 * Inserts a word into the trie.
 * @param {string} word
 * @return {void}
 */
Trie.prototype.insert = function (word) {
    let node = this.children;
    for (let char of word) {
        // 使用对象字典按字符键动态创建子节点
        if (!node[char]) {
            node[char] = {};
        }
        node = node[char];
    }
    // 在词尾对象上写入 isEnd 标记
    node.isEnd = true;
};

/**
 * Returns if the word is in the trie.
 * @param {string} word
 * @return {boolean}
 */
Trie.prototype.search = function (word) {
    // 须同时满足路径节点存在且 isEnd 属性已定义
    let node = this.searchPrefix(word);
    return node != undefined && node.isEnd != undefined;
};

Trie.prototype.searchPrefix = function (prefix) {
    let node = this.children;
    for (let char of prefix) {
        if (!node[char]) return false;
        node = node[char];
    }
    return node;
};

/**
 * Returns if there is any word in the trie that starts with the given prefix.
 * @param {string} prefix
 * @return {boolean}
 */
Trie.prototype.startsWith = function (prefix) {
    return this.searchPrefix(prefix);
};

/**
 * Your Trie object will be instantiated and called as such:
 * var obj = new Trie()
 * obj.insert(word)
 * var param_2 = obj.search(word)
 * var param_3 = obj.startsWith(prefix)
 */
