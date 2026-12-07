// clang-format off
// ============================================================================
// 3811. 交替按位异或分割的数目 - 方法一：递推
// 【算法思路】
// 利用前缀异或 pre，任意子数组 [l, r] 的异或等于 pre[r] ^ pre[l - 1]，因此要求当前块异或为 target 等价于查找历史前缀异或为 pre ^ target 的合法分割数。
// 维护两个哈希表 cnt1[x] 与 cnt2[x]，分别表示前缀异或为 x 且最后一块异或为 target1 或 target2 的方案数；初始设 cnt2[0] = 1 表示空前缀之后第一块必须为 target1。
// 遍历每个元素更新 pre 后，由 cnt2[pre ^ target1] 得到本块为 target1 的方案数 a，由 cnt1[pre ^ target2] 得到本块为 target2 的方案数 b，并同步更新 ans 与两个哈希表。
// 【图示推演】
// 示例：nums = [2, 3, 1, 4], target1 = 1, target2 = 5，初始 cnt2[0] = 1
//   x=2: pre=2 -> a=cnt2[2^1=3]=0, b=cnt1[2^5=7]=0 -> ans=0
//   x=3: pre=1 -> a=cnt2[1^1=0]=1, b=cnt1[1^5=4]=0 -> ans=1, cnt1[1]+=1
//   x=1: pre=0 -> a=cnt2[0^1=1]=0, b=cnt1[0^5=5]=0 -> ans=0
//   x=4: pre=4 -> a=cnt2[4^1=5]=0, b=cnt1[4^5=1]=1 -> ans=1, cnt2[4]+=1
// 遍历结束，以末尾元素收尾的有效交替分割方案数 ans = 1
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int alternatingXOR(int[] nums, int target1, int target2) {
        final int mod = (int) 1e9 + 7;

        Map<Integer, Integer> cnt1 = new HashMap<>();
        Map<Integer, Integer> cnt2 = new HashMap<>();
        // 初始化空前缀为 cnt2[0] = 1，确保首个块匹配 target1
        cnt2.put(0, 1);

        int ans = 0;
        int pre = 0;
        for (int x : nums) {
            // 更新前缀按位异或 pre
            pre ^= x;
            // 统计本块异或等于 target1 的有效接法数 a
            int a = cnt2.getOrDefault(pre ^ target1, 0);
            // 统计本块异或等于 target2 的有效接法数 b
            int b = cnt1.getOrDefault(pre ^ target2, 0);
            // 更新以当前位置结束的总方案数 ans
            ans = (a + b) % mod;
            cnt1.put(pre, (cnt1.getOrDefault(pre, 0) + a) % mod);
            cnt2.put(pre, (cnt2.getOrDefault(pre, 0) + b) % mod);
        }

        return ans;
    }
}
