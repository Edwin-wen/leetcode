// clang-format off
// ============================================================================
// 514. 自由之路 - 方法一：动态规划
//
// 【题目描述】
// 电子游戏“辐射4”中，任务 “通向自由” 要求玩家到达名为 “Freedom Trail Ring” 的金属表盘，并使用表盘拼写特定关键词才能开门。
//
// 给定一个字符串 ring ，表示刻在外环上的编码；给定另一个字符串 key ，表示需要拼写的关键词。您需要算出能够拼写关键词中所有字符的最少步数。
//
// 最初，ring 的第一个字符与 12:00 方向对齐。您需要顺时针或逆时针旋转 ring 以使 key 的一个字符在 12:00 方向对齐，然后按下中心按钮，以此逐个拼写完 key 中的所有字符。
//
// 旋转 ring 拼出 key 字符 key[i] 的阶段中：
//
// - 您可以将 ring 顺时针或逆时针旋转 一个位置 ，计为1步。旋转的最终目的是将字符串 ring 的一个字符与 12:00 方向对齐，并且这个字符必须等于字符 key[i] 。
//
// - 如果字符 key[i] 已经对齐到12:00方向，您需要按下中心按钮进行拼写，这也将算作 1 步。按完之后，您可以开始拼写 key 的下一个字符（下一阶段）, 直至完成所有拼写。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: ring = "godding", key = "gd"
// 输出: 4
// 解释:
// 对于 key 的第一个字符 'g'，已经在正确的位置, 我们只需要1步来拼写这个字符。
// 对于 key 的第二个字符 'd'，我们需要逆时针旋转 ring "godding" 2步使它变成 "ddinggo"。
// 当然, 我们还需要1步进行拼写。
// 因此最终的输出是 4。
//
// 示例 2:
//
// 输入: ring = "godding", key = "godding"
// 输出: 13
//
// 提示：
//
// - 1 <= ring.length, key.length <= 100
//
// - ring 和 key 只包含小写英文字母
//
// - 保证 字符串 key 一定可以由字符串 ring 旋转拼出
//
// 【算法思路】
// 预处理 ring 中每个字母出现的所有下标列表 pos[c]。设 key 长 m、ring 长 n，定义 f[i][j] 为拼写完 key[0..i] 且指针恰好停在 ring[j] 处的最少总步数。
// 首字符从下标 0 旋转至 j 并确认，故 f[0][j] = min(j, n - j) + 1；对于 i >= 1，从上一字符的所有合法位置 k 转移：f[i][j] = min(f[i-1][k] + min(|j-k|, n - |j-k|) + 1)，答案为 f[m-1] 的最小值。
//
// 【图示推演】
// 以 ring = 「godding」(n = 7), key = 「gd」(m = 2) 为例：
// pos['g'] = [0, 6], pos['d'] = [2, 3]
// i=0 ('g'): f[0][0] = min(0, 7)+1 = 1, f[0][6] = min(6, 1)+1 = 2
// i=1 ('d'): j=2 由 k=0 转移得 1 + min(2, 5) + 1 = 4（最小），返回 4
//
// 【复杂度分析】
// 时间复杂度 O(m * n^2)，空间复杂度 O(m * n)。
// ============================================================================
// clang-format on

class Solution {
    public int findRotateSteps(String ring, String key) {
        int m = key.length(), n = ring.length();
        List<Integer>[] pos = new List[26];
        Arrays.setAll(pos, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            // 按字母统计其在 ring 中出现的所有索引
            int j = ring.charAt(i) - 'a';
            pos[j].add(i);
        }
        int[][] f = new int[m][n];
        for (var g : f) {
            Arrays.fill(g, 1 << 30);
        }
        // 初始化第 0 个字符对齐到各个候选下标的最少步数
        for (int j : pos[key.charAt(0) - 'a']) {
            f[0][j] = Math.min(j, n - j) + 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j : pos[key.charAt(i) - 'a']) {
                for (int k : pos[key.charAt(i - 1) - 'a']) {
                    // 由 key[i-1] 的合法位置 k 转移更新 key[i] 在位置 j 的最少步数
                    f[i][j] = Math.min(
                        f[i][j], f[i - 1][k] + Math.min(Math.abs(j - k), n - Math.abs(j - k)) + 1);
                }
            }
        }
        int ans = 1 << 30;
        for (int j : pos[key.charAt(m - 1) - 'a']) {
            ans = Math.min(ans, f[m - 1][j]);
        }
        return ans;
    }
}