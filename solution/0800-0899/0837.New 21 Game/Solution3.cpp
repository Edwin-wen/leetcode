// clang-format off
// ============================================================================
// 837. 新 21 点 - 方法三：动态规划（倒序递推防爆栈）
// 【算法思路】
// 每个状态 f[i] 仅依赖更大的分数 f[i+1] 与 f[i+maxPts+1]，采用倒序迭代填表可彻底消除 O(k) 深度的递归栈开销。
// 先特判 k == 0 直接返回 1；再将区间 [k, min(n, k + maxPts - 1)] 初始化为 1，闭式计算 f[k - 1] = min(n - k + 1, maxPts) / maxPts。
// 最后从 k - 2 倒序循环到 0，按差分公式 f[i] = f[i+1] + (f[i+1] - f[i+maxPts+1]) / maxPts 依次填表，返回 f[0]。
// 【图示推演】
// 以 n = 3, k = 2, maxPts = 2 为例：
//   终止态初始化: f = [0, 0, 1, 1]
//   边界 f[1] = 1.0 -> 倒序算 f[0] = 1.0 + (1.0 - 1.0) / 2 = 1.0
//   返回 f[0] = 1.0。
// 【复杂度分析】
// 时间复杂度：O(k + maxPts)，线性填表。
// 空间复杂度：O(k + maxPts)，用于一维 DP 数组 f。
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
        // 初始化终止区间 [k, min(n, k+maxPts-1)] 为 1
        for (int i = k; i < min(n + 1, k + maxPts); ++i) {
            f[i] = 1;
        }
        // 闭式求解边界 f[k - 1]
        f[k - 1] = min(n - k + 1, maxPts) * 1.0 / maxPts;
        for (int i = k - 2; i >= 0; --i) {
            // 倒序差分递推，避免深层递归爆栈
            f[i] = f[i + 1] + (f[i + 1] - f[i + maxPts + 1]) / maxPts;
        }
        return f[0];
    }
};
