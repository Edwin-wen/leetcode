// clang-format off
// ============================================================================
// 1202. 交换字符串中的元素 - 方法一：并查集 + 分组排序
// 【题目描述】
// 给你一个字符串 s，以及该字符串中的一些「索引对」数组 pairs，其中 pairs[i] = [a, b] 表示字符串中的两个索引（编号从 0 开始）。
//
// 你可以 任意多次交换 在 pairs 中任意一对索引处的字符。
//
// 返回在经过若干次交换后，s 可以变成的按字典序最小的字符串。
//
// 示例 1:
//
// 输入：s = "dcab", pairs = [[0,3],[1,2]]
// 输出："bacd"
// 解释：
// 交换 s[0] 和 s[3], s = "bcad"
// 交换 s[1] 和 s[2], s = "bacd"
//
// 示例 2：
//
// 输入：s = "dcab", pairs = [[0,3],[1,2],[0,2]]
// 输出："abcd"
// 解释：
// 交换 s[0] 和 s[3], s = "bcad"
// 交换 s[0] 和 s[2], s = "acbd"
// 交换 s[1] 和 s[2], s = "abcd"
//
// 示例 3：
//
// 输入：s = "cba", pairs = [[0,1],[1,2]]
// 输出："abc"
// 解释：
// 交换 s[0] 和 s[1], s = "bca"
// 交换 s[1] 和 s[2], s = "bac"
// 交换 s[0] 和 s[1], s = "abc"
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - 0 <= pairs.length <= 10^5
//
// - 0 <= pairs[i][0], pairs[i][1] < s.length
//
// - s 中只含有小写英文字母
//
// 【算法思路】
// 1. 可交换关系具有传递性：用并查集将 pairs 中所有可互换的下标合并到同一连通分量，同一分量内的字符可以任意重排。
// 2. 按连通分量的根节点收集对应字符并逆序排序（便于 O(1) 从尾部弹出最小字符），再按原下标顺序从各自分量末尾弹出最小字符拼成字典序最小的字符串。
// 【图示推演】
// s = 「dcab」, pairs = [[0,3], [1,2]]
// 并查集连通分量: {0, 3} 字符 ['d','b'], {1, 2} 字符 ['c','a']
// 各自逆序排序: {0,3}->['d','b'], {1,2}->['c','a']
// 按 i=0..3 依次从尾弹出: 'b', 'a', 'c', 'd' -> 「bacd」
// 【复杂度分析】
// 时间复杂度：O(n log n + m * alpha(n))，n 为串长，m 为 pairs 长度；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] p;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        List<Character>[] d = new List[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            d[i] = new ArrayList<>();
        }
        for (var pair : pairs) {
            int a = pair.get(0), b = pair.get(1);
            // 将可交换的索引对合并入同一并查集分量
            p[find(a)] = find(b);
        }
        char[] cs = s.toCharArray();
        for (int i = 0; i < n; ++i) {
            d[find(i)].add(cs[i]);
        }
        for (var e : d) {
            // 降序排序各分量字符，方便从列表尾部 O(1) 移除最小值
            e.sort((a, b) -> b - a);
        }
        for (int i = 0; i < n; ++i) {
            var e = d[find(i)];
            // 按原下标依次弹出所属分量的最小字符
            cs[i] = e.remove(e.size() - 1);
        }
        return String.valueOf(cs);
    }

    private int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}