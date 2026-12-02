// clang-format off
// ============================================================================
// 2506. 统计相似字符串对的数目 - 方法一：哈希表 + 位运算
// 【算法思路】
// 两个字符串相似当且仅当它们包含的去重小写字母集合完全相同。由于小写字母只有 26 种，可以用一个 26 位整数掩码 x 表示字符串的字符集合，第 c-'a' 位为 1 表示包含字符 c。
// 遍历所有字符串，计算其掩码 x，用哈希表 cnt 记录此前各掩码出现的次数：当前字符串能与之前所有同掩码的字符串组成相似对，故将 cnt[x] 累加到答案，再将 cnt[x] 加 1。
// 【图示推演】
// 以 words = [「aba」, 「aabb」, 「abcd」, 「bac」, 「aabc」] 为例：
//   「aba」  -> mask = 0b0011 -> cnt[0b0011]=0 -> ans=0, cnt[0b0011]=1
//   「aabb」 -> mask = 0b0011 -> cnt[0b0011]=1 -> ans=1, cnt[0b0011]=2
//   「abcd」 -> mask = 0b1111 -> cnt[0b1111]=0 -> ans=1, cnt[0b1111]=1
//   「bac」  -> mask = 0b0111 -> cnt[0b0111]=0 -> ans=1, cnt[0b0111]=1
//   「aabc」 -> mask = 0b0111 -> cnt[0b0111]=1 -> ans=2, cnt[0b0111]=2
//   最终返回 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(L)，L 为所有字符串总长度；空间复杂度：O(n)，n 为字符串数量。
// ============================================================================
// clang-format on

class Solution {
    public int similarPairs(String[] words) {
        int ans = 0;
        // 哈希表记录各字符集合掩码的出现次数
        Map<Integer, Integer> cnt = new HashMap<>();
        for (var s : words) {
            int x = 0;
            for (char c : s.toCharArray()) {
                // 将字符对应的二进制位置 1，构建字符集合掩码
                x |= 1 << (c - 'a');
            }
            // 更新掩码计数并累加此前已出现的同掩码数量
            ans += cnt.merge(x, 1, Integer::sum) - 1;
        }
        return ans;
    }
}
