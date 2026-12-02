// clang-format off
// ============================================================================
// 1286. 字母组合迭代器 - 方法二：二进制位掩码按需生成
// 【算法思路】
// 用长度为 n 的二进制整数 curr 表示每个字符是否被选中：高位对应原串靠前的字符，因此 curr 从 (1 << n) - 1 递减时，对应的组合严格按字典序递增。
// 为方便从低位到高位遍历，先将原字符串反转存入 cs；每次需要获取下一个组合时，递减 curr 直到其二进制中 1 的个数（popcount）恰好等于 combinationLength。
// 按位提取被选中的字符再反转回来即得当前字典序组合，无需预先存储所有组合。
// 【图示推演】
// 示例：characters = 「abc」(反转后 cs = 「cba」), combinationLength = 2
//   curr 从 111(7) 向下扫描，只保留 popcount == 2 的掩码：
//     110 -> 选中 cs[1]='b', cs[2]='a' -> 反转得 「ab」
//     101 -> 选中 cs[0]='c', cs[2]='a' -> 反转得 「ac」
//     011 -> 选中 cs[0]='c', cs[1]='b' -> 反转得 「bc」
// 【复杂度分析】
// 时间复杂度：均摊所有调用总计 O(2^n)；空间复杂度：O(n)，仅存储字符数组与当前掩码。
// ============================================================================
// clang-format on

class CombinationIterator {
    private int curr;
    private int size;
    private char[] cs;

    public CombinationIterator(String characters, int combinationLength) {
        int n = characters.length();
        // 初始化全 1 掩码，并逆序存储字符数组
        curr = (1 << n) - 1;
        size = combinationLength;
        cs = new char[n];
        for (int i = 0; i < n; ++i) {
            cs[i] = characters.charAt(n - i - 1);
        }
    }

    public String next() {
        // 跳过 popcount 不等于 size 的无效掩码
        while (curr >= 0 && Integer.bitCount(curr) != size) {
            --curr;
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < cs.length; ++i) {
            if (((curr >> i) & 1) == 1) {
                ans.append(cs[i]);
            }
        }
        --curr;
        // 反转还原出按字典序排列的组合字符串
        return ans.reverse().toString();
    }

    public boolean hasNext() {
        while (curr >= 0 && Integer.bitCount(curr) != size) {
            --curr;
        }
        return curr >= 0;
    }
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */