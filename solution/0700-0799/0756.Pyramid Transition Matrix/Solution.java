// clang-format off
// ============================================================================
// 756. 金字塔转换矩阵 - 方法一：记忆化搜索
// 【题目描述】
// 你正在把积木堆成金字塔。每个块都有一个颜色，用一个字母表示。每一行的块比它下面的行 少一个块 ，并且居中。
//
// 为了使金字塔美观，只有特定的 三角形图案 是允许的。一个三角形的图案由 两个块 和叠在上面的 单个块 组成。模式是以三个字母字符串的列表形式 allowed 给出的，其中模式的前两个字符分别表示左右底部块，第三个字符表示顶部块。
//
// - 例如，"ABC" 表示一个三角形图案，其中一个 “C” 块堆叠在一个 'A' 块(左)和一个 'B' 块(右)之上。请注意，这与 "BAC" 不同，"B" 在左下角，"A" 在右下角。
//
// 你从作为单个字符串给出的底部的一排积木 bottom 开始，必须 将其作为金字塔的底部。
//
// 在给定 bottom 和 allowed 的情况下，如果你能一直构建到金字塔顶部，使金字塔中的 每个三角形图案 都是在 allowed 中的，则返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：bottom = "BCD", allowed = ["BCC","CDE","CEA","FFF"]
// 输出：true
// 解释：允许的三角形图案显示在右边。
// 从最底层(第 3 层)开始，我们可以在第 2 层构建“CE”，然后在第 1 层构建“A”。
// 金字塔中有三种三角形图案，分别是 “BCC”、“CDE” 和 “CEA”。都是允许的。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：bottom = "AAAA", allowed = ["AAB","AAC","BCD","BBE","DEF"]
// 输出：false
// 解释：允许的三角形图案显示在右边。
// 从最底层(即第 4 层)开始，创造第 3 层有多种方法，但如果尝试所有可能性，你便会在创造第 1 层前陷入困境。
//
// 提示：
//
// - 2 <= bottom.length <= 6
//
// - 0 <= allowed.length <= 216
//
// - allowed[i].length == 3
//
// - 所有输入字符串中的字母来自集合 {'A', 'B', 'C', 'D', 'E', 'F'}。
//
// - allowed 中所有值都是 唯一的
//
// 【算法思路】
// 将 allowed 中的所有三元组预处理为映射关系：任意相邻两块 (a, b) 对应其上方可放置的候选字符集合。从底层 bottom 开始自底向上递归构建上一层，当当前层长度缩减至 1 时说明成功到达金字塔顶，返回 true。
// 由于不同构建路径可能生成相同的中间层字符串或中间构造状态，使用记忆化哈希表缓存已搜索过的状态结果，避免重复递归同一子问题。
// 【图示推演】
// 以 bottom = 「BCD」, allowed = [「BCC」, 「CDE」, 「CEA」, 「FFF」] 为例：
//   底层 「BCD」：相邻对 (B,C)->{C}, (C,D)->{E}，生成下一层 「CE」
//   二层 「CE」 ：相邻对 (C,E)->{A}，生成顶层 「A」
//   顶层 「A」 长度为 1，递归返回 true。
// 【复杂度分析】
// 时间复杂度：O(A^n)，其中 A <= 7 为字符集大小，n 为 bottom 长度（n <= 6），记忆化剪枝后实际状态远少于上界。
// 空间复杂度：O(A^n)，用于存储记忆化缓存与递归调用栈。
//
// 【语言实现说明】
// 使用 7x7 位掩码数组 d[a][b] 存储候选字符，dfs(s, t) 借助 StringBuilder 逐位回溯构造上一层并以 「s.t」 记忆化。
// ============================================================================
// clang-format on

class Solution {
    private final int[][] d = new int[7][7];
    private final Map<String, Boolean> f = new HashMap<>();

    public boolean pyramidTransition(String bottom, List<String> allowed) {
        for (String s : allowed) {
            int a = s.charAt(0) - 'A', b = s.charAt(1) - 'A';
            // 按位或记录 (a, b) 对应的所有合法顶部字符
            d[a][b] |= 1 << (s.charAt(2) - 'A');
        }
        return dfs(bottom, new StringBuilder());
    }

    private boolean dfs(String s, StringBuilder t) {
        if (s.length() == 1) {
            return true;
        }
        // 上一层长度达到 s.length() - 1 时进入更高一层
        if (t.length() + 1 == s.length()) {
            return dfs(t.toString(), new StringBuilder());
        }
        // 构造记忆化键并查询缓存
        String k = s + "." + t.toString();
        Boolean res = f.get(k);
        if (res != null) {
            return res;
        }
        int a = s.charAt(t.length()) - 'A', b = s.charAt(t.length() + 1) - 'A';
        int cs = d[a][b];
        for (int i = 0; i < 7; ++i) {
            // 枚举候选字符并尝试向下递归，失败则回溯撤销
            if (((cs >> i) & 1) == 1) {
                t.append((char) ('A' + i));
                if (dfs(s, t)) {
                    f.put(k, true);
                    return true;
                }
                t.setLength(t.length() - 1);
            }
        }
        f.put(k, false);
        return false;
    }
}
