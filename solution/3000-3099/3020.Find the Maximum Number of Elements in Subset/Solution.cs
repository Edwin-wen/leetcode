// ============================================================================
// 3020. 子集中元素的最大数量 - 方法一：哈希表统计 + 平方链枚举
// 【算法思路】
// 合法子集形如 [x, x^2, x^4, ..., x^k, ..., x^2, x]，除中心峰值 x^k 只需出现 1 次外，其余对称位置的值都至少需要出现 2 次。
// 用哈希表 cnt 统计频次：先特判 x = 1（平方恒为 1，最多取不超过 cnt[1] 的最大奇数）；再对每个 x > 1 沿 x -> x^2 不断平方直到 cnt[x] < 2，若末项存在则加 1，否则回退 1 个元素以保证总长为奇数。
// 【图示推演】
// 以 nums = [5, 4, 1, 2, 2] 为例：
//   cnt = {1: 1, 2: 2, 4: 1, 5: 1}
//   特判 1：cnt[1]=1 -> ans = 1
//   枚举 x=2：cnt[2]=2 > 1 -> t+=2, x=4；cnt[4]=1 -> t+=1 得 3，更新 ans = 3
// 最终返回 ans = 3（对应 [2, 4, 2]）。
// 【复杂度分析】
// 时间复杂度 O(n log log M)，M 为数组最大值，每个元素平方至多 O(log log M) 次；空间复杂度 O(n)。
// ============================================================================

public class Solution {
    public int MaximumLength(int[] nums) {
        Dictionary<long, int> cnt = new Dictionary<long, int>();
        foreach (int num in nums) {
            if (!cnt.ContainsKey(num)) {
                cnt[num] = 0;
            }
            cnt[num]++;
        }

        int ans = 0;
        if (cnt.ContainsKey(1)) {
            // 特判 x = 1：取不超过 cnt[1] 的最大奇数
            ans = cnt[1] - ((cnt[1] % 2) ^ 1);
            cnt.Remove(1);
        }

        foreach (long key in cnt.Keys) {
            long x = key;
            int t = 0;
            
            // 只要当前值出现至少 2 次即可成对加入，并继续向 x * x 推进
            while (cnt.ContainsKey(x) && cnt[x] > 1) {
                x = x * x;
                t += 2;
            }
            
            // 末项存在则作中心峰值 (+1)，否则回退 1 保证子集长度为奇数
            t += (cnt.ContainsKey(x) && cnt[x] >= 1) ? 1 : -1;
            ans = Math.Max(ans, t);
        }

        return ans;
    }
}
