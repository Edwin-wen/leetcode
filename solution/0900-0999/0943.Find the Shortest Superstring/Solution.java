// clang-format off
// ============================================================================
// 943. 最短超级串 - 方法一：状态压缩 + 动态规划
// 【题目描述】
// 给定一个字符串数组 words，找到以 words 中每个字符串作为子字符串的最短字符串。如果有多个有效最短字符串满足题目条件，返回其中 任意一个 即可。
//
// 我们可以假设 words 中没有字符串是 words 中另一个字符串的子字符串。
//
// 示例 1：
//
// 输入：words = ["alex","loves","leetcode"]
// 输出："alexlovesleetcode"
// 解释："alex"，"loves"，"leetcode" 的所有排列都会被接受。
//
// 示例 2：
//
// 输入：words = ["catg","ctaagt","gcta","ttca","atgcatc"]
// 输出："gctaagttcatgcatc"
//
// 提示：
//
// - 1
//
// - 1
//
// - words[i] 由小写英文字母组成
//
// - words 中的所有字符串 互不相同
//
// 【算法思路】
// 使拼接后的超级串最短等价于使相邻单词的重叠长度总和最大。由于单词数 n <= 12，先预处理 g[i][j] 表示 words[i] 的后缀与 words[j] 的前缀的最大重叠长度。
// 用二进制状态 i 表示已选单词集合，定义 dp[i][j] 为已选集合为 i 且最后一个单词为 words[j] 时的最大总重叠长度，同时用 p[i][j] 记录前驱单词下标。转移方程为 dp[i][j] = max(dp[i ^ (1 << j)][k] + g[k][j])。最后从全集状态最大值出发沿 p 逆推路径，补齐重叠为 0 而未串入的剩余单词并拼接。
// 【图示推演】
// 例：words = [「catg」, 「gcta」, 「ctaagt」]
// 预处理重叠：g[0][1]=1(「g」)，g[1][2]=3(「cta」)
// 状压 DP：选集合 {0,1,2} 止于 2，前驱链 0 -> 1 -> 2，总重叠 1+3=4
// 按路径拼接：「catg」 + 「cta」(去重1) + 「agt」(去重3) = 「catgctaagt」。
// 【复杂度分析】
// 时间复杂度：O(n^2 * L + 2^n * n^2)，其中 L 为单词最大长度。空间复杂度：O(2^n * n)。
// ============================================================================
// clang-format on

class Solution {
    public String shortestSuperstring(String[] words) {
        int n = words.length;
        int[][] g = new int[n][n];
        for (int i = 0; i < n; ++i) {
            String a = words[i];
            for (int j = 0; j < n; ++j) {
                String b = words[j];
                if (i != j) {
                    for (int k = Math.min(a.length(), b.length()); k > 0; --k) {
                        // 预处理 words[i] 后缀与 words[j] 前缀的最大重叠长度
                        if (a.substring(a.length() - k).equals(b.substring(0, k))) {
                            g[i][j] = k;
                            break;
                        }
                    }
                }
            }
        }
        int[][] dp = new int[1 << n][n];
        int[][] p = new int[1 << n][n];
        for (int i = 0; i < 1 << n; ++i) {
            Arrays.fill(p[i], -1);
            for (int j = 0; j < n; ++j) {
                if (((i >> j) & 1) == 1) {
                    // 去掉当前单词 j 得到前驱状态 pi
                    int pi = i ^ (1 << j);
                    for (int k = 0; k < n; ++k) {
                        if (((pi >> k) & 1) == 1) {
                            // 计算经由前驱单词 k 转移到 j 的总重叠长度
                            int v = dp[pi][k] + g[k][j];
                            if (v > dp[i][j]) {
                                dp[i][j] = v;
                                p[i][j] = k;
                            }
                        }
                    }
                }
            }
        }
        int j = 0;
        for (int i = 0; i < n; ++i) {
            if (dp[(1 << n) - 1][i] > dp[(1 << n) - 1][j]) {
                j = i;
            }
        }
        List<Integer> arr = new ArrayList<>();
        arr.add(j);
        for (int i = (1 << n) - 1; p[i][j] != -1;) {
            int k = i;
            // 根据前驱表 p 逆向追踪路径
            i ^= (1 << j);
            j = p[k][j];
            arr.add(j);
        }
        Set<Integer> vis = new HashSet<>(arr);
        for (int i = 0; i < n; ++i) {
            if (!vis.contains(i)) {
                arr.add(i);
            }
        }
        Collections.reverse(arr);
        StringBuilder ans = new StringBuilder(words[arr.get(0)]);
        for (int i = 1; i < n; ++i) {
            // 依次拼接每个单词去除重叠前缀后的部分
            int k = g[arr.get(i - 1)][arr.get(i)];
            ans.append(words[arr.get(i)].substring(k));
        }
        return ans.toString();
    }
}