// clang-format off
// ============================================================================
// 482. 密钥格式化 - 方法一：模拟
//
// 【算法思路】
// 先统计字符串 s 中非破折号字符的总数，将其对 k 取模即可直接确定第一组的字符数。
// 若余数为 0 则第一组长度为 k，随后单趟正序遍历：跳过 '-'、将字母转大写写入并递减组内计数 cnt；当 cnt 归零时重置为 k 并补写 '-'，最后去除末尾可能多出的 '-'。
//
// 【图示推演】
// 以 s = 「5F3Z-2e-9-w」, k = 4 为例：
// 总有效字符数 = 8，8 % 4 = 0 -> 首组长度 cnt = 4
// 读取 '5','F','3','Z' -> cnt 归零，写入「5F3Z-」，重置 cnt = 4
// 跳过 '-'，读取 '2','e','9','w' -> cnt 归零（已到末尾）-> 结果「5F3Z-2E9W」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回字符串空间）。
// ============================================================================
// clang-format on

class Solution {
    public String licenseKeyFormatting(String s, int k) {
        int n = s.length();
        // 统计非破折号字符总数并对 k 取模，得到第一组的字符数量
        int cnt = (int) (n - s.chars().filter(ch -> ch == '-').count()) % k;
        if (cnt == 0) {
            cnt = k;
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '-') {
                continue;
            }
            // 将当前有效字符转为大写追加到结果缓冲区
            ans.append(Character.toUpperCase(c));
            --cnt;
            // 当前组填满后重置计数为 k，非最后一个字符时补加 '-'
            if (cnt == 0) {
                cnt = k;
                if (i != n - 1) {
                    ans.append('-');
                }
            }
        }
        // 移除因原串末尾为 '-' 而可能产生的尾部多余分隔符
        if (ans.length() > 0 && ans.charAt(ans.length() - 1) == '-') {
            ans.deleteCharAt(ans.length() - 1);
        }
        return ans.toString();
    }
}