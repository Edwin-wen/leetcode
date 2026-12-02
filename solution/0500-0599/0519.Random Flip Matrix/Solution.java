// clang-format off
// ============================================================================
// 519. 随机翻转矩阵 - 方法一：一维映射 + Fisher-Yates 洗牌哈希表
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