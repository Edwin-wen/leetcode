// clang-format off
// ============================================================================
// 1286. 字母组合迭代器 - 方法一：DFS 回溯预处理
// 【题目描述】
// 请你设计一个迭代器类 CombinationIterator ，包括以下内容：
//
// - CombinationIterator(string characters, int combinationLength) 一个构造函数，输入参数包括：用一个 有序且字符唯一 的字符串 characters（该字符串只包含小写英文字母）和一个数字 combinationLength 。
//
// - 函数 next() ，按 字典序 返回长度为 combinationLength 的下一个字母组合。
//
// - 函数 hasNext() ，只有存在长度为 combinationLength 的下一个字母组合时，才返回 true
//
// 示例 1：
//
// 输入:
// ["CombinationIterator", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
// [["abc", 2], [], [], [], [], [], []]
// 输出：
// [null, "ab", true, "ac", true, "bc", false]
// 解释：
// CombinationIterator iterator = new CombinationIterator("abc", 2); // 创建迭代器 iterator
// iterator.next(); // 返回 "ab"
// iterator.hasNext(); // 返回 true
// iterator.next(); // 返回 "ac"
// iterator.hasNext(); // 返回 true
// iterator.next(); // 返回 "bc"
// iterator.hasNext(); // 返回 false
//
// 提示：
//
// - 1 <= combinationLength <= characters.length <= 15
//
// - characters 中每个字符都 不同
//
// - 每组测试数据最多对 next 和 hasNext 调用 10^4次
//
// - 题目保证每次调用函数 next 时都存在下一个字母组合。
//
// 【算法思路】
// 输入字符串 characters 已有序且字符唯一，长度不超过 15。构造时直接用 DFS 回溯按字典序预生成所有长度为 combinationLength 的组合并存入数组 cs。
// 回溯时优先选择当前字符 characters[i] 再递归，回溯撤销后再尝试不选当前字符，从而天然保证生成的组合严格按字典序排列。
// 后续调用 next() 只需返回 cs[idx++]，hasNext() 判断 idx < cs.size() 即可。
// 【图示推演】
// 示例：characters = 「abc」, combinationLength = 2
//   DFS 决策树（先选后不选）：
//     选 a -> 选 b -> 长度满 2，收集 「ab」
//     选 a -> 不选 b -> 选 c -> 收集 「ac」
//     不选 a -> 选 b -> 选 c -> 收集 「bc」
//   cs = [「ab」, 「ac」, 「bc」]，idx 从 0 依次后移
// 【复杂度分析】
// 时间复杂度：初始化 O(k * C(n, k))，next() 与 hasNext() 均为 O(1)；空间复杂度：O(k * C(n, k))。
// ============================================================================
// clang-format on

class CombinationIterator {
    private int n;
    private int combinationLength;
    private String characters;
    private StringBuilder t = new StringBuilder();
    private List<String> cs = new ArrayList<>();
    private int idx = 0;

    public CombinationIterator(String characters, int combinationLength) {
        n = characters.length();
        this.combinationLength = combinationLength;
        this.characters = characters;
        // 构造时通过 DFS 预生成全部合法组合
        dfs(0);
    }

    public String next() {
        return cs.get(idx++);
    }

    public boolean hasNext() {
        return idx < cs.size();
    }

    private void dfs(int i) {
        // 收集长度恰好为 combinationLength 的组合
        if (t.length() == combinationLength) {
            cs.add(t.toString());
            return;
        }
        if (i == n) {
            return;
        }
        // 优先选择当前字符并回溯，确保组合按字典序排列
        t.append(characters.charAt(i));
        dfs(i + 1);
        t.deleteCharAt(t.length() - 1);
        dfs(i + 1);
    }
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */