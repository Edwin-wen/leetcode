// clang-format off
// ============================================================================
// 2391. 收集垃圾的最少总时间 - 方法一：哈希表 + 前缀和
// 【算法思路】
// 每单位垃圾均需 1 分钟收集，因此总收集时间等于所有字符串长度之和；三辆车互不干扰，各自只需从房子 0 开到对应垃圾最后出现的房子下标。
// 第一遍遍历 garbage 累加收集时间，并用哈希表 last 记录 M/P/G 最后出现的下标；第二遍遍历 travel 维护行驶前缀和 ts，当位置 i 恰为某种垃圾的最后下标时将 ts 累加到答案中。
// 【图示推演】
// 以 garbage = [「G」, 「P」, 「GP」, 「GG」], travel = [2, 4, 3] 为例：
//   收集时间总和 = 1 + 1 + 2 + 2 = 6
//   最后出现下标：last[G] = 3, last[P] = 2
//   行驶前缀和：i=1 -> ts=2; i=2 -> ts=6 (匹配 P，ans+=6); i=3 -> ts=9 (匹配 G，ans+=9)
//   总时间 = 6 + 6 + 9 = 21
// 【复杂度分析】
// 时间复杂度：O(L + n)，其中 L 为所有 garbage 字符串总长度，n 为房子数量。
// 空间复杂度：O(k)，k = 3 为垃圾种类数，哈希表仅存储至多 3 个键值对。
// ============================================================================
// clang-format on

class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        Map<Character, Integer> last = new HashMap<>(3);
        int ans = 0;
        for (int i = 0; i < garbage.length; ++i) {
            String s = garbage[i];
            // 累加当前房子所有垃圾的收集时间
            ans += s.length();
            for (char c : s.toCharArray()) {
                // 更新每种垃圾最后出现的房子位置
                last.put(c, i);
            }
        }
        int ts = 0;
        for (int i = 1; i <= travel.length; ++i) {
            // 维护行驶时间前缀和 ts
            ts += travel[i - 1];
            for (int j : last.values()) {
                if (i == j) {
                    // 命中某类垃圾的最远下标时累加行驶耗时
                    ans += ts;
                }
            }
        }
        return ans;
    }
}