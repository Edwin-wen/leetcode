// clang-format off
// ============================================================================
// 3799. 单词方块 II - 方法一：排序 + 枚举
// 【题目描述】
// 给你一个字符串数组 words，包含一组 互不相同 且由小写英文字母组成的四字母字符串。
//
// 单词方块 由 4 个 互不相同 的单词组成：top, left, right 和 bottom，它们按如下方式排列：
//
// - top 形成 顶部行 。
//
// - bottom 形成 底部行 。
//
// - left 形成 左侧列（从上到下）。
//
// - right 形成 右侧列（从上到下）。
//
// 它必须满足以下条件：
//
// - top[0] == left[0], top[3] == right[0]
//
// - bottom[0] == left[3], bottom[3] == right[3]
//
// 返回所有满足题目要求的 不同 单词方块，按 4 元组 (top, left, right, bottom) 的 字典序升序 排序。
//
// 示例 1：
//
// 输入: words = ["able","area","echo","also"]
//
// 输出: [["able","area","echo","also"],["area","able","also","echo"]]
//
// 解释:
//
// 有且仅有两个符合题目要求的四字母单词方块：
//
// - "able" (top), "area" (left), "echo" (right), "also" (bottom)
//
// - top[0] == left[0] == 'a'
//
// - top[3] == right[0] == 'e'
//
// - bottom[0] == left[3] == 'a'
//
// - bottom[3] == right[3] == 'o'
//
// - "area" (top), "able" (left), "also" (right), "echo" (bottom)
//
// - 对角的所有约束均满足。
//
// 因此，答案为 [["able","area","echo","also"],["area","able","also","echo"]]。
//
// 示例 2：
//
// 输入: words = ["code","cafe","eden","edge"]
//
// 输出: []
//
// 解释:
//
// 没有任何四个单词的组合可以满足所有四个角的约束。因此，答案为空数组 []。
//
// 提示：
//
// - 4 <= words.length <= 15
//
// - words[i].length == 4
//
// - words[i] 仅由小写英文字母组成。
//
// - 所有 words[i] 都 互不相同 。
//
// 【算法思路】
// 由于单词数量 n 很小（n <= 15），先将 words 按字典序升序排序，再通过四重循环依次枚举互不相同的下标 (i, j, k, h) 分别作为 (top, left, right, bottom)。
// 对每组四元组检查四个角是否匹配：top[0]==left[0]、top[3]==right[0]、bottom[0]==left[3]、bottom[3]==right[3]。
// 因为 words 已排序且按 (i, j, k, h) 字典序递增枚举，收集到的所有合法四元组天然满足字典序升序。
// 【图示推演】
// 以 top=「able」, left=「area」, right=「echo」, bottom=「also」 为例：
//   a b l e  (top)
//   r     c
//   e     h
//   a l s o  (bottom)
// 四角校验: top[0]==left[0]('a'), top[3]==right[0]('e'), bottom[0]==left[3]('a'), bottom[3]==right[3]('o') -> 合法
// 【复杂度分析】
// 时间复杂度：O(n^4)，排序耗时 O(n log n)，四重循环枚举四元组为 O(n^4)。
// 空间复杂度：O(1)（不计返回结果数组所占空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> wordSquares(String[] words) {
        // 先排序以保证枚举生成的四元组按字典序排列
        Arrays.sort(words);
        int n = words.length;
        List<List<String>> ans = new ArrayList<>();
        // 四重循环枚举四个互不相同的单词
        for (int i = 0; i < n; i++) {
            String top = words[i];
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    String left = words[j];
                    for (int k = 0; k < n; k++) {
                        if (k != j && k != i) {
                            String right = words[k];
                            for (int h = 0; h < n; h++) {
                                if (h != k && h != j && h != i) {
                                    String bottom = words[h];
                                    // 校验单词方块四个角上的字母是否一致
                                    if (top.charAt(0) == left.charAt(0)
                                        && top.charAt(3) == right.charAt(0)
                                        && bottom.charAt(0) == left.charAt(3)
                                        && bottom.charAt(3) == right.charAt(3)) {
                                        ans.add(List.of(top, left, right, bottom));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return ans;
    }
}
