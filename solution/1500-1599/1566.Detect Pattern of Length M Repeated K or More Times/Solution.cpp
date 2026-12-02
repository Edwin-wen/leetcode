// clang-format off
// ============================================================================
// 1566. 重复至少 K 次且长度为 M 的模式 - 方法一：一次遍历
// 【算法思路】
// 1. 长度为 m 的模式连续重复 k 次，等价于存在连续 (k - 1) * m 个位置满足 arr[i] == arr[i - m]。
// 2. 若数组长度小于 m * k 可直接返回 false；否则从下标 m 开始线性扫描并维护连续相等计数 cnt。
// 3. 若 arr[i] == arr[i - m] 则 cnt 加 1，达到 (k - 1) * m 时立即返回 true；不相等时将 cnt 清零。
// 【图示推演】
// 以 arr = [1, 2, 1, 2, 1, 3], m = 2, k = 2 为例（target = (2-1)*2 = 2）：
//   i=2: arr[2]=1 == arr[0]=1 -> cnt = 1
//   i=3: arr[3]=2 == arr[1]=2 -> cnt = 2 == target -> 返回 true
//   （对应模式 [1, 2] 连续重复 2 次）
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    bool containsPattern(vector<int>& arr, int m, int k) {
        // 总长度不足 m*k 时不可能存在目标模式
        if (arr.size() < m * k) {
            return false;
        }
        // 连续重复 k 次等价于连续 (k-1)*m 次满足 arr[i] == arr[i-m]
        int cnt = 0, target = (k - 1) * m;
        for (int i = m; i < arr.size(); ++i) {
            if (arr[i] == arr[i - m]) {
                // 连续匹配长度达到目标，立即返回 true
                if (++cnt == target) {
                    return true;
                }
            } else {
                cnt = 0;
            }
        }
        return false;
    }
};
