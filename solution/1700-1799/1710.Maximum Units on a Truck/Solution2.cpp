// clang-format off
// ============================================================================
// 1710. 卡车上的最大单元数 - 方法二：计数排序
// 【算法思路】
// 题目中每箱单元数 b <= 1000，可用长度为 1001 的桶数组 cnt 统计每种单元数对应的箱子总数，省去比较排序。
// 从 b = 1000 倒序枚举到 1，若 cnt[b] > 0 则贪心装入 min(truckSize, cnt[b]) 个箱子并累加单元数，直到容量耗尽。
// 【图示推演】
// 以 boxTypes = [[1, 3], [2, 2], [3, 1]], truckSize = 4 为例：
// 桶统计：cnt[3]=1, cnt[2]=2, cnt[1]=3
// 倒序装车：b=3 装 1 箱 (+3) -> b=2 装 2 箱 (+4) -> b=1 装 1 箱 (+1) -> 共 8 单元
// 【复杂度分析】
// 时间复杂度：O(n + M)；空间复杂度：O(M)，其中 M = 1000 为最大单元数。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumUnits(vector<vector<int>>& boxTypes, int truckSize) {
        int cnt[1001] = {0};
        for (auto& e : boxTypes) {
            int a = e[0], b = e[1];
            // 按每箱单元数 b 统计对应箱子总数量
            cnt[b] += a;
        }
        int ans = 0;
        // 从最大单元数 1000 倒序贪心装车
        for (int b = 1000; b > 0 && truckSize > 0; --b) {
            int a = cnt[b];
            if (a) {
                // 装入 min(truckSize, a) 个箱子并扣减剩余容量
                ans += b * min(truckSize, a);
                truckSize -= a;
            }
        }
        return ans;
    }
};