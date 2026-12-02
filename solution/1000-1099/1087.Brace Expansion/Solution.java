// clang-format off
// ============================================================================
// 1087. 花括号展开 - 方法一：分段解析 + 回溯展开 + 排序
// 【算法思路】
// 题目保证不存在嵌套花括号，因此整个字符串可依次拆分为若干段：花括号内的逗号分隔选项列表，或花括号外的固定字符段。
// 先通过 convert 递归将字符串解析为选项数组列表 items，再用 dfs 回溯计算各段的笛卡尔积生成所有单词，最后对结果按字典序排序。
// 【图示推演】
// 以 s = 「{a,b}c{d,e}f」 为例：
//   convert 解析分段 -> items = [[a,b], [c], [d,e], [f]]
//   dfs 逐段选字符组合：
//     a -> c -> d -> f (「acdf」), a -> c -> e -> f (「acef」)
//     b -> c -> d -> f (「bcdf」), b -> c -> e -> f (「bcef」)
// 【复杂度分析】
// 时间复杂度：O(k * m log m)，m 为展开后的单词总数，k 为单个单词长度；空间复杂度：O(k * m)。
// ============================================================================
// clang-format on

class Solution {
    private List<String> ans;
    private List<String[]> items;

    public String[] expand(String s) {
        ans = new ArrayList<>();
        items = new ArrayList<>();
        convert(s);
        dfs(0, new ArrayList<>());
        // 将回溯生成的全部展开结果按字典序排序
        Collections.sort(ans);
        return ans.toArray(new String[0]);
    }

    private void convert(String s) {
        if ("".equals(s)) {
            return;
        }
        if (s.charAt(0) == '{') {
            int j = s.indexOf("}");
            // 提取花括号内的选项并按逗号切分，随后递归解析剩余子串
            items.add(s.substring(1, j).split(","));
            convert(s.substring(j + 1));
        } else {
            int j = s.indexOf("{");
            if (j != -1) {
                items.add(s.substring(0, j).split(","));
                convert(s.substring(j));
            } else {
                items.add(s.split(","));
            }
        }
    }

    private void dfs(int i, List<String> t) {
        if (i == items.size()) {
            ans.add(String.join("", t));
            return;
        }
        for (String c : items.get(i)) {
            t.add(c);
            // 在当前分段枚举一个选项并递归展开下一段，返回后回溯
            dfs(i + 1, t);
            t.remove(t.size() - 1);
        }
    }
}