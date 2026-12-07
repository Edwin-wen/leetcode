// clang-format off
// ============================================================================
// 519. 随机翻转矩阵 - 方法一：一维映射 + Fisher-Yates 洗牌哈希表
//
// 【题目描述】
// 给你一个 m x n 的二元矩阵 matrix ，且所有值被初始化为 0 。请你设计一个算法，随机选取一个满足 matrix[i][j] == 0 的下标 (i, j) ，并将它的值变为 1 。所有满足 matrix[i][j] == 0 的下标 (i, j) 被选取的概率应当均等。
//
// 尽量最少调用内置的随机函数，并且优化时间和空间复杂度。
//
// 实现 Solution 类：
//
// - Solution(int m, int n) 使用二元矩阵的大小 m 和 n 初始化该对象
//
// - int[] flip() 返回一个满足 matrix[i][j] == 0 的随机下标 [i, j] ，并将其对应格子中的值变为 1
//
// - void reset() 将矩阵中所有的值重置为 0
//
// 示例：
//
// 输入
// ["Solution", "flip", "flip", "flip", "reset", "flip"]
// [[3, 1], [], [], [], [], []]
// 输出
// [null, [1, 0], [2, 0], [0, 0], null, [2, 0]]
//
// 解释
// Solution solution = new Solution(3, 1);
// solution.flip(); // 返回 [1, 0]，此时返回 [0,0]、[1,0] 和 [2,0] 的概率应当相同
// solution.flip(); // 返回 [2, 0]，因为 [1,0] 已经返回过了，此时返回 [2,0] 和 [0,0] 的概率应当相同
// solution.flip(); // 返回 [0, 0]，根据前面已经返回过的下标，此时只能返回 [0,0]
// solution.reset(); // 所有值都重置为 0 ，并可以再次选择下标返回
// solution.flip(); // 返回 [2, 0]，此时返回 [0,0]、[1,0] 和 [2,0] 的概率应当相同
//
// 提示：
//
// - 1 <= m, n <= 10^4
//
// - 每次调用flip 时，矩阵中至少存在一个值为 0 的格子。
//
// - 最多调用 1000 次 flip 和 reset 方法。
//
// 【算法思路】
// 将 m x n 矩阵展平为一维下标池 [0, total)，初始 total = m * n。每次 flip() 时把池大小减一，并在剩余范围 [0, total] 内均匀随机抽取索引 x。
// 利用哈希表 mp 记录「被尾端替换过来」的实际一维下标：未出现过的下标默认为其自身；返回映射后的 idx 对应二维坐标 (idx / n, idx % n)，同时把原末尾元素映射到 x 上（等价于把已翻转元素移至池尾），reset() 只需清空哈希表并重置 total。
//
// 【图示推演】
// 以 3 x 1 矩阵为例，初始 total = 3，mp = {}：
// 第 1 次 flip：total 减为 2，若随机 x=1 -> idx=mp.get(1,1)=1 -> mp[1]=mp.get(2,2)=2 -> 返回 [1,0]
// 第 2 次 flip：total 减为 1，池内有效位置 {0->0, 1->2} 等概率抽样
// 若抽到 x=1 -> idx=mp[1]=2 -> mp[1]=mp.get(1,1)=1 -> 返回 [2,0]
//
// 【复杂度分析】
// 单次 flip() 与 reset()（均摊或清空哈希表）时间复杂度 O(1)（reset 按已翻转数 F 释放），空间复杂度 O(F)，其中 F 为调用 flip() 的次数。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int total;
    private Random rand = new Random();
    private Map<Integer, Integer> mp = new HashMap<>();

    public Solution(int m, int n) {
        this.m = m;
        this.n = n;
        this.total = m * n;
    }

    public int[] flip() {
        // 在当前剩余未翻转池 [0, total) 中随机选出位置 x 并缩减池大小
        int x = rand.nextInt(total--);
        // 查找位置 x 实际对应的原矩阵一维下标，未重定向则等于 x 本身
        int idx = mp.getOrDefault(x, x);
        // 将末尾位置 total 的映射补位到 x，实现 O(1) 逻辑交换
        mp.put(x, mp.getOrDefault(total, total));
        return new int[] {idx / n, idx % n};
    }

    public void reset() {
        total = m * n;
        mp.clear();
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(m, n);
 * int[] param_1 = obj.flip();
 * obj.reset();
 */