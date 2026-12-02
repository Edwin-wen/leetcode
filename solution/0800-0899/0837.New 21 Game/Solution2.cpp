// clang-format off
// ============================================================================
// 837. 新 21 点 - 方法二：动态规划（倒序填表）
// 【算法思路】
// 将方法一的记忆化搜索改为自底向上的倒序动态规划，避免 k 较大时递归调用链过长导致栈溢出。
// 定义数组 f 长度为 k + maxPts：对于终止区间 [k, min(n, k + maxPts - 1)] 置 f[i] = 1，其余终止态为 0；边界 f[k - 1] = min(n - k + 1, maxPts) / maxPts。
// 从 i = k - 2 倒序递推至 0：f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts，最终返回 f[0]（特判 k == 0 返回 1）。
// 【图示推演】
// 以 n = 3, k = 2, maxPts = 2 为例，数组 f 长度 4：
//   初始化终止态: f[2]=1, f[3]=1；边界 f[1] = min(2, 2)/2 = 1.0
//   倒序 i=0: f[0] = f[1] + (f[1] - f[3]) / 2 = 1.0 + (1.0 - 1.0) / 2 = 1.0
//   最终返回 f[0] = 1.0。
// 【复杂度分析】
// 时间复杂度：O(k + maxPts)，初始化终止区间与倒序递推均为线性。
// 空间复杂度：O(k + maxPts)，用于存储一维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    double new21Game(int n, int k, int maxPts) {
        if (k == 0) {
            return 1.0;
        }
        double f[k + maxPts];
        memset(f, 0, sizeof(f));
        // 初始化合法终止区间 [k, min(n, k+maxPts-1)] 的概率为 1
        for (int i = k; i < min(n + 1, k + maxPts); ++i) {
            f[i] = 1;
        }
        // 闭式计算边界 f[k-1]
        f[k - 1] = min(n - k + 1, maxPts) * 1.0 / maxPts;
        for (int i = k - 2; i >= 0; --i) {
            // 倒序按差分公式 O(1) 递推计算 f[i]
            f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts;
        }
        return f[0];
    }
};