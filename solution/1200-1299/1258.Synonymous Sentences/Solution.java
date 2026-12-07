// clang-format off
// ============================================================================
// 1258. 近义词句子 - 方法一：并查集 + DFS
//
// 【题目描述】
// 给你一个近义词表 synonyms 和一个句子 text ， synonyms 表中是一些近义词对 ，你可以将句子 text 中每个单词用它的近义词来替换。
//
// 请你找出所有用近义词替换后的句子，按 字典序排序 后返回。
//
// 示例 1：
//
// 输入：
// synonyms = [["happy","joy"],["sad","sorrow"],["joy","cheerful"]],
// text = "I am happy today but was sad yesterday"
// 输出：
// ["I am cheerful today but was sad yesterday",
// "I am cheerful today but was sorrow yesterday",
// "I am happy today but was sad yesterday",
// "I am happy today but was sorrow yesterday",
// "I am joy today but was sad yesterday",
// "I am joy today but was sorrow yesterday"]
//
// 提示：
//
// - 0 <= synonyms.length <= 10
//
// - synonyms[i].length == 2
//
// - synonyms[0] != synonyms[1]
//
// - 所有单词仅包含英文字母，且长度最多为 10 。
//
// - text 最多包含 10 个单词，且单词间用单个空格分隔开。
//
// 【算法思路】
// 近义关系具有传递性，因此所有近义词构成若干个等价类（连通分量）。先收集 synonyms 中出现的所有不重复单词并编号，用并查集将每一对近义词合并。
// 按并查集根节点将同义词分组到 g[root] 中，并将每个连通分量内的单词按字典序升序排序，这样后续 DFS 生成的句子天然有序。
// 将 text 按空格拆分为单词数组 sentence，使用 DFS 逐词位回溯：若当前词不在近义词表中则原样保留，否则依次枚举其所在同义词组的所有单词递归下一位置。
//
// 【图示推演】
// synonyms = [[happy,joy],[sad,sorrow],[joy,cheerful]]
// 并查集分组并排序: {cheerful, happy, joy}, {sad, sorrow}
// text = 「I am happy ... sad」 -> DFS 逐位展开 3 x 2 = 6 个按字典序排列的句子
//
// 【复杂度分析】
// 时间复杂度：O(M log M + K * L)，其中 M 为近义词总数，K 为生成句子总数，L 为句子长度。
// 空间复杂度：O(M + L)，用于并查集、分组表与回溯路径（不含返回值）。
// ============================================================================
// clang-format on

class UnionFind {
    private int[] p;
    private int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) {
            if (size[pa] > size[pb]) {
                p[pb] = pa;
                size[pa] += size[pb];
            } else {
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }
}

class Solution {
    private List<String> ans = new ArrayList<>();
    private List<String> t = new ArrayList<>();
    private List<String> words;
    private Map<String, Integer> d;
    private UnionFind uf;
    private List<Integer>[] g;
    private String[] sentence;

    public List<String> generateSentences(List<List<String>> synonyms, String text) {
        Set<String> ss = new HashSet<>();
        for (List<String> pairs : synonyms) {
            ss.addAll(pairs);
        }
        words = new ArrayList<>(ss);
        int n = words.size();
        d = new HashMap<>(n);
        for (int i = 0; i < words.size(); ++i) {
            d.put(words.get(i), i);
        }
        uf = new UnionFind(n);
        for (List<String> pairs : synonyms) {
            // 利用并查集将传递相关的近义词合并为连通分量
            uf.union(d.get(pairs.get(0)), d.get(pairs.get(1)));
        }
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            g[uf.find(i)].add(i);
        }
        for (List<Integer> e : g) {
            // 对每个连通分量内的单词按字典序排序
            e.sort((i, j) -> words.get(i).compareTo(words.get(j)));
        }
        sentence = text.split(" ");
        dfs(0);
        return ans;
    }

    private void dfs(int i) {
        if (i >= sentence.length) {
            ans.add(String.join(" ", t));
            return;
        }
        if (!d.containsKey(sentence[i])) {
            t.add(sentence[i]);
            dfs(i + 1);
            t.remove(t.size() - 1);
        } else {
            // 回溯枚举当前位置单词的全部同义替换
            for (int j : g[uf.find(d.get(sentence[i]))]) {
                t.add(words.get(j));
                dfs(i + 1);
                t.remove(t.size() - 1);
            }
        }
    }
}
