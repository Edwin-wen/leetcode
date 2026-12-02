// clang-format off
// ============================================================================
// 893. 特殊等价字符串组 - 方法一：奇偶位排序签名
//
// 【算法思路】
// 由于允许任意交换偶数下标上的字符或任意交换奇数下标上的字符，两个字符串特殊等价当且仅当它们的偶数位字符多重集相同，且奇数位字符多重集也相同。
// 因此可以将每个单词拆分为奇数位子串与偶数位子串，分别按字典序排序后再拼接成一个唯一规范签名。
// 把所有单词的规范签名放入哈希集合去重，最终集合的大小即为特殊等价字符串组的数量。
//
// 【图示推演】
// 以 words = [「abcd」, 「cdab」, 「cbad」, 「xyzz」, 「zzxy」, 「zzyx」] 为例：
// 「abcd」 -> 偶位(a,c)排序=「ac」, 奇位(b,d)排序=「bd」 -> 签名相同组1
// 「cdab」 -> 偶位(c,a)排序=「ac」, 奇位(d,b)排序=「bd」 -> 同组1
// 「cbad」 -> 偶位(c,a)排序=「ac」, 奇位(b,d)排序=「bd」 -> 同组1
// 「xyzz」与「zzxy」-> 偶位{x,z}, 奇位{y,z} -> 同组2；「zzyx」-> 偶位{z,y}, 奇位{z,x} -> 组3
// 去重后共有 3 个不同签名，返回 3。
//
// 【复杂度分析】
// 时间复杂度 O(n * m log m)，空间复杂度 O(n * m)，其中 n 为单词总数、m 为单个单词长度。
// ============================================================================
// clang-format on

class Solution {
    public int numSpecialEquivGroups(String[] words) {
        Set<String> s = new HashSet<>();
        for (String word : words) {
            // 将单词转化为奇偶位分别排序后的规范签名并去重
            s.add(convert(word));
        }
        return s.size();
    }

    private String convert(String word) {
        List<Character> a = new ArrayList<>();
        List<Character> b = new ArrayList<>();
        for (int i = 0; i < word.length(); ++i) {
            char ch = word.charAt(i);
            // 按奇偶下标将字符分入两个列表 a（偶位）和 b（奇位）
            if (i % 2 == 0) {
                a.add(ch);
            } else {
                b.add(ch);
            }
        }
        // 分别对偶位与奇位字符排序后再拼接为签名串
        Collections.sort(a);
        Collections.sort(b);
        StringBuilder sb = new StringBuilder();
        for (char c : a) {
            sb.append(c);
        }
        for (char c : b) {
            sb.append(c);
        }
        return sb.toString();
    }
}