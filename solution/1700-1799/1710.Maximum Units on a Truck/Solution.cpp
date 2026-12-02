// clang-format off
// ============================================================================
// 1710. 卡车上的最大单元数 - 方法一：贪心 + 排序
// 【算法思路】
// 卡车按箱子总数限制容量，为了装载最多单元数，应优先装入单箱单元数最高的箱子。
// 将 boxTypes 按每箱单元数降序排列，依次尽可能多地装入 min(truckSize, a) 个箱子并累加单元数，直到卡车装满。
// 【图示推演】
// 以 boxTypes = [[1, 3], [2, 2], [3, 1]], truckSize = 4 为例：
// 1. 排序后：[[1, 3], [2, 2], [3, 1]]
// 2. 装 1 箱 (3 单元)：ans = 3, 剩容量 3
// 3. 装 2 箱 (2 单元)：ans = 7, 剩容量 1
// 4. 装 1 箱 (1 单元)：ans = 8, 剩容量 0 -> 停止
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(log n)（排序栈空间），n 为箱子类型数。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumUnits(vector<vector<int>>& boxTypes, int truckSize) {
        // 按每箱单元数从大到小排序
        sort(boxTypes.begin(), boxTypes.end(), [](auto& a, auto& b) { return a[1] > b[1]; });
        int ans = 0;
        for (auto& e : boxTypes) {
            int a = e[0], b = e[1];
            // 贪心装入当前类型尽可能多的箱子并累加单元数
            ans += b * min(truckSize, a);
            truckSize -= a;
            if (truckSize <= 0) break;
        }
        return ans;
    }
};