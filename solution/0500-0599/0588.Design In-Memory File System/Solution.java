// clang-format off
// ============================================================================
// 588. 设计内存文件系统 - 方法一：前缀树（目录树）
//
// 【题目描述】
// 设计一个内存文件系统，模拟以下功能：
//
// 实现文件系统类:
//
// - FileSystem() 初始化系统对象
//
// - List<String> ls(String path)
//
// - 如果 path 是一个文件路径，则返回一个仅包含该文件名称的列表。
//
// - 如果 path 是一个目录路径，则返回该目录中文件和 目录名 的列表。
//
// 答案应该 按字典顺序 排列。
//
// - void mkdir(String path) 根据给定的路径创建一个新目录。给定的目录路径不存在。如果路径中的中间目录不存在，您也应该创建它们。
//
// - void addContentToFile(String filePath, String content)
//
// - 如果 filePath 不存在，则创建包含给定内容 content的文件。
//
// - 如果 filePath 已经存在，将给定的内容 content附加到原始内容。
//
// - String readContentFromFile(String filePath) 返回 filePath下的文件内容。
//
// 示例 1:
//
// [图示见题面]
//
// 输入:
// ["FileSystem","ls","mkdir","addContentToFile","ls","readContentFromFile"]
// [[],["/"],["/a/b/c"],["/a/b/c/d","hello"],["/"],["/a/b/c/d"]]
// 输出:
// [null,[],null,null,["a"],"hello"]
//
// 解释:
// FileSystem fileSystem = new FileSystem();
// fileSystem.ls("/"); // 返回 []
// fileSystem.mkdir("/a/b/c");
// fileSystem.addContentToFile("/a/b/c/d", "hello");
// fileSystem.ls("/"); // 返回 ["a"]
// fileSystem.readContentFromFile("/a/b/c/d"); // 返回 "hello"
//
// 注意:
//
// - 1 <= path.length, filePath.length <= 100
//
// - path 和 filePath 都是绝对路径，除非是根目录 ‘/’ 自身，其他路径都是以 ‘/’ 开头且 不 以 ‘/’ 结束。
//
// - 你可以假定所有操作的参数都是有效的，即用户不会获取不存在文件的内容，或者获取不存在文件夹和文件的列表。
//
// - 你可以假定所有文件夹名字和文件名字都只包含小写字母，且同一文件夹下不会有相同名字的文件夹或文件。
//
// - 你可以假定 addContentToFile 中的文件的父目录都存在。
//
// - 1 <= content.length <= 50
//
// - ls, mkdir, addContentToFile, and readContentFromFile 最多被调用 300 次
//
// 【算法思路】
// 以目录路径的每一级名称作为边权构建前缀树（Trie）：每个节点记录子节点映射 children、是否为文件 isFile、文件名及文本内容。
// mkdir 与 addContentToFile 沿路径分割的分量向下创建或定位节点；ls 与 readContentFromFile 沿路径检索节点并按要求返回文件名或排序后的子目录/文件列表。
//
// 【图示推演】
//   root('/') -> 「a」 -> 「b」 -> 「c」 -> 「d」(isFile=true, content=「hello」)
//   ls(「/」)               -> [「a」]
//   ls(「/a/b/c/d」)       -> [「d」] (文件只返回自身名)
//   readContentFromFile    -> 「hello」
//
// 【复杂度分析】
// 单次 mkdir/add/read 时间复杂度 O(L)，ls 时间复杂度 O(L + K log K)，空间复杂度 O(总路径字符与文件内容长度)，L 为路径长度，K 为目录下子项数。
//
// 【语言实现说明】
// 利用 Java 「/」.split(「/」) 返回空数组（长度 0）的特性，根目录自然跳过循环并直接返回 root。
// ============================================================================
// clang-format on

class Trie {
    String name;
    boolean isFile;
    StringBuilder content = new StringBuilder();
    Map<String, Trie> children = new HashMap<>();

    Trie insert(String path, boolean isFile) {
        Trie node = this;
        String[] ps = path.split("/");
        // 按斜杠切分路径并从第 1 段开始逐级创建缺失目录节点
        for (int i = 1; i < ps.length; ++i) {
            String p = ps[i];
            if (!node.children.containsKey(p)) {
                node.children.put(p, new Trie());
            }
            node = node.children.get(p);
        }
        node.isFile = isFile;
        if (isFile) {
            node.name = ps[ps.length - 1];
        }
        return node;
    }

    Trie search(String path) {
        Trie node = this;
        String[] ps = path.split("/");
        // 逐段匹配路径分量，任一层缺失则返回 null
        for (int i = 1; i < ps.length; ++i) {
            String p = ps[i];
            if (!node.children.containsKey(p)) {
                return null;
            }
            node = node.children.get(p);
        }
        return node;
    }
}

class FileSystem {
    private Trie root = new Trie();

    public FileSystem() {
    }

    public List<String> ls(String path) {
        List<String> ans = new ArrayList<>();
        Trie node = root.search(path);
        if (node == null) {
            return ans;
        }
        if (node.isFile) {
            ans.add(node.name);
            return ans;
        }
        // 对目录节点收集子项键名并排序返回
        for (String v : node.children.keySet()) {
            ans.add(v);
        }
        Collections.sort(ans);
        return ans;
    }

    public void mkdir(String path) {
        root.insert(path, false);
    }

    public void addContentToFile(String filePath, String content) {
        Trie node = root.insert(filePath, true);
        node.content.append(content);
    }

    public String readContentFromFile(String filePath) {
        Trie node = root.search(filePath);
        return node.content.toString();
    }
}

/**
 * Your FileSystem object will be instantiated and called as such:
 * FileSystem obj = new FileSystem();
 * List<String> param_1 = obj.ls(path);
 * obj.mkdir(path);
 * obj.addContentToFile(filePath,content);
 * String param_4 = obj.readContentFromFile(filePath);
 */