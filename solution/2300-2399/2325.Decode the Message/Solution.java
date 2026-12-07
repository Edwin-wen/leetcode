// clang-format off
// ============================================================================
// 2325. 解密消息 - 方法一：数组或哈希表映射
// 【题目描述】
// 给你字符串 key 和 message ，分别表示一个加密密钥和一段加密消息。解密 message 的步骤如下：
//
// - 使用 key 中 26 个英文小写字母第一次出现的顺序作为替换表中的字母 顺序 。
//
// - 将替换表与普通英文字母表对齐，形成对照表。
//
// - 按照对照表 替换 message 中的每个字母。
//
// - 空格 ' ' 保持不变。
//
// - 例如，key = "happy boy"（实际的加密密钥会包含字母表中每个字母 至少一次），据此，可以得到部分对照表（'h' -> 'a'、'a' -> 'b'、'p' -> 'c'、'y' -> 'd'、'b' -> 'e'、'o' -> 'f'）。
//
// 返回解密后的消息。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv"
// 输出："this is a secret"
// 解释：对照表如上图所示。
// 提取 "the quick brown fox jumps over the lazy dog" 中每个字母的首次出现可以得到替换表。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：key = "eljuxhpwnyrdgtqkviszcfmabo", message = "zwx hnfx lqantp mnoeius ycgk vcnjrdb"
// 输出："the five boxing wizards jump quickly"
// 解释：对照表如上图所示。
// 提取 "eljuxhpwnyrdgtqkviszcfmabo" 中每个字母的首次出现可以得到替换表。
//
// 提示：
//
// - 26 <= key.length <= 2000
//
// - key 由小写英文字母及 ' ' 组成
//
// - key 包含英文字母表中每个字符（'a' 到 'z'）至少一次
//
// - 1 <= message.length <= 2000
//
// - message 由小写英文字母和 ' ' 组成
//
// 【算法思路】
// 遍历密钥 key，跳过空格和已记录的字母，按首次出现的顺序将每个小写字母依次映射到 'a'..'z'，存入字符映射表 d，并保持空格映射为空格。
// 随后遍历加密消息 message，直接查表 d 将每个字符替换为对应的明文字符即可。
// 【图示推演】
// key = 「happy boy」 -> 首次出现顺序: h, a, p, y, b, o
// 映射表 d: h->a, a->b, p->c, y->d, b->e, o->f, ' '->' '
// 按表逐字符查表替换 message 即得解密字符串
// 【复杂度分析】
// 时间复杂度：O(m + n)，m、n 分别为 key 与 message 的长度。
// 空间复杂度：O(|Σ|)，映射表仅存储常数大小字符集（26 或 128）。
// ============================================================================
// clang-format on

class Solution {
    public String decodeMessage(String key, String message) {
        char[] d = new char[128];
        // 预设空格映射为空格，避免后续重复处理
        d[' '] = ' ';
        for (int i = 0, j = 0; i < key.length(); ++i) {
            char c = key.charAt(i);
            if (d[c] == 0) {
                // 首次遇到某字母时按序映射到 'a' + j
                d[c] = (char) ('a' + j++);
            }
        }
        char[] ans = message.toCharArray();
        for (int i = 0; i < ans.length; ++i) {
            // 遍历密文数组逐字符查表解密
            ans[i] = d[ans[i]];
        }
        return String.valueOf(ans);
    }
}