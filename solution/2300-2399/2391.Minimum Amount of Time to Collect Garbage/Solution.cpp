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
public:
    int garbageCollection(vector<string>& garbage, vector<int>& travel) {
        unordered_map<char, int> last;
        int ans = 0;
        for (int i = 0; i < garbage.size(); ++i) {
            auto& s = garbage[i];
            // 累加当前房子的垃圾收集时间（每单位 1 分钟）
            ans += s.size();
            for (char& c : s) {
                // 更新每种垃圾最后出现的房子下标
                last[c] = i;
            }
        }
        int ts = 0;
        for (int i = 1; i <= travel.size(); ++i) {
            // 维护从房子 0 到房子 i 的累计行驶时间前缀和
            ts += travel[i - 1];
            for (auto& [_, j] : last) {
                if (i == j) {
                    // 若房子 i 是某种垃圾的最远终点，累加对应行驶时间
                    ans += ts;
                }
            }
        }
        return ans;
    }
};