// clang-format off
// ============================================================================
// 588. 设计内存文件系统 - 方法一：前缀树（目录树）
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