// clang-format off
// ============================================================================
// 528. 按权重随机选择 - 方法一：前缀和 + 二分查找
//
// 【算法思路】
// 将各下标的权重 w[i] 映射到数轴上连续的区间：构造长度为 n + 1 的前缀和数组 s，其中 s[0] = 0，s[i + 1] = s[i] + w[i]。
// 第 i 个下标独占的整数区间为 [s[i] + 1, s[i + 1]]，长度恰好为 w[i]，总区间为 [1, s[n]]。
// 每次调用 pickIndex 时，在 [1, s[n]] 内等概率随机取整数 x，并用二分查找定位满足 s[mid] >= x 的最小下标 mid，对应原数组下标即为 mid - 1。
//
// 【图示推演】
// 示例：w = [1, 3]，前缀和 s = [0, 1, 4]
// 数轴区间映射：x ∈ [1, 1] -> 命中 s[1]=1 -> 下标 0（概率 1/4）
//               x ∈ [2, 4] -> 命中 s[2]=4 -> 下标 1（概率 3/4）
// 若随机 x = 3：二分 [1, 2] 得 mid=1 (s[1]=1 < 3) -> left=2 -> 返回 2 - 1 = 1
//
// 【复杂度分析】
// - 时间复杂度：初始化构造前缀和 O(n)，每次 pickIndex 二分查找 O(log n)。
// - 空间复杂度：O(n)，需要长度为 n + 1 的前缀和数组。
// ============================================================================
// clang-format on

class Solution {
    private int[] s;
    private Random random = new Random();

    public Solution(int[] w) {
        int n = w.length;
        s = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            // 构建长度 n+1 的前缀和数组（s[0] = 0 作为哨兵）
            s[i + 1] = s[i] + w[i];
        }
    }

    public int pickIndex() {
        // 在 [1, 总权重] 内均匀随机采样一个整数 x
        int x = 1 + random.nextInt(s[s.length - 1]);
        int left = 1, right = s.length - 1;
        while (left < right) {
            // 二分定位首个满足 s[mid] >= x 的区间右端点
            int mid = (left + right) >> 1;
            if (s[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        // 转换为原权重数组从 0 开始的下标
        return left - 1;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */