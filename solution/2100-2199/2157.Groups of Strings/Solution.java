// clang-format off
// ============================================================================
// 2157. 字符串分组 - 方法一：状态压缩（位运算） + 并查集
//
// 【题目描述】
// 给你一个下标从 0 开始的字符串数组 words 。每个字符串都只包含 小写英文字母 。words 中任意一个子串中，每个字母都至多只出现一次。
//
// 如果通过以下操作之一，我们可以从 s1 的字母集合得到 s2 的字母集合，那么我们称这两个字符串为 关联的 ：
//
// - 往 s1 的字母集合中添加一个字母。
//
// - 从 s1 的字母集合中删去一个字母。
//
// - 将 s1 中的一个字母替换成另外任意一个字母（也可以替换为这个字母本身）。
//
// 数组 words 可以分为一个或者多个无交集的 组 。如果一个字符串与另一个字符串关联，那么它们应当属于同一个组。
//
// 注意，你需要确保分好组后，一个组内的任一字符串与其他组的字符串都不关联。可以证明在这个条件下，分组方案是唯一的。
//
// 请你返回一个长度为 2 的数组 ans ：
//
// - ans[0] 是 words 分组后的 总组数 。
//
// - ans[1] 是字符串数目最多的组所包含的字符串数目。
//
// 示例 1：
//
// 输入：words = ["a","b","ab","cde"]
// 输出：[2,3]
// 解释：
// - words[0] 可以得到 words[1] （将 'a' 替换为 'b'）和 words[2] （添加 'b'）。所以 words[0] 与 words[1] 和 words[2] 关联。
// - words[1] 可以得到 words[0] （将 'b' 替换为 'a'）和 words[2] （添加 'a'）。所以 words[1] 与 words[0] 和 words[2] 关联。
// - words[2] 可以得到 words[0] （删去 'b'）和 words[1] （删去 'a'）。所以 words[2] 与 words[0] 和 words[1] 关联。
// - words[3] 与 words 中其他字符串都不关联。
// 所以，words 可以分成 2 个组 ["a","b","ab"] 和 ["cde"] 。最大的组大小为 3 。
//
// 示例 2：
//
// 输入：words = ["a","ab","abc"]
// 输出：[1,3]
// 解释：
// - words[0] 与 words[1] 关联。
// - words[1] 与 words[0] 和 words[2] 关联。
// - words[2] 与 words[1] 关联。
// 由于所有字符串与其他字符串都关联，所以它们全部在同一个组内。
// 所以最大的组大小为 3 。
//
// 提示：
//
// - 1 <= words.length <= 2 * 10^4
//
// - 1 <= words[i].length <= 26
//
// - words[i] 只包含小写英文字母。
//
// - words[i] 中每个字母最多只出现一次。
//
// 【算法思路】
// 每个字符串中各小写字母至多出现一次，因此可用一个 26 位二进制掩码 x 唯一表示其字母集合，并用哈希并查集维护连通分量及其大小、总组数 n 与最大组大小 mx。
// 先将所有单词转为掩码并合并相同掩码；随后对每个已出现的掩码 x，枚举翻转第 i 位（对应添加或删除一个字母）以及先删第 i 位再加第 j 位（对应替换一个字母），若目标掩码存在则合并两组。
//
// 【图示推演】
// 以 words = [「a」, 「b」, 「ab」, 「cde」] 为例：
//   掩码编码：「a」=00001, 「b」=00010, 「ab」=00011, 「cde」=11100
//   初始：n = 4 组，每组大小均为 1，mx = 1
//   枚举邻居合并：
//     「a」(00001) 翻转第1位 -> 「ab」(00011) 合并 -> n=3, mx=2
//     「a」(00001) 替换0为1 -> 「b」(00010)  合并 -> n=2, mx=3
//     「cde」(11100) 无相邻掩码 -> 独立成组
//   最终返回 [2, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n * C^2 * α(n))，其中 n 为单词数，C = 26 为字符集大小，α 为并查集反阿克曼函数。
// - 空间复杂度：O(n)，哈希表 p 和 size 存储至多 n 个不同掩码。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, Integer> p;
    private Map<Integer, Integer> size;
    private int mx;
    private int n;

    public int[] groupStrings(String[] words) {
        p = new HashMap<>();
        size = new HashMap<>();
        n = words.length;
        mx = 0;
        for (String word : words) {
            int x = 0;
            for (char c : word.toCharArray()) {
                // 用 26 位整数掩码表示当前单词包含的字母集合
                x |= 1 << (c - 'a');
            }
            p.put(x, x);
            size.put(x, size.getOrDefault(x, 0) + 1);
            mx = Math.max(mx, size.get(x));
            if (size.get(x) > 1) {
                --n;
            }
        }
        for (int x : p.keySet()) {
            for (int i = 0; i < 26; ++i) {
                // 翻转第 i 位，合并相差一个增删操作的相邻掩码
                union(x, x ^ (1 << i));
                if (((x >> i) & 1) != 0) {
                    for (int j = 0; j < 26; ++j) {
                        if (((x >> j) & 1) == 0) {
                            // 将掩码中的第 i 位替换为第 j 位，合并替换关联的字符串组
                            union(x, x ^ (1 << i) | (1 << j));
                        }
                    }
                }
            }
        }
        return new int[] {n, mx};
    }

    private int find(int x) {
        if (p.get(x) != x) {
            p.put(x, find(p.get(x)));
        }
        return p.get(x);
    }

    private void union(int a, int b) {
        if (!p.containsKey(b)) {
            return;
        }
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return;
        }
        p.put(pa, pb);
        size.put(pb, size.get(pb) + size.get(pa));
        mx = Math.max(mx, size.get(pb));
        --n;
    }
}