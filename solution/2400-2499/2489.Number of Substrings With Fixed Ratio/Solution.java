// clang-format off
// ============================================================================
// 2489. 固定比率的子字符串数 - 方法一：前缀和变形 + 哈希表
// 【算法思路】
// 子串 s[i+1..j] 中 0 与 1 的个数之比为 num1 : num2，等价于 (zero[j] - zero[i]) * num2 = (one[j] - one[i]) * num1。
// 移项分离下标 i 和 j，得到 one[j] * num1 - zero[j] * num2 = one[i] * num1 - zero[i] * num2。
// 遍历字符串维护前缀 0、1 计数 n0、n1，计算特征值 x = n1 * num1 - n0 * num2，用哈希表 cnt 记录各特征值出现次数（初始 cnt[0] = 1 表示空前缀），每步先累加 cnt[x] 再将 cnt[x] 加一。
// 【图示推演】
// 示例: s = 「0110011」, num1 = 1, num2 = 2, 初始 cnt = {0: 1}
// j=0 ('0'): n0=1, n1=0 -> x = -2 -> ans+=0, cnt[-2]=1
// j=1 ('1'): n0=1, n1=1 -> x = -1 -> ans+=0, cnt[-1]=1
// j=2 ('1'): n0=1, n1=2 -> x =  0 -> ans+=1 (cnt[0]=1), cnt[0]=2
// j=3 ('0'): n0=2, n1=2 -> x = -2 -> ans+=1 (cnt[-2]=1), cnt[-2]=2
// j=4 ('0'): n0=3, n1=2 -> x = -4 -> ans+=0, cnt[-4]=1
// j=5 ('1'): n0=3, n1=3 -> x = -3 -> ans+=0, cnt[-3]=1
// j=6 ('1'): n0=3, n1=4 -> x = -2 -> ans+=2 (cnt[-2]=2), cnt[-2]=3 -> 总计 ans=4。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，单次线性遍历。
// 空间复杂度：O(n)，哈希表最多存储 n+1 个前缀特征值。
// ============================================================================
// clang-format on

class Solution {
    public long fixedRatio(String s, int num1, int num2) {
        long n0 = 0, n1 = 0;
        long ans = 0;
        Map<Long, Long> cnt = new HashMap<>();
        // 空前缀特征值为 0，先计入哈希表
        cnt.put(0L, 1L);
        for (char c : s.toCharArray()) {
            n0 += c == '0' ? 1 : 0;
            n1 += c == '1' ? 1 : 0;
            // 计算移项后的前缀特征值 x
            long x = n1 * num1 - n0 * num2;
            // 累加与当前特征值相等的历史前缀数量
            ans += cnt.getOrDefault(x, 0L);
            cnt.put(x, cnt.getOrDefault(x, 0L) + 1);
        }
        return ans;
    }
}