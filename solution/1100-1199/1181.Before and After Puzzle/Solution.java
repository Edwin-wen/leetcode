// clang-format off
// ============================================================================
// 1181. 前后拼接 - 方法一：哈希表 + 排序
// 【算法思路】
// 预处理每个短语的首单词与尾单词存入数组 ps。枚举所有有序对 (i, j)（i != j），若第 i 个短语的尾单词等于第 j 个短语的首单词，则将两者去重衔接词后拼接。
// 用哈希集合对所有拼接得到的新短语去重，最后转换为列表并按字典序升序排序返回。
// 【图示推演】
// 以 phrases = [「writing code」, 「code rocks」] 为例：
//   ps = [(「writing」, 「code」), (「code」, 「rocks」)]
//   i=0, j=1: ps[0][1] == ps[1][0] == 「code」
//   拼接: 「writing code」 + 「 rocks」 = 「writing code rocks」。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m * log(n))，枚举有序对拼接并排序；空间复杂度：O(n^2 * m)。
// ============================================================================
// clang-format on

class Solution {
    public List<String> beforeAndAfterPuzzles(String[] phrases) {
        int n = phrases.length;
        var ps = new String[n][];
        for (int i = 0; i < n; ++i) {
            var ws = phrases[i].split(" ");
            // 记录每个短语的首单词与尾单词
            ps[i] = new String[] {ws[0], ws[ws.length - 1]};
        }
        Set<String> s = new HashSet<>();
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                // 首尾单词匹配时跳过重叠首词进行拼接并去重
                if (i != j && ps[i][1].equals(ps[j][0])) {
                    s.add(phrases[i] + phrases[j].substring(ps[j][0].length()));
                }
            }
        }
        var ans = new ArrayList<>(s);
        // 按字典序升序排列最终结果
        Collections.sort(ans);
        return ans;
    }
}