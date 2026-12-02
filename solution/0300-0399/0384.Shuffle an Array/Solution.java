// clang-format off
// ============================================================================
// 384. 打乱数组 - 方法一：Fisher–Yates 洗牌算法
//
// 【算法思路】
// 构造时保存原始数组序列以便 reset() 恢复。
// 在 shuffle() 中使用经典 Fisher–Yates（Knuth）洗牌算法：
// 从 i = 0 到 n - 1 依次处理每个位置，每次从尚未确定位置的后缀区间 [i, n - 1] 中等概率随机选取下标 j，
// 并交换第 i 个与第 j 个元素。第 i 步有 n - i 种选择，总共有 n! 种等概率路径，恰好对应全排列的均匀分布。
//
// 【图示推演】
// 示例 nums = [1, 2, 3]：
//   i = 0：从 [0, 2] 随机选 j = 2，交换位置 0 与 2 -> [3, 2, 1]
//   i = 1：从 [1, 2] 随机选 j = 2，交换位置 1 与 2 -> [3, 1, 2]
//   i = 2：从 [2, 2] 随机选 j = 2，不变 -> 输出 [3, 1, 2]
//   调用 reset()：从初始副本恢复并返回 [1, 2, 3]。
//
// 【复杂度分析】
// 时间复杂度：初始化、reset、shuffle 均为 O(n)；空间复杂度：O(n)，用于保存原数组副本。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;
    private int[] original;
    private Random rand;

    public Solution(int[] nums) {
        this.nums = nums;
        // 备份原始数组 original
        this.original = Arrays.copyOf(nums, nums.length);
        this.rand = new Random();
    }

    public int[] reset() {
        // reset 通过拷贝 original 重新生成初始数组
        nums = Arrays.copyOf(original, original.length);
        return nums;
    }

    public int[] shuffle() {
        for (int i = 0; i < nums.length; ++i) {
            // 对每个位置 i 从 [i, nums.length - 1] 随机选位置交换
            swap(i, i + rand.nextInt(nums.length - i));
        }
        return nums;
    }

    private void swap(int i, int j) {
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */