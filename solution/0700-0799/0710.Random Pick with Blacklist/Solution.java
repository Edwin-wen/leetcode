// clang-format off
// ============================================================================
// 710. 黑名单中的随机数 - 方法一：哈希表重映射
//
// 【题目描述】
// 给定一个整数 n 和一个 无重复 黑名单整数数组 blacklist 。设计一种算法，从 [0, n - 1] 范围内的任意整数中选取一个 未加入 黑名单 blacklist 的整数。任何在上述范围内且不在黑名单 blacklist 中的整数都应该有 同等的可能性 被返回。
//
// 优化你的算法，使它最小化调用语言 内置 随机函数的次数。
//
// 实现 Solution 类:
//
// - Solution(int n, int[] blacklist) 初始化整数 n 和被加入黑名单 blacklist 的整数
//
// - int pick() 返回一个范围为 [0, n - 1] 且不在黑名单 blacklist 中的随机整数
//
// 示例 1：
//
// 输入
// ["Solution", "pick", "pick", "pick", "pick", "pick", "pick", "pick"]
// [[7, [2, 3, 5]], [], [], [], [], [], [], []]
// 输出
// [null, 0, 4, 1, 6, 1, 0, 4]
//
// 解释
// Solution solution = new Solution(7, [2, 3, 5]);
// solution.pick(); // 返回0，任何[0,1,4,6]的整数都可以。注意，对于每一个pick的调用，
//  // 0、1、4和6的返回概率必须相等(即概率为1/4)。
// solution.pick(); // 返回 4
// solution.pick(); // 返回 1
// solution.pick(); // 返回 6
// solution.pick(); // 返回 1
// solution.pick(); // 返回 0
// solution.pick(); // 返回 4
//
// 提示:
//
// - 1 <= n <= 10^9
//
// - 0 <= blacklist.length <= min(10^5, n - 1)
//
// - 0 <= blacklist[i] < n
//
// - blacklist 中所有值都 不同
//
// - pick 最多被调用 2 * 10^4 次
//
// 【算法思路】
// 总共有 n 个整数 [0, n - 1]，其中黑名单长度为 len(blacklist)，则白名单中合法整数恰好有 k = n - len(blacklist) 个。
// 将 [0, n - 1] 划分为前段 [0, k) 与后段 [k, n)：前段中每出现一个黑名单数字，后段中就必定恰好对应有一个白名单数字（因为后段总长等于黑名单总长，被前段占用的黑名单名额必然对应后段多出的白名单名额）。
// 构造时先用集合 black 记录全部黑名单数字，令指针 i 从 k 开始向后扫描并跳过黑名单数字，将前段中每个小于 k 的黑名单数字 b 依次映射到后段可用的白名单数字 i 上（存入哈希表 d）。
// 每次调用 pick() 时只需在 [0, k) 范围内等概率生成一个随机整数 x：若 x 在哈希表 d 中则返回 d[x]，否则直接返回 x，从而以恰好 1 次随机调用实现绝对均匀抽样。
//
// 【图示推演】
// 示例：n = 7, blacklist = [2, 3, 5] -> k = 7 - 3 = 4
// 前段 [0, 4) 中的黑名单有 {2, 3}；后段 [4, 7) 中的白名单有 {4, 6}（5 在黑名单中跳过）
// 建立映射 d：2 -> 4, 3 -> 6
// pick() 在 [0, 4) 等概率随机取 x：
//   x=0 -> 返回 0; x=1 -> 返回 1; x=2 -> d[2]=4; x=3 -> d[3]=6
// 白名单 {0, 1, 4, 6} 各自被选中的概率均严格为 1/4
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(B)，其中 B 为黑名单长度；pick 单次操作为 O(1)。
// - 空间复杂度：O(B)，集合 black 与映射表 d 至多存储 B 个元素。
// ============================================================================
// clang-format on

class Solution {
    private Map<Integer, Integer> d = new HashMap<>();
    private Random rand = new Random();
    private int k;

    public Solution(int n, int[] blacklist) {
        // 白名单规模为 k，前 k 个数作为统一随机采样范围
        k = n - blacklist.length;
        int i = k;
        Set<Integer> black = new HashSet<>();
        for (int b : blacklist) {
            black.add(b);
        }
        for (int b : blacklist) {
            // 把小于 k 的黑名单数映射到区间 [k, n) 内的合法白名单数
            if (b < k) {
                while (black.contains(i)) {
                    ++i;
                }
                d.put(b, i++);
            }
        }
    }

    public int pick() {
        // 仅调用一次随机函数生成 x，查表重定向或直接返回 x
        int x = rand.nextInt(k);
        return d.getOrDefault(x, x);
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(n, blacklist);
 * int param_1 = obj.pick();
 */